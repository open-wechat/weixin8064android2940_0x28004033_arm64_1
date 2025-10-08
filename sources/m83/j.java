package m83;

/* loaded from: classes3.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final String f303443a;

    /* renamed from: b, reason: collision with root package name */
    public final int f303444b;

    public j(String name, int i16) {
        kotlin.jvm.internal.o.g(name, "name");
        this.f303443a = name;
        this.f303444b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return kotlin.jvm.internal.o.b(this.f303443a, jVar.f303443a) && this.f303444b == jVar.f303444b;
    }

    public int hashCode() {
        return (this.f303443a.hashCode() * 31) + Integer.hashCode(this.f303444b);
    }

    public String toString() {
        return "MoreItem(name=" + this.f303443a + ", func=" + this.f303444b + ')';
    }
}
