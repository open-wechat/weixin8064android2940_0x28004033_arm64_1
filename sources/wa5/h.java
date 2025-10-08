package wa5;

import io.flutter.embedding.android.KeyboardMap;

/* loaded from: classes14.dex */
public abstract class h {
    public static final long a(int i16, int i17) {
        long j16 = (i17 & KeyboardMap.kValueMask) | (i16 << 32);
        int i18 = g.f390239c;
        return j16;
    }

    public static final boolean b(long j16) {
        int i16 = g.f390239c;
        return ((int) (j16 >> 32)) <= 0 || g.b(j16) <= 0;
    }

    public static final boolean c(long j16) {
        int i16 = g.f390239c;
        return ((int) (j16 >> 32)) > 0 && g.b(j16) > 0;
    }

    public static final long d(long j16, int i16) {
        return i16 % 180 == 0 ? j16 : a(g.b(j16), (int) (j16 >> 32));
    }

    public static final long e(long j16, long j17) {
        int i16 = g.f390239c;
        return a(fi5.d.b(((int) (j16 >> 32)) * q.b(j17)), fi5.d.b(g.b(j16) * q.c(j17)));
    }

    public static final String f(long j16) {
        StringBuilder sb6 = new StringBuilder();
        int i16 = g.f390239c;
        sb6.append((int) (j16 >> 32));
        sb6.append('x');
        sb6.append(g.b(j16));
        return sb6.toString();
    }

    public static final long g(long j16) {
        return u.a((int) (j16 >> 32), g.b(j16));
    }
}
