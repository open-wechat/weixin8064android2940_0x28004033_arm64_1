package hi2;

/* loaded from: classes2.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public final String f261912a;

    public z(String id6) {
        kotlin.jvm.internal.o.g(id6, "id");
        this.f261912a = id6;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z) && kotlin.jvm.internal.o.b(this.f261912a, ((z) obj).f261912a);
    }

    public int hashCode() {
        return this.f261912a.hashCode();
    }

    public String toString() {
        return "Key(id=" + this.f261912a + ')';
    }
}
