package i3;

/* loaded from: classes12.dex */
public abstract class d {
    public static final long a(int i16, int i17, int i18, int i19) {
        if (!(i17 >= i16)) {
            throw new IllegalArgumentException(("maxWidth(" + i17 + ") must be >= than minWidth(" + i16 + ')').toString());
        }
        if (!(i19 >= i18)) {
            throw new IllegalArgumentException(("maxHeight(" + i19 + ") must be >= than minHeight(" + i18 + ')').toString());
        }
        if (i16 >= 0 && i18 >= 0) {
            return c.f266490b.b(i16, i17, i18, i19);
        }
        throw new IllegalArgumentException(("minWidth(" + i16 + ") and minHeight(" + i18 + ") must be >= 0").toString());
    }

    public static /* synthetic */ long b(int i16, int i17, int i18, int i19, int i26, Object obj) {
        if ((i26 & 1) != 0) {
            i16 = 0;
        }
        if ((i26 & 2) != 0) {
            i17 = Integer.MAX_VALUE;
        }
        if ((i26 & 4) != 0) {
            i18 = 0;
        }
        if ((i26 & 8) != 0) {
            i19 = Integer.MAX_VALUE;
        }
        return a(i16, i17, i18, i19);
    }

    public static final long c(long j16, long j17) {
        return r.a(ji5.p.f((int) (j17 >> 32), c.j(j16), c.h(j16)), ji5.p.f(q.b(j17), c.i(j16), c.g(j16)));
    }

    public static final int d(long j16, int i16) {
        return ji5.p.f(i16, c.i(j16), c.g(j16));
    }

    public static final int e(long j16, int i16) {
        return ji5.p.f(i16, c.j(j16), c.h(j16));
    }

    public static final long f(long j16, int i16, int i17) {
        int iJ = c.j(j16) + i16;
        if (iJ < 0) {
            iJ = 0;
        }
        int iH = c.h(j16);
        if (iH != Integer.MAX_VALUE && (iH = iH + i16) < 0) {
            iH = 0;
        }
        int i18 = c.i(j16) + i17;
        if (i18 < 0) {
            i18 = 0;
        }
        int iG = c.g(j16);
        return a(iJ, iH, i18, (iG == Integer.MAX_VALUE || (iG = iG + i17) >= 0) ? iG : 0);
    }
}
