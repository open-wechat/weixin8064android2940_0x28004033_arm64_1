package com.tencent.mm.plugin.finder.profile.uic;

/* loaded from: classes2.dex */
public final class h2 {

    /* renamed from: a, reason: collision with root package name */
    public final int f116832a;

    /* renamed from: b, reason: collision with root package name */
    public final int f116833b;

    /* renamed from: c, reason: collision with root package name */
    public final int f116834c;

    /* renamed from: d, reason: collision with root package name */
    public long f116835d;

    /* renamed from: e, reason: collision with root package name */
    public long f116836e;

    /* renamed from: f, reason: collision with root package name */
    public long f116837f;

    /* renamed from: g, reason: collision with root package name */
    public long f116838g;

    /* renamed from: h, reason: collision with root package name */
    public long f116839h;

    /* renamed from: i, reason: collision with root package name */
    public long f116840i;

    /* renamed from: j, reason: collision with root package name */
    public int f116841j;

    /* renamed from: k, reason: collision with root package name */
    public Integer f116842k;

    /* renamed from: l, reason: collision with root package name */
    public Integer f116843l;

    /* renamed from: m, reason: collision with root package name */
    public int f116844m;

    /* renamed from: n, reason: collision with root package name */
    public final long f116845n;

    /* renamed from: o, reason: collision with root package name */
    public long f116846o;

    public h2(int i16, int i17, int i18, long j16, long j17, long j18, long j19, long j26, long j27, int i19, Integer num, Integer num2, int i26, long j28, long j29, int i27, kotlin.jvm.internal.i iVar) {
        long j36 = (i27 & 8) != 0 ? 0L : j16;
        long j37 = (i27 & 16) != 0 ? 0L : j17;
        long j38 = (i27 & 32) != 0 ? 0L : j18;
        long j39 = (i27 & 64) != 0 ? 0L : j19;
        long j46 = (i27 & 128) != 0 ? 0L : j26;
        long j47 = (i27 & 256) != 0 ? 0L : j27;
        int i28 = (i27 & 512) != 0 ? 0 : i19;
        Integer num3 = (i27 & 1024) != 0 ? null : num;
        Integer num4 = (i27 & 2048) != 0 ? null : num2;
        int i29 = (i27 & 4096) != 0 ? 0 : i26;
        long jC = (i27 & 8192) != 0 ? nt0.kc.c() : j28;
        long j48 = (i27 & 16384) != 0 ? 0L : j29;
        this.f116832a = i16;
        this.f116833b = i17;
        this.f116834c = i18;
        this.f116835d = j36;
        this.f116836e = j37;
        this.f116837f = j38;
        this.f116838g = j39;
        this.f116839h = j46;
        this.f116840i = j47;
        this.f116841j = i28;
        this.f116842k = num3;
        this.f116843l = num4;
        this.f116844m = i29;
        this.f116845n = jC;
        this.f116846o = j48;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h2)) {
            return false;
        }
        h2 h2Var = (h2) obj;
        return this.f116832a == h2Var.f116832a && this.f116833b == h2Var.f116833b && this.f116834c == h2Var.f116834c && this.f116835d == h2Var.f116835d && this.f116836e == h2Var.f116836e && this.f116837f == h2Var.f116837f && this.f116838g == h2Var.f116838g && this.f116839h == h2Var.f116839h && this.f116840i == h2Var.f116840i && this.f116841j == h2Var.f116841j && kotlin.jvm.internal.o.b(this.f116842k, h2Var.f116842k) && kotlin.jvm.internal.o.b(this.f116843l, h2Var.f116843l) && this.f116844m == h2Var.f116844m && this.f116845n == h2Var.f116845n && this.f116846o == h2Var.f116846o;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((Integer.hashCode(this.f116832a) * 31) + Integer.hashCode(this.f116833b)) * 31) + Integer.hashCode(this.f116834c)) * 31) + Long.hashCode(this.f116835d)) * 31) + Long.hashCode(this.f116836e)) * 31) + Long.hashCode(this.f116837f)) * 31) + Long.hashCode(this.f116838g)) * 31) + Long.hashCode(this.f116839h)) * 31) + Long.hashCode(this.f116840i)) * 31) + Integer.hashCode(this.f116841j)) * 31;
        Integer num = this.f116842k;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f116843l;
        return ((((((iHashCode2 + (num2 != null ? num2.hashCode() : 0)) * 31) + Integer.hashCode(this.f116844m)) * 31) + Long.hashCode(this.f116845n)) * 31) + Long.hashCode(this.f116846o);
    }

    public String toString() {
        return "CgiReportInfo(cgiId=" + this.f116832a + ", bizType=" + this.f116833b + ", tabType=" + this.f116834c + ", totCost=" + this.f116835d + ", connCost=" + this.f116836e + ", startPacketCost=" + this.f116837f + ", tlsCost=" + this.f116838g + ", readPacketCost=" + this.f116839h + ", decodePacketCost=" + this.f116840i + ", finished=" + this.f116841j + ", reqSize=" + this.f116842k + ", respSize=" + this.f116843l + ", ret=" + this.f116844m + ", beginTimeStamp=" + this.f116845n + ", finishTimeStamp=" + this.f116846o + ')';
    }
}
