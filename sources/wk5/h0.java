package wk5;

/* loaded from: classes6.dex */
public abstract class h0 extends g0 {
    public static final Void f(String input) {
        kotlin.jvm.internal.o.g(input, "input");
        throw new NumberFormatException("Invalid number format: '" + input + '\'');
    }

    public static final Integer g(String str) {
        int i16;
        boolean z16;
        int i17;
        kotlin.jvm.internal.o.g(str, "<this>");
        a.a(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i18 = 0;
        char cCharAt = str.charAt(0);
        int i19 = -2147483647;
        if (kotlin.jvm.internal.o.i(cCharAt, 48) < 0) {
            z16 = true;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                i16 = 1;
                z16 = false;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                i19 = Integer.MIN_VALUE;
                i16 = 1;
            }
        } else {
            i16 = 0;
            z16 = false;
        }
        int i26 = -59652323;
        while (i16 < length) {
            int iDigit = Character.digit((int) str.charAt(i16), 10);
            if (iDigit < 0) {
                return null;
            }
            if ((i18 < i26 && (i26 != -59652323 || i18 < (i26 = i19 / 10))) || (i17 = i18 * 10) < i19 + iDigit) {
                return null;
            }
            i18 = i17 - iDigit;
            i16++;
        }
        return z16 ? Integer.valueOf(i18) : Integer.valueOf(-i18);
    }

    public static final Long h(String str) {
        kotlin.jvm.internal.o.g(str, "<this>");
        return i(str, 10);
    }

    public static final Long i(String str, int i16) {
        boolean z16;
        kotlin.jvm.internal.o.g(str, "<this>");
        a.a(i16);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i17 = 0;
        char cCharAt = str.charAt(0);
        long j16 = -9223372036854775807L;
        if (kotlin.jvm.internal.o.i(cCharAt, 48) < 0) {
            z16 = true;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z16 = false;
                i17 = 1;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                j16 = Long.MIN_VALUE;
                i17 = 1;
            }
        } else {
            z16 = false;
        }
        long j17 = -256204778801521550L;
        long j18 = 0;
        long j19 = -256204778801521550L;
        while (i17 < length) {
            int iDigit = Character.digit((int) str.charAt(i17), i16);
            if (iDigit < 0) {
                return null;
            }
            if (j18 < j19) {
                if (j19 == j17) {
                    j19 = j16 / i16;
                    if (j18 < j19) {
                    }
                }
                return null;
            }
            long j26 = j18 * i16;
            long j27 = iDigit;
            if (j26 < j16 + j27) {
                return null;
            }
            j18 = j26 - j27;
            i17++;
            j17 = -256204778801521550L;
        }
        return z16 ? Long.valueOf(j18) : Long.valueOf(-j18);
    }
}
