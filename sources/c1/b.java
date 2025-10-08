package c1;

import o2.g1;
import o2.z;
import v1.t;

/* loaded from: classes12.dex */
public abstract class b implements p2.b, g1 {

    /* renamed from: d, reason: collision with root package name */
    public final e f18979d;

    /* renamed from: e, reason: collision with root package name */
    public e f18980e;

    /* renamed from: f, reason: collision with root package name */
    public z f18981f;

    public b(e defaultParent) {
        kotlin.jvm.internal.o.g(defaultParent, "defaultParent");
        this.f18979d = defaultParent;
    }

    @Override // p2.b
    public void N(p2.e scope) {
        kotlin.jvm.internal.o.g(scope, "scope");
        this.f18980e = (e) scope.a(d.f18983a);
    }

    @Override // o2.g1
    public void h(z coordinates) {
        kotlin.jvm.internal.o.g(coordinates, "coordinates");
        this.f18981f = coordinates;
    }

    @Override // v1.t
    public boolean m(di5.l predicate) {
        kotlin.jvm.internal.o.g(predicate, "predicate");
        return v1.r.a(this, predicate);
    }

    @Override // v1.t
    public t p(t other) {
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
