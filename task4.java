import java.util.Scanner;

public class ArrayManipulation {

    // Method to find largest and smallest elements
    public static void findMinMax(int[] arr) {

        int min = arr[0];
        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] < min) {
                min = arr[i];
            }

            if (arr[i] > max) {
                max = arr[i];
            }
        }

        System.out.println("Smallest Element: " + min);
        System.out.println("Largest Element: " + max);
    }

    // Method to reverse array
    public static void reverseArray(int[] arr) {

        System.out.print("Reversed Array: ");

        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int size = scanner.nextInt();

        int[] numbers = new int[size];

        System.out.println("Enter array elements:");

        for (int i = 0; i < size; i++) {
            numbers[i] = scanner.nextInt();
        }

        System.out.print("Original Array: ");
        for (int num : numbers) {
            System.out.print(num + " ");
        }

        System.out.println("\n");

        findMinMax(numbers);
        reverseArray(numbers);

        scanner.close();
    }
}