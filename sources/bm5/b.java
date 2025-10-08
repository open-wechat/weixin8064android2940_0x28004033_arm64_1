package bm5;

/* loaded from: classes14.dex */
public abstract class b {
    public static final boolean a(byte[] a16, int i16, byte[] b16, int i17, int i18) {
        kotlin.jvm.internal.o.g(a16, "a");
        kotlin.jvm.internal.o.g(b16, "b");
        for (int i19 = 0; i19 < i18; i19++) {
            if (a16[i19 + i16] != b16[i19 + i17]) {
                return false;
            }
        }
        return true;
    }

    public static final void b(long j16, long j17, long j18) {
        if ((j17 | j18) < 0 || j17 > j16 || j16 - j17 < j18) {
            throw new ArrayIndexOutOfBoundsException("size=" + j16 + " offset=" + j17 + " byteCount=" + j18);
        }
    }
}
