package s53;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.p3;

/* loaded from: classes.dex */
public abstract class a {
    public static long a(long j16, int i16, long j17) {
        if (j17 == 0) {
            boolean z16 = x8.f182599a;
            j17 = System.currentTimeMillis();
        }
        switch (i16) {
            case 2:
                return c(j16, j17) | 4611686018427387904L;
            case 3:
                return c(j16, j17) & (-4611686018427387905L);
            case 4:
                return c(j16, j17) & 4611686018427387904L;
            case 5:
                return c(j16, j17) | 1152921504606846976L;
            case 6:
                return c(j16, j17) & (-1152921504606846977L);
            case 7:
                return c(j16, j17) & 1152921504606846976L;
            default:
                return c(j16, j17);
        }
    }

    public static long b(p3 p3Var, int i16, long j16) {
        if (p3Var == null) {
            return 0L;
        }
        return a(p3Var.O0(), i16, j16);
    }

    public static long c(long j16, long j17) {
        return (j16 & (-72057594037927936L)) | (j17 & 72057594037927935L);
    }
}
