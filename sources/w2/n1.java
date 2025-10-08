package w2;

import io.flutter.embedding.android.KeyboardMap;

/* loaded from: classes12.dex */
public abstract class n1 {
    public static final long a(int i16, int i17) {
        if (!(i16 >= 0)) {
            throw new IllegalArgumentException(("start cannot be negative. [start: " + i16 + ']').toString());
        }
        if (i17 >= 0) {
            long j16 = (i17 & KeyboardMap.kValueMask) | (i16 << 32);
            int i18 = m1.f388579c;
            return j16;
        }
        throw new IllegalArgumentException(("end cannot negative. [end: " + i17 + ']').toString());
    }

    public static final long b(long j16, int i16, int i17) {
        int i18 = m1.f388579c;
        int i19 = (int) (j16 >> 32);
        int iF = ji5.p.f(i19, i16, i17);
        int iF2 = ji5.p.f(m1.c(j16), i16, i17);
        return (iF == i19 && iF2 == m1.c(j16)) ? j16 : a(iF, iF2);
    }
}
