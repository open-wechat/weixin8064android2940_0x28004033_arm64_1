package fk2;

/* loaded from: classes2.dex */
public final class d3 {

    /* renamed from: a, reason: collision with root package name */
    public final long f230243a;

    /* renamed from: b, reason: collision with root package name */
    public final long f230244b;

    /* renamed from: c, reason: collision with root package name */
    public final long f230245c;

    /* renamed from: d, reason: collision with root package name */
    public final long f230246d;

    /* renamed from: e, reason: collision with root package name */
    public final String f230247e;

    /* renamed from: f, reason: collision with root package name */
    public final String f230248f;

    public d3(long j16, long j17, int i16, long j18, long j19, String str, String str2) {
        this.f230243a = j16;
        this.f230244b = j17;
        this.f230245c = j18;
        this.f230246d = j19;
        this.f230247e = str;
        this.f230248f = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d3)) {
            return false;
        }
        d3 d3Var = (d3) obj;
        return this.f230243a == d3Var.f230243a && this.f230244b == d3Var.f230244b && this.f230245c == d3Var.f230245c && this.f230246d == d3Var.f230246d && kotlin.jvm.internal.o.b(this.f230247e, d3Var.f230247e) && kotlin.jvm.internal.o.b(this.f230248f, d3Var.f230248f);
    }

    public int hashCode() {
        int iHashCode = ((((((((Long.hashCode(this.f230243a) * 31) + Long.hashCode(this.f230244b)) * 31) + Integer.hashCode(1)) * 31) + Long.hashCode(this.f230245c)) * 31) + Long.hashCode(this.f230246d)) * 31;
        String str = this.f230247e;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f230248f;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "PreMovieAdCommonReportInfo(feedId=" + this.f230243a + ", outerDuration=" + this.f230244b + ", playCount=1, playTotalTime=" + this.f230245c + ", videoTotalTime=" + this.f230246d + ", adReportExtraData=" + this.f230247e + ", finderReportBypassData=" + this.f230248f + ')';
    }
}
