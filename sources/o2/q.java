package o2;

/* loaded from: classes12.dex */
public final class q implements q0 {

    /* renamed from: d, reason: collision with root package name */
    public final t f316040d;

    /* renamed from: e, reason: collision with root package name */
    public final v f316041e;

    /* renamed from: f, reason: collision with root package name */
    public final w f316042f;

    public q(t measurable, v minMax, w widthHeight) {
        kotlin.jvm.internal.o.g(measurable, "measurable");
        kotlin.jvm.internal.o.g(minMax, "minMax");
        kotlin.jvm.internal.o.g(widthHeight, "widthHeight");
        this.f316040d = measurable;
        this.f316041e = minMax;
        this.f316042f = widthHeight;
    }

    @Override // o2.t
    public Object g() {
        return this.f316040d.g();
    }

    @Override // o2.t
    public int h(int i16) {
        return this.f316040d.h(i16);
    }

    @Override // o2.t
    public int j(int i16) {
        return this.f316040d.j(i16);
    }

    @Override // o2.t
    public int m(int i16) {
        return this.f316040d.m(i16);
    }

    @Override // o2.t
    public int o(int i16) {
        return this.f316040d.o(i16);
    }

    @Override // o2.q0
    public m1 p(long j16) {
        w wVar = w.Width;
        v vVar = v.Max;
        v vVar2 = this.f316041e;
        t tVar = this.f316040d;
        if (this.f316042f == wVar) {
            return new r(vVar2 == vVar ? tVar.o(i3.c.g(j16)) : tVar.m(i3.c.g(j16)), i3.c.g(j16));
        }
        return new r(i3.c.h(j16), vVar2 == vVar ? tVar.h(i3.c.h(j16)) : tVar.j(i3.c.h(j16)));
    }
}
