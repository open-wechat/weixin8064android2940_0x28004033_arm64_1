package ko0;

/* loaded from: classes12.dex */
public final class p implements r {

    /* renamed from: a, reason: collision with root package name */
    public final String f291802a;

    /* renamed from: b, reason: collision with root package name */
    public final String f291803b;

    /* renamed from: c, reason: collision with root package name */
    public final String f291804c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f291805d;

    public p(String text, String roleID, String roleName, Object obj) {
        kotlin.jvm.internal.o.g(text, "text");
        kotlin.jvm.internal.o.g(roleID, "roleID");
        kotlin.jvm.internal.o.g(roleName, "roleName");
        this.f291802a = text;
        this.f291803b = roleID;
        this.f291804c = roleName;
        this.f291805d = obj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return kotlin.jvm.internal.o.b(this.f291802a, pVar.f291802a) && kotlin.jvm.internal.o.b(this.f291803b, pVar.f291803b) && kotlin.jvm.internal.o.b(this.f291804c, pVar.f291804c) && kotlin.jvm.internal.o.b(this.f291805d, pVar.f291805d);
    }

    public int hashCode() {
        int iHashCode = ((((this.f291802a.hashCode() * 31) + this.f291803b.hashCode()) * 31) + this.f291804c.hashCode()) * 31;
        Object obj = this.f291805d;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        return "TTSTaskRequest(text=" + this.f291802a + ", roleID=" + this.f291803b + ", roleName=" + this.f291804c + ", identity=" + this.f291805d + ')';
    }
}
