package vi;

/* loaded from: classes11.dex */
public final class d0 {

    /* renamed from: a, reason: collision with root package name */
    public String f381913a;

    /* renamed from: b, reason: collision with root package name */
    public String f381914b;

    /* renamed from: c, reason: collision with root package name */
    public long f381915c;

    /* renamed from: d, reason: collision with root package name */
    public long f381916d;

    /* renamed from: e, reason: collision with root package name */
    public long f381917e;

    /* renamed from: f, reason: collision with root package name */
    public long f381918f;

    /* renamed from: g, reason: collision with root package name */
    public long f381919g;

    /* renamed from: h, reason: collision with root package name */
    public long f381920h;

    /* renamed from: i, reason: collision with root package name */
    public long f381921i;

    /* renamed from: j, reason: collision with root package name */
    public long f381922j;

    /* renamed from: k, reason: collision with root package name */
    public long f381923k;

    public d0(String str, String str2, long j16, long j17, long j18, long j19, long j26, long j27, long j28, long j29, long j36, int i16, kotlin.jvm.internal.i iVar) {
        String str3 = (i16 & 1) != 0 ? null : str;
        String str4 = (i16 & 2) == 0 ? str2 : null;
        long j37 = (i16 & 4) != 0 ? 0L : j16;
        long j38 = (i16 & 8) != 0 ? 0L : j17;
        long j39 = (i16 & 16) != 0 ? 0L : j18;
        long j46 = (i16 & 32) != 0 ? 0L : j19;
        long j47 = (i16 & 64) != 0 ? 0L : j26;
        long j48 = (i16 & 128) != 0 ? 0L : j27;
        long j49 = (i16 & 256) != 0 ? 0L : j28;
        long j56 = (i16 & 512) != 0 ? 0L : j29;
        long j57 = (i16 & 1024) != 0 ? 0L : j36;
        this.f381913a = str3;
        this.f381914b = str4;
        this.f381915c = j37;
        this.f381916d = j38;
        this.f381917e = j39;
        this.f381918f = j46;
        this.f381919g = j47;
        this.f381920h = j48;
        this.f381921i = j49;
        this.f381922j = j56;
        this.f381923k = j57;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return kotlin.jvm.internal.o.b(this.f381913a, d0Var.f381913a) && kotlin.jvm.internal.o.b(this.f381914b, d0Var.f381914b) && this.f381915c == d0Var.f381915c && this.f381916d == d0Var.f381916d && this.f381917e == d0Var.f381917e && this.f381918f == d0Var.f381918f && this.f381919g == d0Var.f381919g && this.f381920h == d0Var.f381920h && this.f381921i == d0Var.f381921i && this.f381922j == d0Var.f381922j && this.f381923k == d0Var.f381923k;
    }

    public int hashCode() {
        String str = this.f381913a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f381914b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        long j16 = this.f381915c;
        int i16 = (iHashCode2 + ((int) (j16 ^ (j16 >>> 32)))) * 31;
        long j17 = this.f381916d;
        int i17 = (i16 + ((int) (j17 ^ (j17 >>> 32)))) * 31;
        long j18 = this.f381917e;
        int i18 = (i17 + ((int) (j18 ^ (j18 >>> 32)))) * 31;
        long j19 = this.f381918f;
        int i19 = (i18 + ((int) (j19 ^ (j19 >>> 32)))) * 31;
        long j26 = this.f381919g;
        int i26 = (i19 + ((int) (j26 ^ (j26 >>> 32)))) * 31;
        long j27 = this.f381920h;
        int i27 = (i26 + ((int) (j27 ^ (j27 >>> 32)))) * 31;
        long j28 = this.f381921i;
        int i28 = (i27 + ((int) (j28 ^ (j28 >>> 32)))) * 31;
        long j29 = this.f381922j;
        int i29 = (i28 + ((int) (j29 ^ (j29 >>> 32)))) * 31;
        long j36 = this.f381923k;
        return i29 + ((int) (j36 ^ (j36 >>> 32)));
    }

    public String toString() {
        return "SmapsItem(name=" + this.f381913a + ", permission=" + this.f381914b + ", count=" + this.f381915c + ", vmSize=" + this.f381916d + ", rss=" + this.f381917e + ", pss=" + this.f381918f + ", sharedClean=" + this.f381919g + ", sharedDirty=" + this.f381920h + ", privateClean=" + this.f381921i + ", privateDirty=" + this.f381922j + ", swapPss=" + this.f381923k + ")";
    }
}
