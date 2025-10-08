package u2;

/* loaded from: classes12.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f368995a;

    /* renamed from: b, reason: collision with root package name */
    public final oh5.b f368996b;

    public a(String str, oh5.b bVar) {
        this.f368995a = str;
        this.f368996b = bVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.o.b(this.f368995a, aVar.f368995a) && kotlin.jvm.internal.o.b(this.f368996b, aVar.f368996b);
    }

    public int hashCode() {
        String str = this.f368995a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        oh5.b bVar = this.f368996b;
        return iHashCode + (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "AccessibilityAction(label=" + this.f368995a + ", action=" + this.f368996b + ')';
    }
}
