package v1;

import androidx.compose.ui.platform.i3;

/* loaded from: classes12.dex */
public class j extends i3 implements s {

    /* renamed from: d, reason: collision with root package name */
    public final di5.q f377768d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(di5.l inspectorInfo, di5.q factory) {
        super(inspectorInfo);
        kotlin.jvm.internal.o.g(inspectorInfo, "inspectorInfo");
        kotlin.jvm.internal.o.g(factory, "factory");
        this.f377768d = factory;
    }

    @Override // v1.t
    public boolean m(di5.l lVar) {
        return r.a(this, lVar);
    }

    @Override // v1.t
    public t p(t other) {
        kotlin.jvm.internal.o.g(other, "other");
        return q.a(this, other);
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
