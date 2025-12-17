import java.util.Scanner;

public class PrintOddIndexedNumbers {
    public static void printOddIndexed(boolean isOddIndex) {
        Scanner scanner = new Scanner(System.in);
        int num = scanner.nextInt();
        if (num == 0) return;
        if (isOddIndex) System.out.println(num);
        printOddIndexed(!isOddIndex);
    }

    public static void main(String[] args) {
        printOddIndexed(true);
    }
}