package c2;

import a2.g0;
import a2.p0;
import a2.z;
import i3.r;

/* loaded from: classes12.dex */
public abstract class h {
    public static void a(i iVar, long j16, float f16, float f17, boolean z16, long j17, long j18, float f18, j jVar, z zVar, int i16, int i17, Object obj) {
        long j19;
        int i18;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawArc-yD3GUKo");
        }
        if ((i17 & 16) != 0) {
            int i19 = z1.e.f441010e;
            j19 = z1.e.f441007b;
        } else {
            j19 = j17;
        }
        long jI = (i17 & 32) != 0 ? i(iVar, iVar.a(), j19) : j18;
        float f19 = (i17 & 64) != 0 ? 1.0f : f18;
        j jVar2 = (i17 & 128) != 0 ? m.f19080a : jVar;
        z zVar2 = (i17 & 256) != 0 ? null : zVar;
        if ((i17 & 512) != 0) {
            int i26 = i.f19079i0;
            i18 = 3;
        } else {
            i18 = i16;
        }
        iVar.i(j16, f16, f17, z16, j19, jI, f19, jVar2, zVar2, i18);
    }

    public static /* synthetic */ void b(i iVar, long j16, float f16, long j17, float f17, j jVar, z zVar, int i16, int i17, Object obj) {
        int i18;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawCircle-VaOC9Bg");
        }
        float fC = (i17 & 2) != 0 ? z1.k.c(iVar.a()) / 2.0f : f16;
        long jZ = (i17 & 4) != 0 ? iVar.z() : j17;
        float f18 = (i17 & 8) != 0 ? 1.0f : f17;
        j jVar2 = (i17 & 16) != 0 ? m.f19080a : jVar;
        z zVar2 = (i17 & 32) != 0 ? null : zVar;
        if ((i17 & 64) != 0) {
            int i19 = i.f19079i0;
            i18 = 3;
        } else {
            i18 = i16;
        }
        iVar.t(j16, fC, jZ, f18, jVar2, zVar2, i18);
    }

    public static void c(i iVar, g0 g0Var, long j16, long j17, long j18, long j19, float f16, j jVar, z zVar, int i16, int i17, int i18, Object obj) {
        long j26;
        long jA;
        long j27;
        int i19;
        int i26;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawImage-AZ2fEMs");
        }
        if ((i18 & 2) != 0) {
            int i27 = i3.m.f266506c;
            j26 = i3.m.f266505b;
        } else {
            j26 = j16;
        }
        if ((i18 & 4) != 0) {
            a2.d dVar = (a2.d) g0Var;
            jA = r.a(dVar.b(), dVar.a());
        } else {
            jA = j17;
        }
        if ((i18 & 8) != 0) {
            int i28 = i3.m.f266506c;
            j27 = i3.m.f266505b;
        } else {
            j27 = j18;
        }
        long j28 = (i18 & 16) != 0 ? jA : j19;
        float f17 = (i18 & 32) != 0 ? 1.0f : f16;
        j jVar2 = (i18 & 64) != 0 ? m.f19080a : jVar;
        z zVar2 = (i18 & 128) != 0 ? null : zVar;
        if ((i18 & 256) != 0) {
            int i29 = i.f19079i0;
            i19 = 3;
        } else {
            i19 = i16;
        }
        if ((i18 & 512) != 0) {
            int i36 = i.f19079i0;
            i26 = 1;
        } else {
            i26 = i17;
        }
        iVar.k(g0Var, j26, jA, j27, j28, f17, jVar2, zVar2, i19, i26);
    }

    public static void d(i iVar, g0 g0Var, long j16, float f16, j jVar, z zVar, int i16, int i17, Object obj) {
        long j17;
        int i18;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawImage-gbVJVH8");
        }
        if ((i17 & 2) != 0) {
            int i19 = z1.e.f441010e;
            j17 = z1.e.f441007b;
        } else {
            j17 = j16;
        }
        float f17 = (i17 & 4) != 0 ? 1.0f : f16;
        j jVar2 = (i17 & 8) != 0 ? m.f19080a : jVar;
        z zVar2 = (i17 & 16) != 0 ? null : zVar;
        if ((i17 & 32) != 0) {
            int i26 = i.f19079i0;
            i18 = 3;
        } else {
            i18 = i16;
        }
        iVar.G(g0Var, j17, f17, jVar2, zVar2, i18);
    }

    public static /* synthetic */ void e(i iVar, p0 p0Var, a2.r rVar, float f16, j jVar, z zVar, int i16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawPath-GBMwjPU");
        }
        if ((i17 & 4) != 0) {
            f16 = 1.0f;
        }
        float f17 = f16;
        if ((i17 & 8) != 0) {
            jVar = m.f19080a;
        }
        j jVar2 = jVar;
        if ((i17 & 16) != 0) {
            zVar = null;
        }
        z zVar2 = zVar;
        if ((i17 & 32) != 0) {
            int i18 = i.f19079i0;
            i16 = 3;
        }
        iVar.n(p0Var, rVar, f17, jVar2, zVar2, i16);
    }

    public static void f(i iVar, a2.r rVar, long j16, long j17, float f16, j jVar, z zVar, int i16, int i17, Object obj) {
        long j18;
        int i18;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawRect-AsUm42w");
        }
        if ((i17 & 2) != 0) {
            int i19 = z1.e.f441010e;
            j18 = z1.e.f441007b;
        } else {
            j18 = j16;
        }
        long jI = (i17 & 4) != 0 ? i(iVar, iVar.a(), j18) : j17;
        float f17 = (i17 & 8) != 0 ? 1.0f : f16;
        j jVar2 = (i17 & 16) != 0 ? m.f19080a : jVar;
        z zVar2 = (i17 & 32) != 0 ? null : zVar;
        if ((i17 & 64) != 0) {
            int i26 = i.f19079i0;
            i18 = 3;
        } else {
            i18 = i16;
        }
        iVar.l(rVar, j18, jI, f17, jVar2, zVar2, i18);
    }

    public static void g(i iVar, long j16, long j17, long j18, float f16, j jVar, z zVar, int i16, int i17, Object obj) {
        long j19;
        int i18;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawRect-n-J9OG0");
        }
        if ((i17 & 2) != 0) {
            int i19 = z1.e.f441010e;
            j19 = z1.e.f441007b;
        } else {
            j19 = j17;
        }
        long jI = (i17 & 4) != 0 ? i(iVar, iVar.a(), j19) : j18;
        float f17 = (i17 & 8) != 0 ? 1.0f : f16;
        j jVar2 = (i17 & 16) != 0 ? m.f19080a : jVar;
        z zVar2 = (i17 & 32) != 0 ? null : zVar;
        if ((i17 & 64) != 0) {
            int i26 = i.f19079i0;
            i18 = 3;
        } else {
            i18 = i16;
        }
        iVar.T(j16, j19, jI, f17, jVar2, zVar2, i18);
    }

    public static void h(i iVar, a2.r rVar, long j16, long j17, long j18, float f16, j jVar, z zVar, int i16, int i17, Object obj) {
        long j19;
        long j26;
        int i18;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawRoundRect-ZuiqVtQ");
        }
        if ((i17 & 2) != 0) {
            int i19 = z1.e.f441010e;
            j19 = z1.e.f441007b;
        } else {
            j19 = j16;
        }
        long jI = (i17 & 4) != 0 ? i(iVar, iVar.a(), j19) : j17;
        if ((i17 & 8) != 0) {
            int i26 = z1.a.f441002b;
            j26 = z1.a.f441001a;
        } else {
            j26 = j18;
        }
        float f17 = (i17 & 16) != 0 ? 1.0f : f16;
        j jVar2 = (i17 & 32) != 0 ? m.f19080a : jVar;
        z zVar2 = (i17 & 64) != 0 ? null : zVar;
        if ((i17 & 128) != 0) {
            int i27 = i.f19079i0;
            i18 = 3;
        } else {
            i18 = i16;
        }
        iVar.H(rVar, j19, jI, j26, f17, jVar2, zVar2, i18);
    }

    public static long i(i iVar, long j16, long j17) {
        return z1.l.a(z1.k.d(j16) - z1.e.c(j17), z1.k.b(j16) - z1.e.d(j17));
    }
}
