package a1;

/* loaded from: classes12.dex */
public final class n0 implements p2.d, androidx.compose.foundation.lazy.layout.d0 {

    /* renamed from: f, reason: collision with root package name */
    public static final l0 f269f = new l0();

    /* renamed from: d, reason: collision with root package name */
    public final f1 f270d;

    /* renamed from: e, reason: collision with root package name */
    public final j f271e;

    public n0(f1 state, j beyondBoundsInfo) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(beyondBoundsInfo, "beyondBoundsInfo");
        this.f270d = state;
        this.f271e = beyondBoundsInfo;
    }

    @Override // p2.d
    public p2.f getKey() {
        return androidx.compose.foundation.lazy.layout.f0.f6077a;
    }

    @Override // p2.d
    public Object getValue() {
        return this;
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
