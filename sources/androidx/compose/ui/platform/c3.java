package androidx.compose.ui.platform;

/* loaded from: classes12.dex */
public final class c3 implements v1.s {
    public c3(d3 d3Var) {
    }

    @Override // v1.t
    public boolean m(di5.l lVar) {
        return v1.r.a(this, lVar);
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
