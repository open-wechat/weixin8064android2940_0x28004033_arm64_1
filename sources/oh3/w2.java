package oh3;

/* loaded from: classes7.dex */
public abstract /* synthetic */ class w2 {
    public static /* synthetic */ String a(long j16) {
        if (j16 == 0) {
            return "0";
        }
        if (j16 > 0) {
            return Long.toString(j16, 10);
        }
        char[] cArr = new char[64];
        long j17 = (j16 >>> 1) / 5;
        long j18 = 10;
        int i16 = 63;
        cArr[63] = Character.forDigit((int) (j16 - (j17 * j18)), 10);
        while (j17 > 0) {
            i16--;
            cArr[i16] = Character.forDigit((int) (j17 % j18), 10);
            j17 /= j18;
        }
        return new String(cArr, i16, 64 - i16);
    }
}
