package f73;

/* loaded from: classes14.dex */
public final class r0 {

    /* renamed from: a, reason: collision with root package name */
    public String f226540a;

    /* renamed from: b, reason: collision with root package name */
    public String f226541b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f226542c;

    /* renamed from: d, reason: collision with root package name */
    public long f226543d;

    /* renamed from: e, reason: collision with root package name */
    public long f226544e;

    /* renamed from: f, reason: collision with root package name */
    public long f226545f;

    /* renamed from: g, reason: collision with root package name */
    public long f226546g;

    /* renamed from: h, reason: collision with root package name */
    public long f226547h;

    /* renamed from: i, reason: collision with root package name */
    public long f226548i;

    /* renamed from: j, reason: collision with root package name */
    public long f226549j;

    public r0(String mediaId, String filePath, boolean z16, long j16, long j17, long j18, long j19, long j26, long j27, long j28) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(filePath, "filePath");
        this.f226540a = mediaId;
        this.f226541b = filePath;
        this.f226542c = z16;
        this.f226543d = j16;
        this.f226544e = j17;
        this.f226545f = j18;
        this.f226546g = j19;
        this.f226547h = j26;
        this.f226548i = j27;
        this.f226549j = j28;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r0)) {
            return false;
        }
        r0 r0Var = (r0) obj;
        return kotlin.jvm.internal.o.b(this.f226540a, r0Var.f226540a) && kotlin.jvm.internal.o.b(this.f226541b, r0Var.f226541b) && this.f226542c == r0Var.f226542c && this.f226543d == r0Var.f226543d && this.f226544e == r0Var.f226544e && this.f226545f == r0Var.f226545f && this.f226546g == r0Var.f226546g && this.f226547h == r0Var.f226547h && this.f226548i == r0Var.f226548i && this.f226549j == r0Var.f226549j;
    }

    public int hashCode() {
        return (((((((((((((((((this.f226540a.hashCode() * 31) + this.f226541b.hashCode()) * 31) + Boolean.hashCode(this.f226542c)) * 31) + Long.hashCode(this.f226543d)) * 31) + Long.hashCode(this.f226544e)) * 31) + Long.hashCode(this.f226545f)) * 31) + Long.hashCode(this.f226546g)) * 31) + Long.hashCode(this.f226547h)) * 31) + Long.hashCode(this.f226548i)) * 31) + Long.hashCode(this.f226549j);
    }

    public String toString() {
        return "FeedPlayInfo(mediaId=" + this.f226540a + ", filePath=" + this.f226541b + ", isFirstPlay=" + this.f226542c + ", exposeTime=" + this.f226543d + ", playTime=" + this.f226544e + ", firstLoadTime=" + this.f226545f + ", firstFrameTime=" + this.f226546g + ", userFirstFrameTime=" + this.f226547h + ", bufferCount=" + this.f226548i + ", bufferTotalTime=" + this.f226549j + ')';
    }
}
