package u15;

/* loaded from: classes5.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final Object f368993a;

    /* renamed from: b, reason: collision with root package name */
    public final long f368994b;

    public q(Object obj, long j16) {
        this.f368993a = obj;
        this.f368994b = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return kotlin.jvm.internal.o.b(this.f368993a, qVar.f368993a) && this.f368994b == qVar.f368994b;
    }

    public int hashCode() {
        Object obj = this.f368993a;
        return ((obj == null ? 0 : obj.hashCode()) * 31) + Long.hashCode(this.f368994b);
    }

    public String toString() {
        return "WhiteListItem(value=" + this.f368993a + ", expiredTimeMillis=" + this.f368994b + ')';
    }
}
