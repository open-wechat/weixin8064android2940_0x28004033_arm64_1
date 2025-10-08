package h1;

import j1.g5;

/* loaded from: classes12.dex */
public final class i {

    /* renamed from: a */
    public final j1.u2 f257486a;

    /* renamed from: b */
    public final j1.u2 f257487b;

    /* renamed from: c */
    public final j1.u2 f257488c;

    /* renamed from: d */
    public final j1.u2 f257489d;

    /* renamed from: e */
    public final j1.u2 f257490e;

    /* renamed from: f */
    public final j1.u2 f257491f;

    /* renamed from: g */
    public final j1.u2 f257492g;

    /* renamed from: h */
    public final j1.u2 f257493h;

    /* renamed from: i */
    public final j1.u2 f257494i;

    /* renamed from: j */
    public final j1.u2 f257495j;

    /* renamed from: k */
    public final j1.u2 f257496k;

    /* renamed from: l */
    public final j1.u2 f257497l;

    /* renamed from: m */
    public final j1.u2 f257498m;

    public i(long j16, long j17, long j18, long j19, long j26, long j27, long j28, long j29, long j36, long j37, long j38, long j39, boolean z16, kotlin.jvm.internal.i iVar) {
        a2.y yVar = new a2.y(j16);
        g5 g5Var = g5.f275617a;
        this.f257486a = j1.r4.b(yVar, g5Var);
        this.f257487b = j1.r4.b(new a2.y(j17), g5Var);
        this.f257488c = j1.r4.b(new a2.y(j18), g5Var);
        this.f257489d = j1.r4.b(new a2.y(j19), g5Var);
        this.f257490e = j1.r4.b(new a2.y(j26), g5Var);
        this.f257491f = j1.r4.b(new a2.y(j27), g5Var);
        this.f257492g = j1.r4.b(new a2.y(j28), g5Var);
        this.f257493h = j1.r4.b(new a2.y(j29), g5Var);
        this.f257494i = j1.r4.b(new a2.y(j36), g5Var);
        this.f257495j = j1.r4.b(new a2.y(j37), g5Var);
        this.f257496k = j1.r4.b(new a2.y(j38), g5Var);
        this.f257497l = j1.r4.b(new a2.y(j39), g5Var);
        this.f257498m = j1.r4.b(Boolean.valueOf(z16), g5Var);
    }

    public static i a(i iVar, long j16, long j17, long j18, long j19, long j26, long j27, long j28, long j29, long j36, long j37, long j38, long j39, boolean z16, int i16, Object obj) {
        long jG = (i16 & 1) != 0 ? iVar.g() : j16;
        long j46 = (i16 & 2) != 0 ? ((a2.y) ((j1.p4) iVar.f257487b).getValue()).f779a : j17;
        long j47 = (i16 & 4) != 0 ? ((a2.y) ((j1.p4) iVar.f257488c).getValue()).f779a : j18;
        long jH = (i16 & 8) != 0 ? iVar.h() : j19;
        long jB = (i16 & 16) != 0 ? iVar.b() : j26;
        long jI = (i16 & 32) != 0 ? iVar.i() : j27;
        long jC = (i16 & 64) != 0 ? iVar.c() : j28;
        long jD = (i16 & 128) != 0 ? iVar.d() : j29;
        long jE = (i16 & 256) != 0 ? iVar.e() : j36;
        long j48 = (i16 & 512) != 0 ? ((a2.y) ((j1.p4) iVar.f257495j).getValue()).f779a : j37;
        long jF = (i16 & 1024) != 0 ? iVar.f() : j38;
        long j49 = (i16 & 2048) != 0 ? ((a2.y) ((j1.p4) iVar.f257497l).getValue()).f779a : j39;
        boolean zJ = (i16 & 4096) != 0 ? iVar.j() : z16;
        iVar.getClass();
        return new i(jG, j46, j47, jH, jB, jI, jC, jD, jE, j48, jF, j49, zJ, null);
    }

    public final long b() {
        return ((a2.y) this.f257490e.getValue()).f779a;
    }

    public final long c() {
        return ((a2.y) this.f257492g.getValue()).f779a;
    }

    public final long d() {
        return ((a2.y) this.f257493h.getValue()).f779a;
    }

    public final long e() {
        return ((a2.y) this.f257494i.getValue()).f779a;
    }

    public final long f() {
        return ((a2.y) this.f257496k.getValue()).f779a;
    }

    public final long g() {
        return ((a2.y) this.f257486a.getValue()).f779a;
    }

    public final long h() {
        return ((a2.y) this.f257489d.getValue()).f779a;
    }

    public final long i() {
        return ((a2.y) this.f257491f.getValue()).f779a;
    }

    public final boolean j() {
        return ((Boolean) this.f257498m.getValue()).booleanValue();
    }

    public String toString() {
        return "Colors(primary=" + ((Object) a2.y.i(g())) + ", primaryVariant=" + ((Object) a2.y.i(((a2.y) ((j1.p4) this.f257487b).getValue()).f779a)) + ", secondary=" + ((Object) a2.y.i(((a2.y) ((j1.p4) this.f257488c).getValue()).f779a)) + ", secondaryVariant=" + ((Object) a2.y.i(h())) + ", background=" + ((Object) a2.y.i(b())) + ", surface=" + ((Object) a2.y.i(i())) + ", error=" + ((Object) a2.y.i(c())) + ", onPrimary=" + ((Object) a2.y.i(d())) + ", onSecondary=" + ((Object) a2.y.i(e())) + ", onBackground=" + ((Object) a2.y.i(((a2.y) ((j1.p4) this.f257495j).getValue()).f779a)) + ", onSurface=" + ((Object) a2.y.i(f())) + ", onError=" + ((Object) a2.y.i(((a2.y) ((j1.p4) this.f257497l).getValue()).f779a)) + ", isLight=" + j() + ')';
    }
}
