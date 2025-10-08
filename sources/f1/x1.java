package f1;

/* loaded from: classes12.dex */
public final class x1 implements o2.h0 {

    /* renamed from: d */
    public final u4 f225372d;

    /* renamed from: e */
    public final int f225373e;

    /* renamed from: f */
    public final c3.r0 f225374f;

    /* renamed from: g */
    public final di5.a f225375g;

    public x1(u4 scrollerPosition, int i16, c3.r0 transformedText, di5.a textLayoutResultProvider) {
        kotlin.jvm.internal.o.g(scrollerPosition, "scrollerPosition");
        kotlin.jvm.internal.o.g(transformedText, "transformedText");
        kotlin.jvm.internal.o.g(textLayoutResultProvider, "textLayoutResultProvider");
        this.f225372d = scrollerPosition;
        this.f225373e = i16;
        this.f225374f = transformedText;
        this.f225375g = textLayoutResultProvider;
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
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x1)) {
            return false;
        }
        x1 x1Var = (x1) obj;
        return kotlin.jvm.internal.o.b(this.f225372d, x1Var.f225372d) && this.f225373e == x1Var.f225373e && kotlin.jvm.internal.o.b(this.f225374f, x1Var.f225374f) && kotlin.jvm.internal.o.b(this.f225375g, x1Var.f225375g);
    }

    @Override // o2.h0
    public int g(o2.u uVar, o2.t tVar, int i16) {
        return o2.g0.c(this, uVar, tVar, i16);
    }

    public int hashCode() {
        return (((((this.f225372d.hashCode() * 31) + Integer.hashCode(this.f225373e)) * 31) + this.f225374f.hashCode()) * 31) + this.f225375g.hashCode();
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
        o2.m1 m1VarP = measurable.p(measurable.o(i3.c.g(j16)) < i3.c.h(j16) ? j16 : i3.c.a(j16, 0, Integer.MAX_VALUE, 0, 0, 13, null));
        int iMin = Math.min(m1VarP.f316012d, i3.c.h(j16));
        return o2.u0.b(measure, iMin, m1VarP.f316013e, null, new w1(measure, this, m1VarP, iMin), 4, null);
    }

    public String toString() {
        return "HorizontalScrollLayoutModifier(scrollerPosition=" + this.f225372d + ", cursorOffset=" + this.f225373e + ", transformedText=" + this.f225374f + ", textLayoutResultProvider=" + this.f225375g + ')';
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
