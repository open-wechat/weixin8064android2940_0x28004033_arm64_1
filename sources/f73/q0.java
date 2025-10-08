package f73;

/* loaded from: classes12.dex */
public final class q0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f226522a;

    /* renamed from: b, reason: collision with root package name */
    public long f226523b;

    public q0(long j16, long j17, long j18, long j19, long j26) {
        this.f226522a = j16;
        this.f226523b = j26;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q0)) {
            return false;
        }
        q0 q0Var = (q0) obj;
        return this.f226522a == q0Var.f226522a && this.f226523b == q0Var.f226523b;
    }

    public int hashCode() {
        return (((((((Long.hashCode(this.f226522a) * 31) + Long.hashCode(-1L)) * 31) + Long.hashCode(-1L)) * 31) + Long.hashCode(-1L)) * 31) + Long.hashCode(this.f226523b);
    }

    public String toString() {
        return "FeedLifeTimeMs(toLocalTime=" + this.f226522a + ", toStreamTime=-1, toPreloadTime=-1, toPreRenderTime=-1, toReportTime=" + this.f226523b + ')';
    }
}
