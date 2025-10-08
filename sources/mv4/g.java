package mv4;

/* loaded from: classes5.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final long f307346a;

    /* renamed from: b, reason: collision with root package name */
    public final long f307347b;

    public g(long j16, long j17) {
        this.f307346a = j16;
        this.f307347b = j17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f307346a == gVar.f307346a && this.f307347b == gVar.f307347b;
    }

    public int hashCode() {
        return (Long.hashCode(this.f307346a) * 31) + Long.hashCode(this.f307347b);
    }

    public String toString() {
        return "Range(offset=" + this.f307346a + ", length=" + this.f307347b + ')';
    }
}
