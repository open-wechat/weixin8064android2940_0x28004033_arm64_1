package i3;

/* loaded from: classes12.dex */
public abstract class e {
    public static int a(f fVar, float f16) {
        float fQ = fVar.Q(f16);
        if (Float.isInfinite(fQ)) {
            return Integer.MAX_VALUE;
        }
        return fi5.d.b(fQ);
    }

    public static float b(f fVar, int i16) {
        return i16 / fVar.getDensity();
    }

    public static long c(f fVar, long j16) {
        int i16 = z1.k.f441027d;
        if (j16 != z1.k.f441026c) {
            return i.b(fVar.s(z1.k.d(j16)), fVar.s(z1.k.b(j16)));
        }
        int i17 = k.f266503d;
        return k.f266502c;
    }

    public static float d(f fVar, long j16) {
        if (v.a(t.b(j16), 4294967296L)) {
            return t.c(j16) * fVar.getFontScale() * fVar.getDensity();
        }
        throw new IllegalStateException("Only Sp can convert to Px".toString());
    }

    public static long e(f fVar, long j16) {
        int i16 = k.f266503d;
        if (j16 != k.f266502c) {
            return z1.l.a(fVar.Q(k.b(j16)), fVar.Q(k.a(j16)));
        }
        int i17 = z1.k.f441027d;
        return z1.k.f441026c;
    }

    public static long f(f fVar, float f16) {
        return u.d(4294967296L, f16 / fVar.getFontScale());
    }
}
