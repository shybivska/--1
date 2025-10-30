import java.util.Scanner;
import java.math.BigInteger;

/**
 * Клас, який представляє окреме число Фібоначчі.
 * Містить його порядковий номер і значення (BigInteger).
 * Використовується для зберігання та відображення результатів обчислень.
 *
 * @author Шибівська
 * @version 1.0
 */
class ChysloFibonacci {
    /** Порядковий номер числа Фібоначчі (починаючи з 1). */
    private int nomer;

    /** Значення числа Фібоначчі, представлене як BigInteger. */
    private BigInteger znachennja;

    /**
     * Конструктор створює об'єкт числа Фібоначчі.
     *
     * @param nomer номер числа (1, 2, 3...)
     * @param znachennja значення числа як BigInteger
     */
    public ChysloFibonacci(int nomer, BigInteger znachennja) {
        this.nomer = nomer;
        this.znachennja = znachennja;
    }

    /**
     * Повертає номер числа.
     * @return номер числа Фібоначчі
     */
    public int getNomer() {
        return nomer;
    }

    /**
     * Повертає значення числа.
     * @return значення числа Фібоначчі як BigInteger
     */
    public BigInteger getZnachennja() {
        return znachennja;
    }

    /**
     * Виводить на екран інформацію про номер і значення числа Фібоначчі.
     */
    public void pokazaty() {
        System.out.println("Число F(" + nomer + ") = " + znachennja);
    }

    /**
     * Обчислює n-те число Фібоначчі (ітеративно, використовуючи BigInteger).
     *
     * Алгоритм:
     * <ul>
     *   <li>Якщо n ≤ 0, повертається 0</li>
     *   <li>Якщо n = 1 або n = 2, повертається 1</li>
     *   <li>Інакше застосовується цикл для обчислення значення</li>
     * </ul>
     *
     * @param n номер числа (починаючи з 1)
     * @return n-те число Фібоначчі як BigInteger
     */
    public static BigInteger fibonacci(int n) {
        if (n <= 0) return BigInteger.ZERO;
        if (n == 1 || n == 2) return BigInteger.ONE;
        BigInteger a = BigInteger.ONE;
        BigInteger b = BigInteger.ONE;
        BigInteger c = BigInteger.ZERO;
        for (int i = 3; i <= n; i++) {
            c = a.add(b);
            a = b;
            b = c;
        }
        return b;
    }
}

/**
 * Головний клас програми.
 * Виконує:
 * <ul>
 *   <li>Зчитування N (кількість чисел Фібоначчі) з аргументів командного рядка або з клавіатури</li>
 *   <li>Обчислення перших N чисел Фібоначчі</li>
 *   <li>Обчислення їхньої суми</li>
 *   <li>Перевірку коректності за формулою S = F(N+2) - 1</li>
 *   <li>Виведення результатів на екран</li>
 * </ul>
 *
 * Програма використовує BigInteger для запобігання переповненню при великих N.
 *
 * @author Шибівська
 * @version 1.0
 */
public class FibonacciSum {
    /**
     * Точка входу в програму.
     *
     * @param args аргументи командного рядка (якщо передано args[0], він використовується як N)
     */
    public static void main(String[] args) {
        int N;

        // 1. Якщо N переданий аргументом командного рядка – використовуємо його
        if (args.length > 0) {
            try {
                N = Integer.parseInt(args[0]);
            } catch (NumberFormatException e) {
                System.out.println("Аргумент командного рядка повинен бути числом!");
                return;
            }
        } else {
            // 2. Якщо аргументів немає – запитуємо N з клавіатури
            Scanner sc = new Scanner(System.in);
            System.out.print("Введіть кількість перших чисел Фібоначчі N: ");
            N = sc.nextInt();
        }

        // 3. Перевірка вхідних даних
        if (N <= 0) {
            System.out.println("N має бути більше 0!");
            return;
        }

        // 4. Створюємо масив об'єктів для збереження чисел Фібоначчі
        ChysloFibonacci[] masyv = new ChysloFibonacci[N];

        // 5. Ініціалізуємо суму
        BigInteger suma = BigInteger.ZERO;

        // 6. Обчислення чисел Фібоначчі і накопичення суми
        for (int i = 1; i <= N; i++) {
            BigInteger znach = ChysloFibonacci.fibonacci(i);
            masyv[i - 1] = new ChysloFibonacci(i, znach);
            suma = suma.add(znach);
        }

        // 7. Виведення результатів
        System.out.println("\nПерші " + N + " чисел Фібоначчі:");
        for (ChysloFibonacci ch : masyv) {
            ch.pokazaty();
        }

        // 8. Виведення суми
        System.out.println("\nСума перших " + N + " чисел Фібоначчі = " + suma);

        // 9. Перевірка формули
        BigInteger perevirka = ChysloFibonacci.fibonacci(N + 2).subtract(BigInteger.ONE);
        System.out.println("Перевірка за формулою: F(N+2) - 1 = " + perevirka);

        if (suma.equals(perevirka)) {
            System.out.println("Результат співпадає з формулою!");
        } else {
            System.out.println("Результат НЕ співпадає з формулою!");
        }

        System.out.println("\nПрограму завершено.");
    }
}
