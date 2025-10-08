package x0;

/* loaded from: classes12.dex */
public final class x1 implements p2.d {

    /* renamed from: d, reason: collision with root package name */
    public static final x1 f419020d = new x1();

    /* renamed from: e, reason: collision with root package name */
    public static final p2.f f419021e = d3.f418701b;

    /* renamed from: f, reason: collision with root package name */
    public static final boolean f419022f = true;

    @Override // p2.d
    public p2.f getKey() {
        return f419021e;
    }

    @Override // p2.d
    public Object getValue() {
        return Boolean.valueOf(f419022f);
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
