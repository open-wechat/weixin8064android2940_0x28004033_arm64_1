package xm2;

/* loaded from: classes13.dex */
public final class v8 {

    /* renamed from: a, reason: collision with root package name */
    public long f425238a;

    /* renamed from: b, reason: collision with root package name */
    public int f425239b;

    /* renamed from: c, reason: collision with root package name */
    public int f425240c;

    /* renamed from: d, reason: collision with root package name */
    public int f425241d;

    public v8(long j16, int i16, int i17, int i18) {
        this.f425238a = j16;
        this.f425239b = i16;
        this.f425240c = i17;
        this.f425241d = i18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v8)) {
            return false;
        }
        v8 v8Var = (v8) obj;
        return this.f425238a == v8Var.f425238a && this.f425239b == v8Var.f425239b && this.f425240c == v8Var.f425240c && this.f425241d == v8Var.f425241d;
    }

    public int hashCode() {
        return (((((Long.hashCode(this.f425238a) * 31) + Integer.hashCode(this.f425239b)) * 31) + Integer.hashCode(this.f425240c)) * 31) + Integer.hashCode(this.f425241d);
    }

    public String toString() {
        return "PlayTaskResult(hitPreloadSize=" + this.f425238a + ", notStartDownloaderInPlayCount=" + this.f425239b + ", lessMinBufferCount=" + this.f425240c + ", preloadCount=" + this.f425241d + ')';
    }
}
