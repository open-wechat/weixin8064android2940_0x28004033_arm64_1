package v1;

/* loaded from: classes12.dex */
public final class i implements t {

    /* renamed from: d, reason: collision with root package name */
    public final t f377766d;

    /* renamed from: e, reason: collision with root package name */
    public final t f377767e;

    public i(t outer, t inner) {
        kotlin.jvm.internal.o.g(outer, "outer");
        kotlin.jvm.internal.o.g(inner, "inner");
        this.f377766d = outer;
        this.f377767e = inner;
    }

    public boolean equals(Object obj) {
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (kotlin.jvm.internal.o.b(this.f377766d, iVar.f377766d) && kotlin.jvm.internal.o.b(this.f377767e, iVar.f377767e)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f377766d.hashCode() + (this.f377767e.hashCode() * 31);
    }

    @Override // v1.t
    public boolean m(di5.l predicate) {
        kotlin.jvm.internal.o.g(predicate, "predicate");
        return this.f377766d.m(predicate) && this.f377767e.m(predicate);
    }

    @Override // v1.t
    public t p(t tVar) {
        return q.a(this, tVar);
    }

    public String toString() {
        return "[" + ((String) x("", h.f377765d)) + ']';
    }

    @Override // v1.t
    public Object w(Object obj, di5.p operation) {
        kotlin.jvm.internal.o.g(operation, "operation");
        return this.f377766d.w(this.f377767e.w(obj, operation), operation);
    }

    @Override // v1.t
    public Object x(Object obj, di5.p operation) {
        kotlin.jvm.internal.o.g(operation, "operation");
        return this.f377767e.x(this.f377766d.x(obj, operation), operation);
    }
}
