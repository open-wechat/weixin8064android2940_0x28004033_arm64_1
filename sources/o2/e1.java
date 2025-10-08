package o2;

import androidx.compose.ui.platform.i3;

/* loaded from: classes12.dex */
public final class e1 extends i3 implements d1 {

    /* renamed from: d, reason: collision with root package name */
    public final di5.l f315978d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(di5.l callback, di5.l inspectorInfo) {
        super(inspectorInfo);
        kotlin.jvm.internal.o.g(callback, "callback");
        kotlin.jvm.internal.o.g(inspectorInfo, "inspectorInfo");
        this.f315978d = callback;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e1)) {
            return false;
        }
        return kotlin.jvm.internal.o.b(this.f315978d, ((e1) obj).f315978d);
    }

    public int hashCode() {
        return this.f315978d.hashCode();
    }

    @Override // o2.d1
    public void j(z coordinates) {
        kotlin.jvm.internal.o.g(coordinates, "coordinates");
        this.f315978d.invoke(coordinates);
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
