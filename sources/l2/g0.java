package l2;

/* loaded from: classes12.dex */
public final class g0 implements z {

    /* renamed from: d, reason: collision with root package name */
    public di5.l f295178d;

    /* renamed from: e, reason: collision with root package name */
    public k0 f295179e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f295180f;

    /* renamed from: g, reason: collision with root package name */
    public final y f295181g = new f0(this);

    @Override // l2.z
    public y O() {
        return this.f295181g;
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
