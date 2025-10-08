package md2;

/* loaded from: classes.dex */
public final class r4 {

    /* renamed from: a, reason: collision with root package name */
    public long f304179a;

    /* renamed from: b, reason: collision with root package name */
    public long f304180b;

    public r4(long j16, long j17) {
        this.f304179a = j16;
        this.f304180b = j17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r4)) {
            return false;
        }
        r4 r4Var = (r4) obj;
        return this.f304179a == r4Var.f304179a && this.f304180b == r4Var.f304180b;
    }

    public int hashCode() {
        return (Long.hashCode(this.f304179a) * 31) + Long.hashCode(this.f304180b);
    }

    public String toString() {
        return "QuotaConfig(noticeAmount=" + this.f304179a + ", saveTime=" + this.f304180b + ')';
    }
}
