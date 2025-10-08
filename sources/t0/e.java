package t0;

/* loaded from: classes12.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f360046a = new int[0];

    /* renamed from: b, reason: collision with root package name */
    public static final Object[] f360047b = new Object[0];

    public static int a(int[] iArr, int i16, int i17) {
        int i18 = i16 - 1;
        int i19 = 0;
        while (i19 <= i18) {
            int i26 = (i19 + i18) >>> 1;
            int i27 = iArr[i26];
            if (i27 < i17) {
                i19 = i26 + 1;
            } else {
                if (i27 <= i17) {
                    return i26;
                }
                i18 = i26 - 1;
            }
        }
        return ~i19;
    }

    public static int b(long[] jArr, int i16, long j16) {
        int i17 = i16 - 1;
        int i18 = 0;
        while (i18 <= i17) {
            int i19 = (i18 + i17) >>> 1;
            long j17 = jArr[i19];
            if (j17 < j16) {
                i18 = i19 + 1;
            } else {
                if (j17 <= j16) {
                    return i19;
                }
                i17 = i19 - 1;
            }
        }
        return ~i18;
    }
}
