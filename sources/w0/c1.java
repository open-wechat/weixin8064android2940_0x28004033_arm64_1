package w0;

/* loaded from: classes12.dex */
public final class c1 implements p2.b, o2.d1 {

    /* renamed from: d */
    public di5.l f387850d;

    /* renamed from: e */
    public o2.z f387851e;

    @Override // p2.b
    public void N(p2.e scope) {
        di5.l lVar;
        kotlin.jvm.internal.o.g(scope, "scope");
        di5.l lVar2 = (di5.l) scope.a(b1.f387835a);
        if (lVar2 == null && (lVar = this.f387850d) != null) {
            lVar.invoke(null);
        }
        this.f387850d = lVar2;
    }

    @Override // o2.d1
    public void j(o2.z coordinates) {
        di5.l lVar;
        kotlin.jvm.internal.o.g(coordinates, "coordinates");
        this.f387851e = coordinates;
        if (!((q2.c1) coordinates).m0()) {
            di5.l lVar2 = this.f387850d;
            if (lVar2 != null) {
                lVar2.invoke(null);
                return;
            }
            return;
        }
        o2.z zVar = this.f387851e;
        if (zVar == null || !((q2.c1) zVar).m0() || (lVar = this.f387850d) == null) {
            return;
        }
        lVar.invoke(this.f387851e);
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
