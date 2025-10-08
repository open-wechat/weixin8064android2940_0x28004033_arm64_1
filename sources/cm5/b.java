package cm5;

/* loaded from: classes5.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final char[] f25375a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static final int a(char c16) {
        if ('0' <= c16 && '9' >= c16) {
            return c16 - '0';
        }
        char c17 = 'a';
        if ('a' > c16 || 'f' < c16) {
            c17 = 'A';
            if ('A' > c16 || 'F' < c16) {
                throw new IllegalArgumentException("Unexpected hex digit: " + c16);
            }
        }
        return (c16 - c17) + 10;
    }
}
