package w0;

/* loaded from: classes12.dex */
public final class o3 implements o2.h0 {

    /* renamed from: d, reason: collision with root package name */
    public final m3 f388013d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f388014e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f388015f;

    /* renamed from: g, reason: collision with root package name */
    public final x0.c2 f388016g;

    public o3(m3 scrollerState, boolean z16, boolean z17, x0.c2 overScrollController) {
        kotlin.jvm.internal.o.g(scrollerState, "scrollerState");
        kotlin.jvm.internal.o.g(overScrollController, "overScrollController");
        this.f388013d = scrollerState;
        this.f388014e = z16;
        this.f388015f = z17;
        this.f388016g = overScrollController;
    }

    @Override // o2.h0
    public int B(o2.u uVar, o2.t measurable, int i16) {
        kotlin.jvm.internal.o.g(uVar, "<this>");
        kotlin.jvm.internal.o.g(measurable, "measurable");
        return measurable.m(i16);
    }

    @Override // o2.h0
    public int L(o2.u uVar, o2.t measurable, int i16) {
        kotlin.jvm.internal.o.g(uVar, "<this>");
        kotlin.jvm.internal.o.g(measurable, "measurable");
        return measurable.o(i16);
    }

    @Override // o2.h0
    public int e(o2.u uVar, o2.t measurable, int i16) {
        kotlin.jvm.internal.o.g(uVar, "<this>");
        kotlin.jvm.internal.o.g(measurable, "measurable");
        return measurable.h(i16);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o3)) {
            return false;
        }
        o3 o3Var = (o3) obj;
        return kotlin.jvm.internal.o.b(this.f388013d, o3Var.f388013d) && this.f388014e == o3Var.f388014e && this.f388015f == o3Var.f388015f && kotlin.jvm.internal.o.b(this.f388016g, o3Var.f388016g);
    }

    @Override // o2.h0
    public int g(o2.u uVar, o2.t measurable, int i16) {
        kotlin.jvm.internal.o.g(uVar, "<this>");
        kotlin.jvm.internal.o.g(measurable, "measurable");
        return measurable.j(i16);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = this.f388013d.hashCode() * 31;
        boolean z16 = this.f388014e;
        int i16 = z16;
        if (z16 != 0) {
            i16 = 1;
        }
        int i17 = (iHashCode + i16) * 31;
        boolean z17 = this.f388015f;
        return ((i17 + (z17 ? 1 : z17 ? 1 : 0)) * 31) + this.f388016g.hashCode();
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
        boolean z16 = this.f388015f;
        i3.a(j16, z16);
        o2.m1 m1VarP = measurable.p(i3.c.a(j16, 0, z16 ? i3.c.h(j16) : Integer.MAX_VALUE, 0, z16 ? Integer.MAX_VALUE : i3.c.g(j16), 5, null));
        int i16 = m1VarP.f316012d;
        int iH = i3.c.h(j16);
        int i17 = i16 > iH ? iH : i16;
        int i18 = m1VarP.f316013e;
        int iG = i3.c.g(j16);
        int i19 = i18 > iG ? iG : i18;
        int i26 = m1VarP.f316013e - i19;
        int i27 = m1VarP.f316012d - i17;
        if (!z16) {
            i26 = i27;
        }
        this.f388016g.g(z1.l.a(i17, i19), i26 != 0);
        return o2.u0.b(measure, i17, i19, null, new n3(this, i26, m1VarP), 4, null);
    }

    public String toString() {
        return "ScrollingLayoutModifier(scrollerState=" + this.f388013d + ", isReversed=" + this.f388014e + ", isVertical=" + this.f388015f + ", overScrollController=" + this.f388016g + ')';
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
