package j24;

/* loaded from: classes4.dex */
public final class p1 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f276388a;

    /* renamed from: b, reason: collision with root package name */
    public final long f276389b;

    /* renamed from: c, reason: collision with root package name */
    public final long f276390c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f276391d;

    public p1(boolean z16, long j16, long j17, boolean z17) {
        this.f276388a = z16;
        this.f276389b = j16;
        this.f276390c = j17;
        this.f276391d = z17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p1)) {
            return false;
        }
        p1 p1Var = (p1) obj;
        return this.f276388a == p1Var.f276388a && this.f276389b == p1Var.f276389b && this.f276390c == p1Var.f276390c && this.f276391d == p1Var.f276391d;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.f276388a) * 31) + Long.hashCode(this.f276389b)) * 31) + Long.hashCode(this.f276390c)) * 31) + Boolean.hashCode(this.f276391d);
    }

    public String toString() {
        return "MoovReadyInfo(isMoovReady=" + this.f276388a + ", offset=" + this.f276389b + ", length=" + this.f276390c + ", preloadFinish=" + this.f276391d + ')';
    }
}
