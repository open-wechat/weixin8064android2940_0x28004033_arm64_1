package x25;

/* loaded from: classes.dex */
public final class f extends ft4.b {

    /* renamed from: b, reason: collision with root package name */
    public final s25.j f419587b;

    public f(s25.j item) {
        kotlin.jvm.internal.o.g(item, "item");
        this.f419587b = item;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && kotlin.jvm.internal.o.b(this.f419587b, ((f) obj).f419587b);
    }

    public int hashCode() {
        return this.f419587b.hashCode();
    }

    public String toString() {
        return "CreateGroupRelatedMoreAction(item=" + this.f419587b + ')';
    }
}
