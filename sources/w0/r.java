package w0;

/* loaded from: classes12.dex */
public final class r implements p2.b {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1.u2 f388030d;

    public r(j1.u2 u2Var) {
        this.f388030d = u2Var;
    }

    @Override // p2.b
    public void N(p2.e scope) {
        kotlin.jvm.internal.o.g(scope, "scope");
        this.f388030d.setValue(scope.a(x0.d3.f418701b));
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
