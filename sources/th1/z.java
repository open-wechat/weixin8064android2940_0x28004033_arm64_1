package th1;

/* loaded from: classes7.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public final String f364565a;

    /* renamed from: b, reason: collision with root package name */
    public final long f364566b;

    /* renamed from: c, reason: collision with root package name */
    public final long f364567c;

    public z(String username, long j16, long j17) {
        kotlin.jvm.internal.o.g(username, "username");
        this.f364565a = username;
        this.f364566b = j16;
        this.f364567c = j17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return kotlin.jvm.internal.o.b(this.f364565a, zVar.f364565a) && this.f364566b == zVar.f364566b && this.f364567c == zVar.f364567c;
    }

    public int hashCode() {
        return (((this.f364565a.hashCode() * 31) + Long.hashCode(this.f364566b)) * 31) + Long.hashCode(this.f364567c);
    }

    public String toString() {
        return "ContactInfo(username=" + this.f364565a + ", lastMsgTime=" + this.f364566b + ", size=" + this.f364567c + ')';
    }
}
