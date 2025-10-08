package w0;

/* loaded from: classes12.dex */
public final class q2 implements p2.b {

    /* renamed from: d, reason: collision with root package name */
    public final di5.l f388029d;

    public q2(di5.l onPinnableParentAvailable) {
        kotlin.jvm.internal.o.g(onPinnableParentAvailable, "onPinnableParentAvailable");
        this.f388029d = onPinnableParentAvailable;
    }

    @Override // p2.b
    public void N(p2.e scope) {
        kotlin.jvm.internal.o.g(scope, "scope");
        this.f388029d.invoke(scope.a(androidx.compose.foundation.lazy.layout.f0.f6077a));
    }

    public boolean equals(Object obj) {
        return (obj instanceof q2) && kotlin.jvm.internal.o.b(((q2) obj).f388029d, this.f388029d);
    }

    public int hashCode() {
        return this.f388029d.hashCode();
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
