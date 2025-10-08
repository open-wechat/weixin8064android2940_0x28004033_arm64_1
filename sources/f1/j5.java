package f1;

/* loaded from: classes12.dex */
public final class j5 implements o2.h0 {

    /* renamed from: d */
    public final u4 f225133d;

    /* renamed from: e */
    public final int f225134e;

    /* renamed from: f */
    public final c3.r0 f225135f;

    /* renamed from: g */
    public final di5.a f225136g;

    public j5(u4 scrollerPosition, int i16, c3.r0 transformedText, di5.a textLayoutResultProvider) {
        kotlin.jvm.internal.o.g(scrollerPosition, "scrollerPosition");
        kotlin.jvm.internal.o.g(transformedText, "transformedText");
        kotlin.jvm.internal.o.g(textLayoutResultProvider, "textLayoutResultProvider");
        this.f225133d = scrollerPosition;
        this.f225134e = i16;
        this.f225135f = transformedText;
        this.f225136g = textLayoutResultProvider;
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
        if (!(obj instanceof j5)) {
            return false;
        }
        j5 j5Var = (j5) obj;
        return kotlin.jvm.internal.o.b(this.f225133d, j5Var.f225133d) && this.f225134e == j5Var.f225134e && kotlin.jvm.internal.o.b(this.f225135f, j5Var.f225135f) && kotlin.jvm.internal.o.b(this.f225136g, j5Var.f225136g);
    }

    @Override // o2.h0
    public int g(o2.u uVar, o2.t tVar, int i16) {
        return o2.g0.c(this, uVar, tVar, i16);
    }

    public int hashCode() {
        return (((((this.f225133d.hashCode() * 31) + Integer.hashCode(this.f225134e)) * 31) + this.f225135f.hashCode()) * 31) + this.f225136g.hashCode();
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
        o2.m1 m1VarP = measurable.p(i3.c.a(j16, 0, 0, 0, Integer.MAX_VALUE, 7, null));
        int iMin = Math.min(m1VarP.f316013e, i3.c.g(j16));
        return o2.u0.b(measure, m1VarP.f316012d, iMin, null, new i5(measure, this, m1VarP, iMin), 4, null);
    }

    public String toString() {
        return "VerticalScrollLayoutModifier(scrollerPosition=" + this.f225133d + ", cursorOffset=" + this.f225134e + ", transformedText=" + this.f225135f + ", textLayoutResultProvider=" + this.f225136g + ')';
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
