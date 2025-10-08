package j1;

/* loaded from: classes.dex */
public final class j2 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f275674a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f275675b;

    public j2(Object obj, Object obj2) {
        this.f275674a = obj;
        this.f275675b = obj2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j2)) {
            return false;
        }
        j2 j2Var = (j2) obj;
        return kotlin.jvm.internal.o.b(this.f275674a, j2Var.f275674a) && kotlin.jvm.internal.o.b(this.f275675b, j2Var.f275675b);
    }

    public int hashCode() {
        Object obj = this.f275674a;
        int iHashCode = 0;
        int iOrdinal = (obj instanceof Enum ? ((Enum) obj).ordinal() : obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.f275675b;
        if (obj2 instanceof Enum) {
            iHashCode = ((Enum) obj2).ordinal();
        } else if (obj2 != null) {
            iHashCode = obj2.hashCode();
        }
        return iOrdinal + iHashCode;
    }

    public String toString() {
        return "JoinedKey(left=" + this.f275674a + ", right=" + this.f275675b + ')';
    }
}
