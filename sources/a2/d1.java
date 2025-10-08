package a2;

import androidx.compose.ui.platform.i3;
import o2.m1;

/* loaded from: classes12.dex */
public final class d1 extends i3 implements o2.h0 {

    /* renamed from: d */
    public final float f694d;

    /* renamed from: e */
    public final float f695e;

    /* renamed from: f */
    public final float f696f;

    /* renamed from: g */
    public final float f697g;

    /* renamed from: h */
    public final float f698h;

    /* renamed from: i */
    public final float f699i;

    /* renamed from: m */
    public final float f700m;

    /* renamed from: n */
    public final float f701n;

    /* renamed from: o */
    public final float f702o;

    /* renamed from: p */
    public final float f703p;

    /* renamed from: q */
    public final long f704q;

    /* renamed from: r */
    public final a1 f705r;

    /* renamed from: s */
    public final boolean f706s;

    /* renamed from: t */
    public final long f707t;

    /* renamed from: u */
    public final long f708u;

    /* renamed from: v */
    public final di5.l f709v;

    public d1(float f16, float f17, float f18, float f19, float f26, float f27, float f28, float f29, float f36, float f37, long j16, a1 a1Var, boolean z16, w0 w0Var, long j17, long j18, di5.l lVar, kotlin.jvm.internal.i iVar) {
        super(lVar);
        this.f694d = f16;
        this.f695e = f17;
        this.f696f = f18;
        this.f697g = f19;
        this.f698h = f26;
        this.f699i = f27;
        this.f700m = f28;
        this.f701n = f29;
        this.f702o = f36;
        this.f703p = f37;
        this.f704q = j16;
        this.f705r = a1Var;
        this.f706s = z16;
        this.f707t = j17;
        this.f708u = j18;
        this.f709v = new b1(this);
    }

    @Override // o2.h0
    public int B(o2.u uVar, o2.t tVar, int i16) {
        return o2.g0.d(this, uVar, tVar, i16);
    }

    @Override // o2.h0
    public int L(o2.u uVar, o2.t tVar, int i16) {
        return o2.g0.b(this, uVar, tVar, i16);
    }

    @Override // o2.h0
    public int e(o2.u uVar, o2.t tVar, int i16) {
        return o2.g0.a(this, uVar, tVar, i16);
    }

    public boolean equals(Object obj) {
        d1 d1Var = obj instanceof d1 ? (d1) obj : null;
        if (d1Var == null) {
            return false;
        }
        if (!(this.f694d == d1Var.f694d)) {
            return false;
        }
        if (!(this.f695e == d1Var.f695e)) {
            return false;
        }
        if (!(this.f696f == d1Var.f696f)) {
            return false;
        }
        if (!(this.f697g == d1Var.f697g)) {
            return false;
        }
        if (!(this.f698h == d1Var.f698h)) {
            return false;
        }
        if (!(this.f699i == d1Var.f699i)) {
            return false;
        }
        if (!(this.f700m == d1Var.f700m)) {
            return false;
        }
        if (!(this.f701n == d1Var.f701n)) {
            return false;
        }
        if (!(this.f702o == d1Var.f702o)) {
            return false;
        }
        if (!(this.f703p == d1Var.f703p)) {
            return false;
        }
        int i16 = i1.f731c;
        return ((this.f704q > d1Var.f704q ? 1 : (this.f704q == d1Var.f704q ? 0 : -1)) == 0) && kotlin.jvm.internal.o.b(this.f705r, d1Var.f705r) && this.f706s == d1Var.f706s && kotlin.jvm.internal.o.b(null, null) && y.c(this.f707t, d1Var.f707t) && y.c(this.f708u, d1Var.f708u);
    }

    @Override // o2.h0
    public int g(o2.u uVar, o2.t tVar, int i16) {
        return o2.g0.c(this, uVar, tVar, i16);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((Float.hashCode(this.f694d) * 31) + Float.hashCode(this.f695e)) * 31) + Float.hashCode(this.f696f)) * 31) + Float.hashCode(this.f697g)) * 31) + Float.hashCode(this.f698h)) * 31) + Float.hashCode(this.f699i)) * 31) + Float.hashCode(this.f700m)) * 31) + Float.hashCode(this.f701n)) * 31) + Float.hashCode(this.f702o)) * 31) + Float.hashCode(this.f703p)) * 31;
        int i16 = i1.f731c;
        int iHashCode2 = (((((((iHashCode + Long.hashCode(this.f704q)) * 31) + this.f705r.hashCode()) * 31) + Boolean.hashCode(this.f706s)) * 31) + 0) * 31;
        int i17 = y.f778k;
        return ((iHashCode2 + Long.hashCode(this.f707t)) * 31) + Long.hashCode(this.f708u);
    }

    @Override // v1.t
    public boolean m(di5.l predicate) {
        kotlin.jvm.internal.o.g(predicate, "predicate");
        return v1.r.a(this, predicate);
    }

    @Override // v1.t
    public v1.t p(v1.t other) {
        kotlin.jvm.internal.o.g(other, "other");
        return v1.q.a(this, other);
    }

    @Override // o2.h0
    public o2.t0 q(o2.w0 measure, o2.q0 measurable, long j16) {
        kotlin.jvm.internal.o.g(measure, "$this$measure");
        kotlin.jvm.internal.o.g(measurable, "measurable");
        m1 m1VarP = measurable.p(j16);
        return o2.u0.b(measure, m1VarP.f316012d, m1VarP.f316013e, null, new c1(m1VarP, this), 4, null);
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("SimpleGraphicsLayerModifier(scaleX=");
        sb6.append(this.f694d);
        sb6.append(", scaleY=");
        sb6.append(this.f695e);
        sb6.append(", alpha = ");
        sb6.append(this.f696f);
        sb6.append(", translationX=");
        sb6.append(this.f697g);
        sb6.append(", translationY=");
        sb6.append(this.f698h);
        sb6.append(", shadowElevation=");
        sb6.append(this.f699i);
        sb6.append(", rotationX=");
        sb6.append(this.f700m);
        sb6.append(", rotationY=");
        sb6.append(this.f701n);
        sb6.append(", rotationZ=");
        sb6.append(this.f702o);
        sb6.append(", cameraDistance=");
        sb6.append(this.f703p);
        sb6.append(", transformOrigin=");
        int i16 = i1.f731c;
        sb6.append((Object) ("TransformOrigin(packedValue=" + this.f704q + ')'));
        sb6.append(", shape=");
        sb6.append(this.f705r);
        sb6.append(", clip=");
        sb6.append(this.f706s);
        sb6.append(", renderEffect=null, ambientShadowColor=");
        sb6.append((Object) y.i(this.f707t));
        sb6.append(", spotShadowColor=");
        sb6.append((Object) y.i(this.f708u));
        sb6.append(')');
        return sb6.toString();
    }

    @Override // v1.t
    public Object w(Object obj, di5.p operation) {
        kotlin.jvm.internal.o.g(operation, "operation");
        return operation.invoke(this, obj);
    }

    @Override // v1.t
    public Object x(Object obj, di5.p operation) {
        kotlin.jvm.internal.o.g(operation, "operation");
        return operation.invoke(obj, this);
    }
}
