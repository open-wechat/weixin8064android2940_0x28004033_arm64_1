package xa3;

/* loaded from: classes5.dex */
public final class k0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f421925a;

    /* renamed from: b, reason: collision with root package name */
    public final long f421926b;

    /* renamed from: c, reason: collision with root package name */
    public final long f421927c;

    public k0(long j16, long j17, long j18) {
        this.f421925a = j16;
        this.f421926b = j17;
        this.f421927c = j18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return this.f421925a == k0Var.f421925a && this.f421926b == k0Var.f421926b && this.f421927c == k0Var.f421927c;
    }

    public int hashCode() {
        return (((Long.hashCode(this.f421925a) * 31) + Long.hashCode(this.f421926b)) * 31) + Long.hashCode(this.f421927c);
    }

    public String toString() {
        return "OnlineUserObj(pcu=" + this.f421925a + ", fcu=" + this.f421926b + ", mcu=" + this.f421927c + ')';
    }
}
