import java.util.ArrayList;
import java.util.Scanner;

public class HospitalApp {

    private static int readValidInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter an integer.");
            }
        }
    }

    private static String readNonEmptyLine(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("Input cannot be empty.");
        }
    }

    private static Patient findPatientById(ArrayList<Patient> list, int id) {
        for (Patient p : list) {
            if (p.id == id) {
                return p;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Patient> list = new ArrayList<>();
        boolean running = true;

        while (running) {
            System.out.println("\n===== HOSPITAL MENU =====");
            System.out.println("1. Add Patient");
            System.out.println("2. View Patients");
            System.out.println("3. Search Patient");
            System.out.println("4. Delete Patient");
            System.out.println("5. Update Patient");
            System.out.println("6. Exit");

            int ch = readValidInt(sc, "Enter choice: ");

            switch (ch) {
                case 1: {
                    int id = readValidInt(sc, "Enter ID: ");
                    if (findPatientById(list, id) != null) {
                        System.out.println("A patient with ID " + id + " already exists.");
                        break;
                    }
                    String name = readNonEmptyLine(sc, "Enter Name: ");
                    int age = readValidInt(sc, "Enter Age: ");
                    if (age < 0) {
                        System.out.println("Age cannot be negative.");
                        break;
                    }
                    String disease = readNonEmptyLine(sc, "Enter Disease: ");

                    list.add(new Patient(id, name, age, disease));
                    System.out.println("Patient Added Successfully!");
                    break;
                }

                case 2:
                    if (list.isEmpty()) {
                        System.out.println("No Records Found!");
                    } else {
                        System.out.println("\n--- Patient List ---");
                        for (Patient p : list) {
                            p.display();
                        }
                    }
                    break;

                case 3: {
                    int searchId = readValidInt(sc, "Enter Patient ID: ");
                    Patient found = findPatientById(list, searchId);
                    if (found != null) {
                        System.out.println("Patient Found:");
                        found.display();
                    } else {
                        System.out.println("Patient Not Found!");
                    }
                    break;
                }

                case 4: {
                    int delId = readValidInt(sc, "Enter Patient ID to Delete: ");
                    boolean removed = list.removeIf(p -> p.id == delId);
                    if (removed) {
                        System.out.println("Patient Deleted Successfully!");
                    } else {
                        System.out.println("Patient Not Found!");
                    }
                    break;
                }

                case 5: {
                    int updId = readValidInt(sc, "Enter Patient ID to Update: ");
                    Patient patient = findPatientById(list, updId);
                    if (patient == null) {
                        System.out.println("Patient Not Found!");
                        break;
                    }
                    patient.name = readNonEmptyLine(sc, "Enter New Name: ");
                    int newAge = readValidInt(sc, "Enter New Age: ");
                    if (newAge < 0) {
                        System.out.println("Age cannot be negative. Update cancelled.");
                        break;
                    }
                    patient.age = newAge;
                    patient.disease = readNonEmptyLine(sc, "Enter New Disease: ");
                    System.out.println("Patient Updated Successfully!");
                    break;
                }

                case 6:
                    System.out.println("Exiting Program...");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }
        }

        sc.close();
    }
}

class Patient {

    int id;
    int age;
    String name;
    String disease;

    Patient(int id, String name, int age, String disease) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.disease = disease;
    }

    void display() {
        System.out.println(id + " | " + name + " | Age: " + age + " | Disease: " + disease);
    }
}
