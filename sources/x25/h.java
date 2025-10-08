package x25;

/* loaded from: classes.dex */
public final class h extends ft4.b {

    /* renamed from: b, reason: collision with root package name */
    public final String f419592b;

    /* renamed from: c, reason: collision with root package name */
    public final int f419593c;

    public h(String username, int i16) {
        kotlin.jvm.internal.o.g(username, "username");
        this.f419592b = username;
        this.f419593c = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return kotlin.jvm.internal.o.b(this.f419592b, hVar.f419592b) && this.f419593c == hVar.f419593c;
    }

    public int hashCode() {
        return (this.f419592b.hashCode() * 31) + Integer.hashCode(this.f419593c);
    }

    public String toString() {
        return "CreateGroupSelectRelatedGroupReportAction(username=" + this.f419592b + ", position=" + this.f419593c + ')';
    }
}
