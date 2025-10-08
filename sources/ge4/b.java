package ge4;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final long f237819a;

    public b(long j16) {
        this.f237819a = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f237819a == ((b) obj).f237819a;
    }

    public int hashCode() {
        return Long.hashCode(this.f237819a);
    }

    public String toString() {
        return "ConsumeSuccessResult(balance=" + this.f237819a + ')';
    }
}
