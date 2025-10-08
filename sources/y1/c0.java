package y1;

import androidx.compose.ui.platform.i3;
import j1.p4;
import j1.r4;
import j1.u2;

/* loaded from: classes12.dex */
public final class c0 extends i3 implements p2.b, p2.d {

    /* renamed from: d, reason: collision with root package name */
    public final di5.l f428636d;

    /* renamed from: e, reason: collision with root package name */
    public final u2 f428637e;

    /* renamed from: f, reason: collision with root package name */
    public final p2.f f428638f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(di5.l focusPropertiesScope, di5.l inspectorInfo) {
        super(inspectorInfo);
        kotlin.jvm.internal.o.g(focusPropertiesScope, "focusPropertiesScope");
        kotlin.jvm.internal.o.g(inspectorInfo, "inspectorInfo");
        this.f428636d = focusPropertiesScope;
        this.f428637e = r4.c(null, null, 2, null);
        this.f428638f = b0.f428635a;
    }

    @Override // p2.b
    public void N(p2.e scope) {
        kotlin.jvm.internal.o.g(scope, "scope");
        ((p4) this.f428637e).setValue((c0) scope.a(b0.f428635a));
    }

    public final void a(x focusProperties) {
        kotlin.jvm.internal.o.g(focusProperties, "focusProperties");
        this.f428636d.invoke(focusProperties);
        c0 c0Var = (c0) ((p4) this.f428637e).getValue();
        if (c0Var != null) {
            c0Var.a(focusProperties);
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof c0) {
            if (kotlin.jvm.internal.o.b(this.f428636d, ((c0) obj).f428636d)) {
                return true;
            }
        }
        return false;
    }

    @Override // p2.d
    public p2.f getKey() {
        return this.f428638f;
    }

    @Override // p2.d
    public Object getValue() {
        return this;
    }

    public int hashCode() {
        return this.f428636d.hashCode();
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
