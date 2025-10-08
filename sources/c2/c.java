package c2;

import a2.a0;
import a2.g0;
import a2.n0;
import a2.p0;
import a2.q0;
import a2.r;
import a2.u;
import a2.y;
import a2.z;
import android.graphics.Paint;
import i3.s;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class c implements i {

    /* renamed from: d, reason: collision with root package name */
    public final a f19073d = new a(null, null, null, 0, 15, null);

    /* renamed from: e, reason: collision with root package name */
    public final g f19074e = new b(this);

    /* renamed from: f, reason: collision with root package name */
    public n0 f19075f;

    /* renamed from: g, reason: collision with root package name */
    public n0 f19076g;

    public static n0 b(c cVar, long j16, j jVar, float f16, z zVar, int i16, int i17, int i18, Object obj) {
        if ((i18 & 32) != 0) {
            i17 = 1;
        }
        n0 n0VarH = cVar.h(jVar);
        long jG = cVar.g(j16, f16);
        a2.g gVar = (a2.g) n0VarH;
        Paint paint = gVar.f713a;
        o.g(paint, "<this>");
        if (!y.c(a0.b(paint.getColor()), jG)) {
            gVar.e(jG);
        }
        if (gVar.f715c != null) {
            gVar.h(null);
        }
        if (!o.b(gVar.f716d, zVar)) {
            gVar.f(zVar);
        }
        if (!(gVar.f714b == i16)) {
            gVar.d(i16);
        }
        Paint paint2 = gVar.f713a;
        o.g(paint2, "<this>");
        if (!(paint2.isFilterBitmap() == i17)) {
            gVar.g(i17);
        }
        return n0VarH;
    }

    public static /* synthetic */ n0 e(c cVar, r rVar, j jVar, float f16, z zVar, int i16, int i17, int i18, Object obj) {
        if ((i18 & 32) != 0) {
            i17 = 1;
        }
        return cVar.c(rVar, jVar, f16, zVar, i16, i17);
    }

    @Override // i3.f
    public long A(long j16) {
        return i3.e.e(this, j16);
    }

    @Override // i3.f
    public long D(float f16) {
        return i3.e.f(this, f16);
    }

    @Override // c2.i
    public void G(g0 image, long j16, float f16, j style, z zVar, int i16) {
        o.g(image, "image");
        o.g(style, "style");
        this.f19073d.f19069c.j(image, j16, e(this, null, style, f16, zVar, i16, 0, 32, null));
    }

    @Override // c2.i
    public void H(r brush, long j16, long j17, long j18, float f16, j style, z zVar, int i16) {
        o.g(brush, "brush");
        o.g(style, "style");
        this.f19073d.f19069c.e(z1.e.c(j16), z1.e.d(j16), z1.e.c(j16) + z1.k.d(j17), z1.e.d(j16) + z1.k.b(j17), z1.a.b(j18), z1.a.c(j18), e(this, brush, style, f16, zVar, i16, 0, 32, null));
    }

    @Override // i3.f
    public int J(float f16) {
        return i3.e.a(this, f16);
    }

    @Override // i3.f
    public float M(long j16) {
        return i3.e.d(this, j16);
    }

    @Override // i3.f
    public float Q(float f16) {
        return f16 * getDensity();
    }

    @Override // c2.i
    public void T(long j16, long j17, long j18, float f16, j style, z zVar, int i16) {
        o.g(style, "style");
        this.f19073d.f19069c.r(z1.e.c(j17), z1.e.d(j17), z1.e.c(j17) + z1.k.d(j18), z1.e.d(j17) + z1.k.b(j18), b(this, j16, style, f16, zVar, i16, 0, 32, null));
    }

    @Override // c2.i
    public long a() {
        return ((b) u()).b();
    }

    public final n0 c(r rVar, j jVar, float f16, z zVar, int i16, int i17) {
        n0 n0VarH = h(jVar);
        if (rVar != null) {
            rVar.a(a(), n0VarH, f16);
        } else {
            a2.g gVar = (a2.g) n0VarH;
            Paint paint = gVar.f713a;
            o.g(paint, "<this>");
            if (!(((float) paint.getAlpha()) / 255.0f == f16)) {
                gVar.c(f16);
            }
        }
        a2.g gVar2 = (a2.g) n0VarH;
        if (!o.b(gVar2.f716d, zVar)) {
            gVar2.f(zVar);
        }
        if (!(gVar2.f714b == i16)) {
            gVar2.d(i16);
        }
        Paint paint2 = gVar2.f713a;
        o.g(paint2, "<this>");
        if (!(paint2.isFilterBitmap() == i17)) {
            gVar2.g(i17);
        }
        return n0VarH;
    }

    @Override // i3.f
    public long d(long j16) {
        return i3.e.c(this, j16);
    }

    @Override // c2.i
    public void f(long j16, long j17, long j18, float f16, int i16, q0 q0Var, float f17, z zVar, int i17) {
        u uVar = this.f19073d.f19069c;
        n0 n0Var = this.f19076g;
        n0 n0Var2 = n0Var;
        if (n0Var == null) {
            a2.g gVar = new a2.g();
            gVar.l(1);
            this.f19076g = gVar;
            n0Var2 = gVar;
        }
        long jG = g(j16, f17);
        a2.g gVar2 = (a2.g) n0Var2;
        Paint paint = gVar2.f713a;
        o.g(paint, "<this>");
        if (!y.c(a0.b(paint.getColor()), jG)) {
            gVar2.e(jG);
        }
        if (gVar2.f715c != null) {
            gVar2.h(null);
        }
        if (!o.b(gVar2.f716d, zVar)) {
            gVar2.f(zVar);
        }
        if (!(gVar2.f714b == i17)) {
            gVar2.d(i17);
        }
        Paint paint2 = gVar2.f713a;
        o.g(paint2, "<this>");
        if (!(paint2.getStrokeWidth() == f16)) {
            gVar2.k(f16);
        }
        o.g(paint2, "<this>");
        if (!(paint2.getStrokeMiter() == 4.0f)) {
            o.g(paint2, "<this>");
            paint2.setStrokeMiter(4.0f);
        }
        if (!(gVar2.a() == i16)) {
            gVar2.i(i16);
        }
        if (!(gVar2.b() == 0)) {
            gVar2.j(0);
        }
        if (!o.b(null, q0Var)) {
            o.g(paint2, "<this>");
            s.e.a(q0Var);
            paint2.setPathEffect(null);
        }
        o.g(paint2, "<this>");
        if (!(paint2.isFilterBitmap())) {
            gVar2.g(1);
        }
        uVar.d(j17, j18, n0Var2);
    }

    public final long g(long j16, float f16) {
        return !((f16 > 1.0f ? 1 : (f16 == 1.0f ? 0 : -1)) == 0) ? y.b(j16, y.d(j16) * f16, 0.0f, 0.0f, 0.0f, 14, null) : j16;
    }

    @Override // i3.f
    public float getDensity() {
        return this.f19073d.f19067a.getDensity();
    }

    @Override // i3.f
    public float getFontScale() {
        return this.f19073d.f19067a.getFontScale();
    }

    @Override // c2.i
    public s getLayoutDirection() {
        return this.f19073d.f19068b;
    }

    public final n0 h(j jVar) {
        if (o.b(jVar, m.f19080a)) {
            n0 n0Var = this.f19075f;
            if (n0Var != null) {
                return n0Var;
            }
            a2.g gVar = new a2.g();
            gVar.l(0);
            this.f19075f = gVar;
            return gVar;
        }
        if (!(jVar instanceof n)) {
            throw new oh5.j();
        }
        n0 n0Var2 = this.f19076g;
        n0 n0Var3 = n0Var2;
        if (n0Var2 == null) {
            a2.g gVar2 = new a2.g();
            gVar2.l(1);
            this.f19076g = gVar2;
            n0Var3 = gVar2;
        }
        a2.g gVar3 = (a2.g) n0Var3;
        Paint paint = gVar3.f713a;
        o.g(paint, "<this>");
        float strokeWidth = paint.getStrokeWidth();
        n nVar = (n) jVar;
        float f16 = nVar.f19081a;
        if (!(strokeWidth == f16)) {
            gVar3.k(f16);
        }
        int iA = gVar3.a();
        int i16 = nVar.f19083c;
        if (!(iA == i16)) {
            gVar3.i(i16);
        }
        Paint paint2 = gVar3.f713a;
        o.g(paint2, "<this>");
        float strokeMiter = paint2.getStrokeMiter();
        float f17 = nVar.f19082b;
        if (!(strokeMiter == f17)) {
            o.g(paint2, "<this>");
            paint2.setStrokeMiter(f17);
        }
        int iB = gVar3.b();
        int i17 = nVar.f19084d;
        if (!(iB == i17)) {
            gVar3.j(i17);
        }
        if (!o.b(null, null)) {
            o.g(paint2, "<this>");
            paint2.setPathEffect(null);
        }
        return n0Var3;
    }

    @Override // c2.i
    public void i(long j16, float f16, float f17, boolean z16, long j17, long j18, float f18, j style, z zVar, int i16) {
        o.g(style, "style");
        this.f19073d.f19069c.t(z1.e.c(j17), z1.e.d(j17), z1.e.c(j17) + z1.k.d(j18), z1.e.d(j17) + z1.k.b(j18), f16, f17, z16, b(this, j16, style, f18, zVar, i16, 0, 32, null));
    }

    @Override // c2.i
    public void k(g0 image, long j16, long j17, long j18, long j19, float f16, j style, z zVar, int i16, int i17) {
        o.g(image, "image");
        o.g(style, "style");
        this.f19073d.f19069c.i(image, j16, j17, j18, j19, c(null, style, f16, zVar, i16, i17));
    }

    @Override // c2.i
    public void l(r brush, long j16, long j17, float f16, j style, z zVar, int i16) {
        o.g(brush, "brush");
        o.g(style, "style");
        this.f19073d.f19069c.r(z1.e.c(j16), z1.e.d(j16), z1.e.c(j16) + z1.k.d(j17), z1.e.d(j16) + z1.k.b(j17), e(this, brush, style, f16, zVar, i16, 0, 32, null));
    }

    @Override // c2.i
    public void n(p0 path, r brush, float f16, j style, z zVar, int i16) {
        o.g(path, "path");
        o.g(brush, "brush");
        o.g(style, "style");
        this.f19073d.f19069c.n(path, e(this, brush, style, f16, zVar, i16, 0, 32, null));
    }

    @Override // i3.f
    public float r(int i16) {
        return i3.e.b(this, i16);
    }

    @Override // i3.f
    public float s(float f16) {
        return f16 / getDensity();
    }

    @Override // c2.i
    public void t(long j16, float f16, long j17, float f17, j style, z zVar, int i16) {
        o.g(style, "style");
        this.f19073d.f19069c.p(j17, f16, b(this, j16, style, f17, zVar, i16, 0, 32, null));
    }

    @Override // c2.i
    public g u() {
        return this.f19074e;
    }

    @Override // c2.i
    public long z() {
        return z1.l.b(((b) u()).b());
    }
}
