package o2;

import androidx.compose.ui.platform.i3;

/* loaded from: classes12.dex */
public final class b0 extends i3 implements j1, d0 {

    /* renamed from: d, reason: collision with root package name */
    public final Object f315963d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(Object layoutId, di5.l inspectorInfo) {
        super(inspectorInfo);
        kotlin.jvm.internal.o.g(layoutId, "layoutId");
        kotlin.jvm.internal.o.g(inspectorInfo, "inspectorInfo");
        this.f315963d = layoutId;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        b0 b0Var = obj instanceof b0 ? (b0) obj : null;
        if (b0Var == null) {
            return false;
        }
        return kotlin.jvm.internal.o.b(this.f315963d, b0Var.f315963d);
    }

    public int hashCode() {
        return this.f315963d.hashCode();
    }

    @Override // v1.t
    public boolean m(di5.l predicate) {
        kotlin.jvm.internal.o.g(predicate, "predicate");
        return v1.r.a(this, predicate);
    }

    @Override // o2.j1
    public Object o(i3.f fVar, Object obj) {
        kotlin.jvm.internal.o.g(fVar, "<this>");
        return this;
    }

    @Override // v1.t
    public v1.t p(v1.t other) {
        kotlin.jvm.internal.o.g(other, "other");
        return v1.q.a(this, other);
    }

    public String toString() {
        return "LayoutId(id=" + this.f315963d + ')';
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
