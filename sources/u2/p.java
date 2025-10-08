package u2;

import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes12.dex */
public final class p implements n {

    /* renamed from: f */
    public static final AtomicInteger f369087f;

    /* renamed from: d */
    public final int f369088d;

    /* renamed from: e */
    public final k f369089e;

    static {
        new o(null);
        f369087f = new AtomicInteger(0);
    }

    public p(int i16, boolean z16, boolean z17, di5.l properties) {
        kotlin.jvm.internal.o.g(properties, "properties");
        this.f369088d = i16;
        k kVar = new k();
        kVar.f369069e = z16;
        kVar.f369070f = z17;
        properties.invoke(kVar);
        this.f369089e = kVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        if (this.f369088d != pVar.f369088d) {
            return false;
        }
        return kotlin.jvm.internal.o.b(this.f369089e, pVar.f369089e);
    }

    public int hashCode() {
        return (this.f369089e.hashCode() * 31) + Integer.hashCode(this.f369088d);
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
