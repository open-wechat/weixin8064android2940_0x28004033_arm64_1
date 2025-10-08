package v52;

/* loaded from: classes2.dex */
public final class h1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f378492a;

    /* renamed from: b, reason: collision with root package name */
    public final String f378493b;

    public h1(String username, String noticeId) {
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(noticeId, "noticeId");
        this.f378492a = username;
        this.f378493b = noticeId;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h1)) {
            return false;
        }
        h1 h1Var = (h1) obj;
        return kotlin.jvm.internal.o.b(this.f378492a, h1Var.f378492a) && kotlin.jvm.internal.o.b(this.f378493b, h1Var.f378493b);
    }

    public int hashCode() {
        return (this.f378492a.hashCode() * 31) + this.f378493b.hashCode();
    }

    public String toString() {
        return "CacheKey(username=" + this.f378492a + ", noticeId=" + this.f378493b + ')';
    }
}
