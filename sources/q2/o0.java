package q2;

import android.graphics.Paint;

/* loaded from: classes12.dex */
public final class o0 implements c2.i, c2.f {

    /* renamed from: d, reason: collision with root package name */
    public final c2.c f332451d;

    /* renamed from: e, reason: collision with root package name */
    public o f332452e;

    public o0(c2.c canvasDrawScope, int i16, kotlin.jvm.internal.i iVar) {
        canvasDrawScope = (i16 & 1) != 0 ? new c2.c() : canvasDrawScope;
        kotlin.jvm.internal.o.g(canvasDrawScope, "canvasDrawScope");
        this.f332451d = canvasDrawScope;
    }

    @Override // i3.f
    public long A(long j16) {
        c2.c cVar = this.f332451d;
        cVar.getClass();
        return i3.e.e(cVar, j16);
    }

    @Override // i3.f
    public long D(float f16) {
        c2.c cVar = this.f332451d;
        cVar.getClass();
        return i3.e.f(cVar, f16);
    }

    @Override // c2.i
    public void G(a2.g0 image, long j16, float f16, c2.j style, a2.z zVar, int i16) {
        kotlin.jvm.internal.o.g(image, "image");
        kotlin.jvm.internal.o.g(style, "style");
        this.f332451d.G(image, j16, f16, style, zVar, i16);
    }

    @Override // c2.i
    public void H(a2.r brush, long j16, long j17, long j18, float f16, c2.j style, a2.z zVar, int i16) {
        kotlin.jvm.internal.o.g(brush, "brush");
        kotlin.jvm.internal.o.g(style, "style");
        this.f332451d.H(brush, j16, j17, j18, f16, style, zVar, i16);
    }

    @Override // i3.f
    public int J(float f16) {
        c2.c cVar = this.f332451d;
        cVar.getClass();
        return i3.e.a(cVar, f16);
    }

    @Override // i3.f
    public float M(long j16) {
        c2.c cVar = this.f332451d;
        cVar.getClass();
        return i3.e.d(cVar, j16);
    }

    @Override // i3.f
    public float Q(float f16) {
        return f16 * this.f332451d.getDensity();
    }

    @Override // c2.i
    public void T(long j16, long j17, long j18, float f16, c2.j style, a2.z zVar, int i16) {
        kotlin.jvm.internal.o.g(style, "style");
        this.f332451d.T(j16, j17, j18, f16, style, zVar, i16);
    }

    @Override // c2.i
    public long a() {
        return this.f332451d.a();
    }

    public void b() {
        a2.u uVarA = ((c2.b) u()).a();
        o oVar = this.f332452e;
        kotlin.jvm.internal.o.d(oVar);
        o oVar2 = (o) oVar.f332455f;
        if (oVar2 != null) {
            oVar2.c(uVarA);
        } else {
            oVar.f332453d.v0(uVarA);
        }
    }

    public void c(a2.r brush, long j16, long j17, float f16, int i16, a2.q0 q0Var, float f17, a2.z zVar, int i17) {
        kotlin.jvm.internal.o.g(brush, "brush");
        c2.c cVar = this.f332451d;
        cVar.getClass();
        a2.u uVar = cVar.f19073d.f19069c;
        a2.n0 n0Var = cVar.f19076g;
        a2.n0 n0Var2 = n0Var;
        if (n0Var == null) {
            a2.g gVar = new a2.g();
            gVar.l(1);
            cVar.f19076g = gVar;
            n0Var2 = gVar;
        }
        brush.a(cVar.a(), n0Var2, f17);
        a2.g gVar2 = (a2.g) n0Var2;
        if (!kotlin.jvm.internal.o.b(gVar2.f716d, zVar)) {
            gVar2.f(zVar);
        }
        if (!(gVar2.f714b == i17)) {
            gVar2.d(i17);
        }
        Paint paint = gVar2.f713a;
        kotlin.jvm.internal.o.g(paint, "<this>");
        if (!(paint.getStrokeWidth() == f16)) {
            gVar2.k(f16);
        }
        if (!(paint.getStrokeMiter() == 4.0f)) {
            paint.setStrokeMiter(4.0f);
        }
        if (!(gVar2.a() == i16)) {
            gVar2.i(i16);
        }
        if (!(gVar2.b() == 0)) {
            gVar2.j(0);
        }
        if (!kotlin.jvm.internal.o.b(null, q0Var)) {
            s.e.a(q0Var);
            paint.setPathEffect(null);
        }
        if (!(paint.isFilterBitmap())) {
            gVar2.g(1);
        }
        uVar.d(j16, j17, n0Var2);
    }

