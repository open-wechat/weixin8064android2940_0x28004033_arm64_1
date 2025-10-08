package d1;

import di5.l;
import di5.p;
import j1.u2;
import kotlin.jvm.internal.o;
import v1.q;
import v1.r;
import v1.t;
import x0.d3;

/* loaded from: classes12.dex */
public final class b implements p2.b {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u2 f207390d;

    public b(u2 u2Var) {
        this.f207390d = u2Var;
    }

    @Override // p2.b
    public void N(p2.e scope) {
        o.g(scope, "scope");
        this.f207390d.setValue(scope.a(d3.f418701b));
    }

    @Override // v1.t
    public boolean m(l predicate) {
        o.g(predicate, "predicate");
        return r.a(this, predicate);
    }

    @Override // v1.t
    public t p(t other) {
        o.g(other, "other");
        return q.a(this, other);
    }

    @Override // v1.t
    public Object w(Object obj, p operation) {
        o.g(operation, "operation");
        return operation.invoke(this, obj);
    }

    @Override // v1.t
    public Object x(Object obj, p operation) {
        o.g(operation, "operation");
        return operation.invoke(obj, this);
    }
}
