package eb5;

/* loaded from: classes14.dex */
public abstract class b1 {
    public static final wa5.v a(long j16, long j17, db5.n contentScale, db5.b alignment, boolean z16, int i16) {
        kotlin.jvm.internal.o.g(contentScale, "contentScale");
        kotlin.jvm.internal.o.g(alignment, "alignment");
        if (wa5.h.b(j16) || wa5.h.b(j17)) {
            wa5.v vVar = wa5.v.f390267f;
            return wa5.v.f390267f;
        }
        if (i16 % 90 == 0) {
            return (wa5.v) ((oh5.n) new l(j16, j17, contentScale, alignment, i16, !z16, null).f220277o).getValue();
        }
        throw new IllegalArgumentException("rotation must be multiple of 90".toString());
    }

    public static final wa5.n b(long j16, long j17, db5.n contentScale, db5.b alignment, boolean z16, int i16) {
        kotlin.jvm.internal.o.g(contentScale, "contentScale");
        kotlin.jvm.internal.o.g(alignment, "alignment");
        if (wa5.h.b(j16) || wa5.h.b(j17)) {
            return wa5.n.f390254e;
        }
        if (i16 % 90 == 0) {
            return (wa5.n) ((oh5.n) new l(j16, j17, contentScale, alignment, i16, !z16, null).f220276n).getValue();
        }
        throw new IllegalArgumentException("rotation must be multiple of 90".toString());
    }

    public static final long c(long j16, long j17) {
        long jB = wa5.u.b(wa5.h.g(j17));
        return wa5.a0.a(wa5.l.b(jB) / ((int) (j16 >> 32)), wa5.l.c(jB) / wa5.g.b(j16));
    }

    public static final wa5.n d(long j16, long j17, db5.n contentScale, db5.b alignment, boolean z16, int i16, float f16, long j18) {
        kotlin.jvm.internal.o.g(contentScale, "contentScale");
        kotlin.jvm.internal.o.g(alignment, "alignment");
        boolean zB = wa5.h.b(j16);
        wa5.n nVar = wa5.n.f390254e;
        if (zB || wa5.h.b(j17)) {
            return nVar;
        }
        if (!(i16 % 90 == 0)) {
            throw new IllegalArgumentException("rotation must be multiple of 90".toString());
        }
        float f17 = -1;
        long jA = wa5.m.a(wa5.l.b(j18) * f17, wa5.l.c(j18) * f17);
        long jG = wa5.h.g(j16);
        float fB = wa5.l.b(jA) / f16;
        float fC = wa5.l.c(jA) / f16;
        float fB2 = (wa5.l.b(jA) + wa5.t.b(jG)) / f16;
        float fC2 = (wa5.l.c(jA) + wa5.t.a(jG)) / f16;
        long jD = wa5.h.d(j17, i16);
        wa5.n other = b(j16, jD, contentScale, alignment, z16, 0);
        kotlin.jvm.internal.o.g(other, "other");
        float f18 = other.f390255a;
        if (!(fB2 > f18 && other.f390257c > fB && fC2 > other.f390256b && other.f390258d > fC)) {
            return nVar;
        }
        float f19 = other.f390256b;
        return wa5.o.b(wa5.o.c(wa5.o.a(wa5.o.b(new wa5.n(fB - f18, fC - f19, fB2 - f18, fC2 - f19), wa5.u.a(other.f390257c - f18, other.f390258d - f19)), contentScale.a(wa5.h.g(jD), wa5.h.g(j16))), wa5.h.g(j17), i16), wa5.h.g(j17));
    }

    public static final long e(float f16, long j16, float f17, long j17, long j18, float f18) {
        long jE = wa5.l.e(wa5.l.f(wa5.l.a(j16, f16), -1.0f), wa5.l.a(j17, f16));
        double d16 = (f18 * 3.141592653589793d) / 180;
        long jF = wa5.l.f(wa5.l.f(wa5.l.d(wa5.m.a((float) ((wa5.l.b(jE) * Math.cos(d16)) - (wa5.l.c(jE) * Math.sin(d16))), (float) ((wa5.l.b(jE) * Math.sin(d16)) + (wa5.l.c(jE) * Math.cos(d16)))), wa5.l.e(wa5.l.a(j17, f17), wa5.l.a(j18, f16))), f17), -1.0f);
        if (!(wa5.l.b(jF) == -0.0f)) {
            if (!(wa5.l.c(jF) == -0.0f)) {
                return jF;
            }
        }
        return wa5.m.a(wa5.b.b(wa5.l.b(jF)), wa5.b.b(wa5.l.c(jF)));
    }

