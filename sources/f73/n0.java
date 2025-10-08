package f73;

/* loaded from: classes5.dex */
public final class n0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f226459a;

    /* renamed from: b, reason: collision with root package name */
    public long f226460b;

    /* renamed from: c, reason: collision with root package name */
    public long f226461c;

    /* renamed from: d, reason: collision with root package name */
    public int f226462d;

    public n0(int i16, long j16, long j17, int i17) {
        this.f226459a = i16;
        this.f226460b = j16;
        this.f226461c = j17;
        this.f226462d = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        return this.f226459a == n0Var.f226459a && this.f226460b == n0Var.f226460b && this.f226461c == n0Var.f226461c && this.f226462d == n0Var.f226462d;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f226459a) * 31) + Long.hashCode(this.f226460b)) * 31) + Long.hashCode(this.f226461c)) * 31) + Integer.hashCode(this.f226462d);
    }

    public String toString() {
        return "CgiActionInfo(tabType=" + this.f226459a + ", startTimeMs=" + this.f226460b + ", endTimeMs=" + this.f226461c + ", respItemSize=" + this.f226462d + ')';
    }
}
