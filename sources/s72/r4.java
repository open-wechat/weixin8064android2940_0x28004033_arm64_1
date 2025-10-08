package s72;

/* loaded from: classes2.dex */
public final class r4 {

    /* renamed from: a, reason: collision with root package name */
    public final long f353288a;

    /* renamed from: b, reason: collision with root package name */
    public final long f353289b;

    /* renamed from: c, reason: collision with root package name */
    public final long f353290c;

    public r4(long j16, long j17, long j18) {
        this.f353288a = j16;
        this.f353289b = j17;
        this.f353290c = j18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r4)) {
            return false;
        }
        r4 r4Var = (r4) obj;
        return this.f353288a == r4Var.f353288a && this.f353289b == r4Var.f353289b && this.f353290c == r4Var.f353290c;
    }

    public int hashCode() {
        return (((Long.hashCode(this.f353288a) * 31) + Long.hashCode(this.f353289b)) * 31) + Long.hashCode(this.f353290c);
    }

    public String toString() {
        return "Expt2(startDelay=" + this.f353288a + ", playDuration=" + this.f353289b + ", interval=" + this.f353290c + ')';
    }
}