    public static final wa5.n f(long j16, long j17, db5.n contentScale, db5.b alignment, boolean z16, int i16, float f16, boolean z17, db5.f containerWhitespace) {
        ji5.e eVar;
        ji5.e eVar2;
        kotlin.jvm.internal.o.g(contentScale, "contentScale");
        kotlin.jvm.internal.o.g(alignment, "alignment");
        kotlin.jvm.internal.o.g(containerWhitespace, "containerWhitespace");
        if (wa5.h.b(j16) || wa5.h.b(j17)) {
            return wa5.n.f390254e;
        }
        if (!(i16 % 90 == 0)) {
            throw new IllegalArgumentException(("rotation must be multiple of 90, rotation=" + i16).toString());
        }
        float f17 = containerWhitespace.f209859a;
        float f18 = containerWhitespace.f209862d;
        float f19 = containerWhitespace.f209861c;
        float f26 = containerWhitespace.f209860b;
        if (!(f17 >= 0.0f && f26 >= 0.0f && f19 >= 0.0f && f18 >= 0.0f)) {
            throw new IllegalArgumentException(("containerWhitespace must be greater than or equal to 0f, containerWhitespace=" + containerWhitespace).toString());
        }
        db5.b bVarF = db5.c.f(alignment, Boolean.valueOf(z16));
        wa5.n nVarB = b(j16, wa5.h.d(j17, i16), contentScale, bVarF, false, 0);
        if (z17) {
            nVarB = wa5.o.b(nVarB, wa5.h.g(j16));
        }
        int i17 = (int) (j16 >> 32);
        int iB = wa5.g.b(j16);
        kotlin.jvm.internal.o.g(nVarB, "<this>");
        float f27 = nVarB.f390255a * f16;
        float f28 = nVarB.f390256b * f16;
        float f29 = nVarB.f390257c * f16;
        float f36 = nVarB.f390258d * f16;
        float f37 = f29 - f27;
        float f38 = f36 - f28;
        if (fi5.d.b(f37) >= i17) {
            float f39 = -1;
            float f46 = (f29 - i17) * f39;
            float f47 = f27 * f39;
            if (f46 > f47) {
                f46 = f47;
            }
            eVar = new ji5.e(f46, f47);
        } else if (db5.c.d(bVarF)) {
            eVar = new ji5.e(0.0f, 0.0f);
        } else if (db5.c.c(bVarF)) {
            float f48 = (f29 - i17) * (-1);
            eVar = new ji5.e(f48, f48);
        } else {
            float f49 = (f27 - ((i17 - f37) / 2.0f)) * (-1);
            eVar = new ji5.e(f49, f49);
        }
        if (fi5.d.b(f38) >= iB) {
            float f56 = -1;
            float f57 = (f36 - iB) * f56;
            float f58 = f28 * f56;
            if (f57 > f58) {
                f57 = f58;
            }
            eVar2 = new ji5.e(f57, f58);
        } else if (db5.c.e(bVarF)) {
            eVar2 = new ji5.e(0.0f, 0.0f);
        } else if (db5.c.b(bVarF)) {
            float f59 = (f36 - iB) * (-1);
            eVar2 = new ji5.e(f59, f59);
        } else {
            float f66 = (f28 - ((iB - f38) / 2.0f)) * (-1);
            eVar2 = new ji5.e(f66, f66);
        }
        float fB = wa5.b.b(((Number) eVar.h()).floatValue());
        float fB2 = wa5.b.b(((Number) eVar2.h()).floatValue());
        float fB3 = wa5.b.b(((Number) eVar.g()).floatValue());
        float fB4 = wa5.b.b(((Number) eVar2.g()).floatValue());
        float f67 = i17 - f37;
        if (f67 < 0.0f) {
            f67 = 0.0f;
        }
        float f68 = 2;
        float f69 = f67 / f68;
        float f76 = iB - f38;
        if (f76 < 0.0f) {
            f76 = 0.0f;
        }
        float f77 = f76 / f68;
        float f78 = f19 - f69;
        if (f78 < 0.0f) {
            f78 = 0.0f;
        }
        float f79 = f18 - f77;
        if (f79 < 0.0f) {
            f79 = 0.0f;
        }
        float f86 = f17 - f69;
        if (f86 < 0.0f) {
            f86 = 0.0f;
        }
        float f87 = f26 - f77;
        return new wa5.n(wa5.b.b(fB - f78), wa5.b.b(fB2 - f79), wa5.b.b(fB3 + f86), wa5.b.b(fB4 + (f87 >= 0.0f ? f87 : 0.0f)));
    }

    public static final long g(long j16, long j17, db5.n contentScale, db5.b alignment, boolean z16, int i16, float f16, long j18, long j19) {
        long jE;
        kotlin.jvm.internal.o.g(contentScale, "contentScale");
        kotlin.jvm.internal.o.g(alignment, "alignment");
        if (wa5.h.b(j16) || wa5.h.b(j17)) {
            return wa5.l.f390250b;
        }
        int i17 = i16 % 90;
        if (!(i17 == 0)) {
            throw new IllegalArgumentException("rotation must be multiple of 90".toString());
        }
        if (wa5.h.b(j16) || wa5.h.b(j17)) {
            jE = wa5.l.f390250b;
        } else {
            if (!(i17 == 0)) {
                throw new IllegalArgumentException("rotation must be multiple of 90".toString());
            }
            long jD = wa5.h.d(j17, i16);
            long jD2 = wa5.m.d(wa5.m.c(j19, wa5.h.g(j17), i16), contentScale.a(wa5.h.g(jD), wa5.h.g(j16)));
            wa5.n nVarB = b(j16, jD, contentScale, alignment, z16, 0);
            jE = wa5.l.e(jD2, wa5.m.a(nVarB.f390255a, nVarB.f390256b));
        }
        return wa5.h.b(j16) ? wa5.l.f390250b : wa5.l.e(wa5.l.f(jE, f16), j18);
    }
}