    @Override // i3.f
    public long d(long j16) {
        c2.c cVar = this.f332451d;
        cVar.getClass();
        return i3.e.c(cVar, j16);
    }

    public void e(long j16, long j17, long j18, long j19, c2.j style, float f16, a2.z zVar, int i16) {
        kotlin.jvm.internal.o.g(style, "style");
        c2.c cVar = this.f332451d;
        cVar.getClass();
        cVar.f19073d.f19069c.e(z1.e.c(j17), z1.e.d(j17), z1.e.c(j17) + z1.k.d(j18), z1.e.d(j17) + z1.k.b(j18), z1.a.b(j19), z1.a.c(j19), c2.c.b(cVar, j16, style, f16, zVar, i16, 0, 32, null));
    }

    @Override // c2.i
    public void f(long j16, long j17, long j18, float f16, int i16, a2.q0 q0Var, float f17, a2.z zVar, int i17) {
        this.f332451d.f(j16, j17, j18, f16, i16, q0Var, f17, zVar, i17);
    }

    @Override // i3.f
    public float getDensity() {
        return this.f332451d.getDensity();
    }

    @Override // i3.f
    public float getFontScale() {
        return this.f332451d.getFontScale();
    }

    @Override // c2.i
    public i3.s getLayoutDirection() {
        return this.f332451d.f19073d.f19068b;
    }

    @Override // c2.i
    public void i(long j16, float f16, float f17, boolean z16, long j17, long j18, float f18, c2.j style, a2.z zVar, int i16) {
        kotlin.jvm.internal.o.g(style, "style");
        this.f332451d.i(j16, f16, f17, z16, j17, j18, f18, style, zVar, i16);
    }

    @Override // c2.i
    public void k(a2.g0 image, long j16, long j17, long j18, long j19, float f16, c2.j style, a2.z zVar, int i16, int i17) {
        kotlin.jvm.internal.o.g(image, "image");
        kotlin.jvm.internal.o.g(style, "style");
        this.f332451d.k(image, j16, j17, j18, j19, f16, style, zVar, i16, i17);
    }

    @Override // c2.i
    public void l(a2.r brush, long j16, long j17, float f16, c2.j style, a2.z zVar, int i16) {
        kotlin.jvm.internal.o.g(brush, "brush");
        kotlin.jvm.internal.o.g(style, "style");
        this.f332451d.l(brush, j16, j17, f16, style, zVar, i16);
    }

    @Override // c2.i
    public void n(a2.p0 path, a2.r brush, float f16, c2.j style, a2.z zVar, int i16) {
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(brush, "brush");
        kotlin.jvm.internal.o.g(style, "style");
        this.f332451d.n(path, brush, f16, style, zVar, i16);
    }

    @Override // i3.f
    public float r(int i16) {
        c2.c cVar = this.f332451d;
        cVar.getClass();
        return i3.e.b(cVar, i16);
    }

    @Override // i3.f
    public float s(float f16) {
        return f16 / this.f332451d.getDensity();
    }

    @Override // c2.i
    public void t(long j16, float f16, long j17, float f17, c2.j style, a2.z zVar, int i16) {
        kotlin.jvm.internal.o.g(style, "style");
        this.f332451d.t(j16, f16, j17, f17, style, zVar, i16);
    }

    @Override // c2.i
    public c2.g u() {
        return this.f332451d.f19074e;
    }

    @Override // c2.i
    public long z() {
        return this.f332451d.z();
    }
}
