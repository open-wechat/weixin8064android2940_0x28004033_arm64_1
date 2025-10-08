package o2;

/* loaded from: classes12.dex */
public final class y0 implements q0 {

    /* renamed from: d, reason: collision with root package name */
    public final t f316064d;

    /* renamed from: e, reason: collision with root package name */
    public final a1 f316065e;

    /* renamed from: f, reason: collision with root package name */
    public final b1 f316066f;

    public y0(t measurable, a1 minMax, b1 widthHeight) {
        kotlin.jvm.internal.o.g(measurable, "measurable");
        kotlin.jvm.internal.o.g(minMax, "minMax");
        kotlin.jvm.internal.o.g(widthHeight, "widthHeight");
        this.f316064d = measurable;
        this.f316065e = minMax;
        this.f316066f = widthHeight;
    }

    @Override // o2.t
    public Object g() {
        return this.f316064d.g();
    }

    @Override // o2.t
    public int h(int i16) {
        return this.f316064d.h(i16);
    }

    @Override // o2.t
    public int j(int i16) {
        return this.f316064d.j(i16);
    }

    @Override // o2.t
    public int m(int i16) {
        return this.f316064d.m(i16);
    }

    @Override // o2.t
    public int o(int i16) {
        return this.f316064d.o(i16);
    }

    @Override // o2.q0
    public m1 p(long j16) {
        b1 b1Var = b1.Width;
        a1 a1Var = a1.Max;
        a1 a1Var2 = this.f316065e;
        t tVar = this.f316064d;
        if (this.f316066f == b1Var) {
            return new z0(a1Var2 == a1Var ? tVar.o(i3.c.g(j16)) : tVar.m(i3.c.g(j16)), i3.c.g(j16));
        }
        return new z0(i3.c.h(j16), a1Var2 == a1Var ? tVar.h(i3.c.h(j16)) : tVar.j(i3.c.h(j16)));
    }
}
