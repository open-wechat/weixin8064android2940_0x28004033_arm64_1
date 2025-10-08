package androidx.compose.ui.platform;

/* loaded from: classes12.dex */
public final class d3 extends i3 implements v1.s {

    /* renamed from: d */
    public final c3 f6220d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d3(di5.l inspectorInfo) {
        super(inspectorInfo);
        kotlin.jvm.internal.o.g(inspectorInfo, "inspectorInfo");
        this.f6220d = new c3(this);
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
