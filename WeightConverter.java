import java.util.Scanner;

public class WeightConverter {
    public static void main(String[] args) {
        // WEIGHT CONVERTER PROGRAM

        Scanner scanner = new Scanner(System.in);

        double weight;
        double newWeight;
        int choice;

        System.out.println("  Weight Conversion Program  ");
        System.out.println("1: convert lbs to kgs");
        System.out.println("2: convert kgs to lbs");

        System.out.print("Choose an option :");
        choice = scanner.nextInt();

        System.out.print("Enter weight:");
        weight = scanner.nextDouble();

        if (choice == 1) {
            newWeight = weight * 0.453592;
            System.out.println("New Weight =  " + newWeight + "kgs");
        } else if (choice == 2) {
            newWeight = weight * 2.20462;
            System.out.println("New Weight =  " + newWeight + "lbs");
        } else {
            System.out.println("Invalid Choice");
        }

        scanner.close();

    }

}
