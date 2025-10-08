package s65;

/* loaded from: classes14.dex */
public final class g2 {

    /* renamed from: a, reason: collision with root package name */
    public final long f352446a;

    /* renamed from: b, reason: collision with root package name */
    public int f352447b;

    /* renamed from: c, reason: collision with root package name */
    public int f352448c;

    /* renamed from: d, reason: collision with root package name */
    public double f352449d;

    /* renamed from: e, reason: collision with root package name */
    public double f352450e;

    /* renamed from: f, reason: collision with root package name */
    public int f352451f;

    /* renamed from: g, reason: collision with root package name */
    public int f352452g;

    /* renamed from: h, reason: collision with root package name */
    public double f352453h;

    /* renamed from: i, reason: collision with root package name */
    public double f352454i;

    public g2(long j16, int i16, int i17, double d16, double d17, int i18, int i19, double d18, double d19, int i26, kotlin.jvm.internal.i iVar) {
        long j17 = (i26 & 1) != 0 ? 0L : j16;
        int i27 = (i26 & 2) != 0 ? 0 : i16;
        int i28 = (i26 & 4) != 0 ? 0 : i17;
        double d26 = (i26 & 8) != 0 ? 0.0d : d16;
        double d27 = (i26 & 16) != 0 ? 0.0d : d17;
        int i29 = (i26 & 32) != 0 ? 0 : i18;
        int i36 = (i26 & 64) == 0 ? i19 : 0;
        double d28 = (i26 & 128) != 0 ? 0.0d : d18;
        double d29 = (i26 & 256) == 0 ? d19 : 0.0d;
        this.f352446a = j17;
        this.f352447b = i27;
        this.f352448c = i28;
        this.f352449d = d26;
        this.f352450e = d27;
        this.f352451f = i29;
        this.f352452g = i36;
        this.f352453h = d28;
        this.f352454i = d29;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g2)) {
            return false;
        }
        g2 g2Var = (g2) obj;
        return this.f352446a == g2Var.f352446a && this.f352447b == g2Var.f352447b && this.f352448c == g2Var.f352448c && Double.compare(this.f352449d, g2Var.f352449d) == 0 && Double.compare(this.f352450e, g2Var.f352450e) == 0 && this.f352451f == g2Var.f352451f && this.f352452g == g2Var.f352452g && Double.compare(this.f352453h, g2Var.f352453h) == 0 && Double.compare(this.f352454i, g2Var.f352454i) == 0;
    }

    public int hashCode() {
        return (((((((((((((((Long.hashCode(this.f352446a) * 31) + Integer.hashCode(this.f352447b)) * 31) + Integer.hashCode(this.f352448c)) * 31) + Double.hashCode(this.f352449d)) * 31) + Double.hashCode(this.f352450e)) * 31) + Integer.hashCode(this.f352451f)) * 31) + Integer.hashCode(this.f352452g)) * 31) + Double.hashCode(this.f352453h)) * 31) + Double.hashCode(this.f352454i);
    }

    public String toString() {
        return "ReportContent(curLiveId=" + this.f352446a + ", rfxPlayCnt=" + this.f352447b + ", rfxFrameCnt=" + this.f352448c + ", rfxMax=" + this.f352449d + ", rfxTotal=" + this.f352450e + ", pagPlayCnt=" + this.f352451f + ", pagFrameCnt=" + this.f352452g + ", pagMax=" + this.f352453h + ", pagTotal=" + this.f352454i + ')';
    }
}
