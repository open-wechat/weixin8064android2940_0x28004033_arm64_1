package x25;

/* loaded from: classes.dex */
public final class g extends ft4.b {

    /* renamed from: b, reason: collision with root package name */
    public final s25.j f419589b;

    public g(s25.j item) {
        kotlin.jvm.internal.o.g(item, "item");
        this.f419589b = item;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && kotlin.jvm.internal.o.b(this.f419589b, ((g) obj).f419589b);
    }

    public int hashCode() {
        return this.f419589b.hashCode();
    }

    public String toString() {
        return "CreateGroupSelectHeaderAction(item=" + this.f419589b + ')';
    }
}
