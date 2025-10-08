package b1;

/* loaded from: classes12.dex */
public final class o1 implements o2.q1 {

    /* renamed from: d */
    public final /* synthetic */ r1 f10765d;

    public o1(r1 r1Var) {
        this.f10765d = r1Var;
    }

    @Override // o2.q1
    public void P(o2.p1 remeasurement) {
        kotlin.jvm.internal.o.g(remeasurement, "remeasurement");
        this.f10765d.f10805m = remeasurement;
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
