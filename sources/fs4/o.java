package fs4;

/* loaded from: classes7.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public long f233266a;

    /* renamed from: b, reason: collision with root package name */
    public String f233267b;

    /* renamed from: c, reason: collision with root package name */
    public long f233268c;

    /* renamed from: d, reason: collision with root package name */
    public long f233269d;

    /* renamed from: e, reason: collision with root package name */
    public long f233270e;

    /* renamed from: f, reason: collision with root package name */
    public long f233271f;

    /* renamed from: g, reason: collision with root package name */
    public long f233272g;

    /* renamed from: h, reason: collision with root package name */
    public long f233273h;

    /* renamed from: i, reason: collision with root package name */
    public long f233274i;

    /* renamed from: j, reason: collision with root package name */
    public int f233275j;

    /* renamed from: k, reason: collision with root package name */
    public int f233276k;

    public o(long j16, String str, long j17, long j18, long j19, long j26, long j27, long j28, long j29, int i16, int i17, int i18, kotlin.jvm.internal.i iVar) {
        long j36 = (i18 & 1) != 0 ? 0L : j16;
        String fromUser = (i18 & 2) != 0 ? "" : str;
        long j37 = (i18 & 4) != 0 ? 0L : j17;
        long j38 = (i18 & 8) != 0 ? 0L : j18;
        long j39 = (i18 & 16) != 0 ? 0L : j19;
        long j46 = (i18 & 32) != 0 ? 0L : j26;
        long j47 = (i18 & 64) != 0 ? 0L : j27;
        long j48 = (i18 & 128) != 0 ? 0L : j28;
        long j49 = (i18 & 256) != 0 ? 0L : j29;
        int i19 = (i18 & 512) != 0 ? 0 : i16;
        int i26 = (i18 & 1024) != 0 ? 0 : i17;
        kotlin.jvm.internal.o.g(fromUser, "fromUser");
        this.f233266a = j36;
        this.f233267b = fromUser;
        this.f233268c = j37;
        this.f233269d = j38;
        this.f233270e = j39;
        this.f233271f = j46;
        this.f233272g = j47;
        this.f233273h = j48;
        this.f233274i = j49;
        this.f233275j = i19;
        this.f233276k = i26;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f233266a == oVar.f233266a && kotlin.jvm.internal.o.b(this.f233267b, oVar.f233267b) && this.f233268c == oVar.f233268c && this.f233269d == oVar.f233269d && this.f233270e == oVar.f233270e && this.f233271f == oVar.f233271f && this.f233272g == oVar.f233272g && this.f233273h == oVar.f233273h && this.f233274i == oVar.f233274i && this.f233275j == oVar.f233275j && this.f233276k == oVar.f233276k;
    }

    public int hashCode() {
        return (((((((((((((((((((Long.hashCode(this.f233266a) * 31) + this.f233267b.hashCode()) * 31) + Long.hashCode(this.f233268c)) * 31) + Long.hashCode(this.f233269d)) * 31) + Long.hashCode(this.f233270e)) * 31) + Long.hashCode(this.f233271f)) * 31) + Long.hashCode(this.f233272g)) * 31) + Long.hashCode(this.f233273h)) * 31) + Long.hashCode(this.f233274i)) * 31) + Integer.hashCode(this.f233275j)) * 31) + Integer.hashCode(this.f233276k);
    }

    public String toString() {
        return "VideoMsgPreloadData(msgSvrId=" + this.f233266a + ", fromUser=" + this.f233267b + ", cdnUrlSize=" + this.f233268c + ", cdnUrlPri=" + this.f233269d + ", cdnUrlPd=" + this.f233270e + ", cdnRawUrlSize=" + this.f233271f + ", cdnRawUrlPri=" + this.f233272g + ", cdnRawUrlPd=" + this.f233273h + ", createTime=" + this.f233274i + ", preloadStatus=" + this.f233275j + ", resourceStatus=" + this.f233276k + ')';
    }
}
