package cb1;

/* loaded from: classes5.dex */
public final class f2 {

    /* renamed from: a, reason: collision with root package name */
    public int f21535a;

    /* renamed from: b, reason: collision with root package name */
    public Object f21536b;

    public f2(int i16, Object obj, int i17, kotlin.jvm.internal.i iVar) {
        obj = (i17 & 2) != 0 ? null : obj;
        this.f21535a = i16;
        this.f21536b = obj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f2)) {
            return false;
        }
        f2 f2Var = (f2) obj;
        return this.f21535a == f2Var.f21535a && kotlin.jvm.internal.o.b(this.f21536b, f2Var.f21536b);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f21535a) * 31;
        Object obj = this.f21536b;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        return "State(state=" + this.f21535a + ", data=" + this.f21536b + ')';
    }
}
