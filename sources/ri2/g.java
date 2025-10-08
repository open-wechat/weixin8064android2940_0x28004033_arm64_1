package ri2;

/* loaded from: classes3.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final long f346322a;

    /* renamed from: b, reason: collision with root package name */
    public final int f346323b;

    public g(long j16, int i16) {
        this.f346322a = j16;
        this.f346323b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f346322a == gVar.f346322a && this.f346323b == gVar.f346323b;
    }

    public int hashCode() {
        return (Long.hashCode(this.f346322a) * 31) + Integer.hashCode(this.f346323b);
    }

    public String toString() {
        return "Frame(frameTimeNs=" + this.f346322a + ", frameType=" + this.f346323b + ')';
    }
}
