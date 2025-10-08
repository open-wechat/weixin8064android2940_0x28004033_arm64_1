package j23;

/* loaded from: classes8.dex */
public final class i0 {

    /* renamed from: i */
    public static final h0 f276208i = new h0(null);

    /* renamed from: a */
    public final long f276209a;

    /* renamed from: b */
    public final long f276210b;

    /* renamed from: c */
    public final int f276211c;

    /* renamed from: d */
    public final int f276212d;

    /* renamed from: e */
    public final long f276213e;

    /* renamed from: f */
    public final long f276214f;

    /* renamed from: g */
    public final long f276215g;

    /* renamed from: h */
    public final long f276216h;

    public i0(long j16, long j17, int i16, int i17, long j18, long j19, long j26, long j27) {
        this.f276209a = j16;
        this.f276210b = j17;
        this.f276211c = i16;
        this.f276212d = i17;
        this.f276213e = j18;
        this.f276214f = j19;
        this.f276215g = j26;
        this.f276216h = j27;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        return this.f276209a == i0Var.f276209a && this.f276210b == i0Var.f276210b && this.f276211c == i0Var.f276211c && this.f276212d == i0Var.f276212d && this.f276213e == i0Var.f276213e && this.f276214f == i0Var.f276214f && this.f276215g == i0Var.f276215g && this.f276216h == i0Var.f276216h;
    }

    public int hashCode() {
        return (((((((((((((Long.hashCode(this.f276209a) * 31) + Long.hashCode(this.f276210b)) * 31) + Integer.hashCode(this.f276211c)) * 31) + Integer.hashCode(this.f276212d)) * 31) + Long.hashCode(this.f276213e)) * 31) + Long.hashCode(this.f276214f)) * 31) + Long.hashCode(this.f276215g)) * 31) + Long.hashCode(this.f276216h);
    }

    public String toString() {
        return "MBBizPermissionConfigInfo(maxStorageSize=" + this.f276209a + ", maxNetWorkFileSizeLimit=" + this.f276210b + ", maxNetWorkConcurrent=" + this.f276211c + ", defaultTimeOut=" + this.f276212d + ", maxTempFileTotalSize=" + this.f276213e + ", maxTempFileSize=" + this.f276214f + ", minTempFileSize=" + this.f276215g + ", maxUsrFileSize=" + this.f276216h + ')';
    }
}
