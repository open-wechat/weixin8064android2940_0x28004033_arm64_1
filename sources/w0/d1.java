package w0;

/* loaded from: classes12.dex */
public final class d1 implements p2.b, p2.d, di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final di5.l f387862d;

    /* renamed from: e, reason: collision with root package name */
    public di5.l f387863e;

    public d1(di5.l handler) {
        kotlin.jvm.internal.o.g(handler, "handler");
        this.f387862d = handler;
    }

    @Override // p2.b
    public void N(p2.e scope) {
        kotlin.jvm.internal.o.g(scope, "scope");
        di5.l lVar = (di5.l) scope.a(b1.f387835a);
        if (kotlin.jvm.internal.o.b(lVar, this.f387863e)) {
            return;
        }
        this.f387863e = lVar;
    }

    @Override // p2.d
    public p2.f getKey() {
        return b1.f387835a;
    }

    @Override // p2.d
    public Object getValue() {
        return this;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        o2.z zVar = (o2.z) obj;
        this.f387862d.invoke(zVar);
        di5.l lVar = this.f387863e;
        if (lVar != null) {
            lVar.invoke(zVar);
        }
        return oh5.f0.f319900a;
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
