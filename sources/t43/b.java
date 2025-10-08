package t43;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final long f361407a;

    /* renamed from: b, reason: collision with root package name */
    public final long f361408b;

    /* renamed from: c, reason: collision with root package name */
    public final long f361409c;

    /* renamed from: d, reason: collision with root package name */
    public final long f361410d;

    /* renamed from: e, reason: collision with root package name */
    public final long f361411e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f361412f;

    public b(long j16, long j17, long j18, long j19, long j26, boolean z16) {
        this.f361407a = j16;
        this.f361408b = j17;
        this.f361409c = j18;
        this.f361410d = j19;
        this.f361411e = j26;
        this.f361412f = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f361407a == bVar.f361407a && this.f361408b == bVar.f361408b && this.f361409c == bVar.f361409c && this.f361410d == bVar.f361410d && this.f361411e == bVar.f361411e && this.f361412f == bVar.f361412f;
    }

    public int hashCode() {
        return (((((((((Long.hashCode(this.f361407a) * 31) + Long.hashCode(this.f361408b)) * 31) + Long.hashCode(this.f361409c)) * 31) + Long.hashCode(this.f361410d)) * 31) + Long.hashCode(this.f361411e)) * 31) + Boolean.hashCode(this.f361412f);
    }

    public String toString() {
        return "LiveCDNInfo(imageFileLen=" + this.f361407a + ", imageHDFileLen=" + this.f361408b + ", videoFileLen=" + this.f361409c + ", videoHDFileLen=" + this.f361410d + ", coverTimeStamp=" + this.f361411e + ", isHDExpired=" + this.f361412f + ')';
    }
}
