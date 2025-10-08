package x1;

import v1.t;

/* loaded from: classes12.dex */
public final class g implements f {

    /* renamed from: d, reason: collision with root package name */
    public final c f419338d;

    /* renamed from: e, reason: collision with root package name */
    public final di5.l f419339e;

    public g(c cacheDrawScope, di5.l onBuildDrawCache) {
        kotlin.jvm.internal.o.g(cacheDrawScope, "cacheDrawScope");
        kotlin.jvm.internal.o.g(onBuildDrawCache, "onBuildDrawCache");
        this.f419338d = cacheDrawScope;
        this.f419339e = onBuildDrawCache;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return kotlin.jvm.internal.o.b(this.f419338d, gVar.f419338d) && kotlin.jvm.internal.o.b(this.f419339e, gVar.f419339e);
    }

    public int hashCode() {
        return (this.f419338d.hashCode() * 31) + this.f419339e.hashCode();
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

    public String toString() {
        return "DrawContentCacheModifier(cacheDrawScope=" + this.f419338d + ", onBuildDrawCache=" + this.f419339e + ')';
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

    @Override // x1.h
    public void y(c2.f fVar) {
        kotlin.jvm.internal.o.g(fVar, "<this>");
        k kVar = this.f419338d.f419336e;
        kotlin.jvm.internal.o.d(kVar);
        kVar.f419341a.invoke(fVar);
    }
}
