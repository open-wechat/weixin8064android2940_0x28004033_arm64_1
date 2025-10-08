package q63;

/* loaded from: classes5.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final long f333476a;

    /* renamed from: b, reason: collision with root package name */
    public final long f333477b;

    public c(long j16, long j17) {
        this.f333476a = j16;
        this.f333477b = j17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f333476a == cVar.f333476a && this.f333477b == cVar.f333477b;
    }

    public int hashCode() {
        return (Long.hashCode(this.f333476a) * 31) + Long.hashCode(this.f333477b);
    }

    public String toString() {
        return "RePlayOnMoovReady(offset=" + this.f333476a + ", length=" + this.f333477b + ')';
    }
}
