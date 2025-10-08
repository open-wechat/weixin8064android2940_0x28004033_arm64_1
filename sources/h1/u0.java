package h1;

/* loaded from: classes12.dex */
public final class u0 implements o2.h0 {

    /* renamed from: d, reason: collision with root package name */
    public final long f257718d;

    public u0(long j16, kotlin.jvm.internal.i iVar) {
        this.f257718d = j16;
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
        u0 u0Var = obj instanceof u0 ? (u0) obj : null;
        if (u0Var == null) {
            return false;
        }
        int i16 = i3.k.f266503d;
        return this.f257718d == u0Var.f257718d;
    }

    @Override // o2.h0
    public int g(o2.u uVar, o2.t tVar, int i16) {
        return o2.g0.c(this, uVar, tVar, i16);
    }

    public int hashCode() {
        int i16 = i3.k.f266503d;
        return Long.hashCode(this.f257718d);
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
        o2.m1 m1VarP = measurable.p(j16);
        int i16 = m1VarP.f316012d;
        long j17 = this.f257718d;
        int iMax = Math.max(i16, measure.J(i3.k.b(j17)));
        int iMax2 = Math.max(m1VarP.f316013e, measure.J(i3.k.a(j17)));
        return o2.u0.b(measure, iMax, iMax2, null, new t0(iMax, m1VarP, iMax2), 4, null);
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
