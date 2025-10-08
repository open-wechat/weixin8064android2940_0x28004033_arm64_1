package ge4;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final p f237872a;

    public n(p status) {
        kotlin.jvm.internal.o.g(status, "status");
        this.f237872a = status;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n) && this.f237872a == ((n) obj).f237872a;
    }

    public int hashCode() {
        return this.f237872a.hashCode();
    }

    public String toString() {
        return "WeCoinSubscribeResult(status=" + this.f237872a + ')';
    }
}
