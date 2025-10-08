package a1;

/* loaded from: classes12.dex */
public final class c1 implements o2.q1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f1 f136d;

    public c1(f1 f1Var) {
        this.f136d = f1Var;
    }

    @Override // o2.q1
    public void P(o2.p1 remeasurement) {
        kotlin.jvm.internal.o.g(remeasurement, "remeasurement");
        this.f136d.f201j = remeasurement;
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
