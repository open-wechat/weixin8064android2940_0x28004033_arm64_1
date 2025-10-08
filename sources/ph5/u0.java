package ph5;

/* loaded from: classes5.dex */
public final class u0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f327446a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f327447b;

    public u0(int i16, Object obj) {
        this.f327446a = i16;
        this.f327447b = obj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u0)) {
            return false;
        }
        u0 u0Var = (u0) obj;
        return this.f327446a == u0Var.f327446a && kotlin.jvm.internal.o.b(this.f327447b, u0Var.f327447b);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f327446a) * 31;
        Object obj = this.f327447b;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        return "IndexedValue(index=" + this.f327446a + ", value=" + this.f327447b + ')';
    }
}
