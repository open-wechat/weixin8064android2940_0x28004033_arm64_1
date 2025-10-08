package xh5;

/* loaded from: classes8.dex */
public abstract class b {
    public static final int a(int i16, int i17, int i18) {
        if (i18 > 0) {
            if (i16 >= i17) {
                return i17;
            }
            int i19 = i17 % i18;
            if (i19 < 0) {
                i19 += i18;
            }
            int i26 = i16 % i18;
            if (i26 < 0) {
                i26 += i18;
            }
            int i27 = (i19 - i26) % i18;
            if (i27 < 0) {
                i27 += i18;
            }
            return i17 - i27;
        }
        if (i18 >= 0) {
            throw new IllegalArgumentException("Step is zero.");
        }
        if (i16 <= i17) {
            return i17;
        }
        int i28 = -i18;
        int i29 = i16 % i28;
        if (i29 < 0) {
            i29 += i28;
        }
        int i36 = i17 % i28;
        if (i36 < 0) {
            i36 += i28;
        }
        int i37 = (i29 - i36) % i28;
        if (i37 < 0) {
            i37 += i28;
        }
        return i17 + i37;
    }

    public static final long b(long j16, long j17, long j18) {
        if (j18 > 0) {
            if (j16 >= j17) {
                return j17;
            }
            long j19 = j17 % j18;
            if (j19 < 0) {
                j19 += j18;
            }
            long j26 = j16 % j18;
            if (j26 < 0) {
                j26 += j18;
            }
            long j27 = (j19 - j26) % j18;
            if (j27 < 0) {
                j27 += j18;
            }
            return j17 - j27;
        }
        if (j18 >= 0) {
            throw new IllegalArgumentException("Step is zero.");
        }
        if (j16 <= j17) {
            return j17;
        }
        long j28 = -j18;
        long j29 = j16 % j28;
        if (j29 < 0) {
            j29 += j28;
        }
        long j36 = j17 % j28;
        if (j36 < 0) {
            j36 += j28;
        }
        long j37 = (j29 - j36) % j28;
        if (j37 < 0) {
            j37 += j28;
        }
        return j17 + j37;
    }
}
