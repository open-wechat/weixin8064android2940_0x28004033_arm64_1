package xm2;

/* loaded from: classes12.dex */
public final class y5 {

    /* renamed from: a, reason: collision with root package name */
    public String f425289a;

    /* renamed from: b, reason: collision with root package name */
    public int f425290b;

    /* renamed from: c, reason: collision with root package name */
    public String f425291c;

    /* renamed from: d, reason: collision with root package name */
    public String f425292d;

    /* renamed from: e, reason: collision with root package name */
    public long f425293e;

    /* renamed from: f, reason: collision with root package name */
    public final int f425294f;

    /* renamed from: g, reason: collision with root package name */
    public String f425295g;

    /* renamed from: h, reason: collision with root package name */
    public String f425296h;

    /* renamed from: i, reason: collision with root package name */
    public long f425297i;

    public y5(String mediaId, int i16, String decodeType, String preloadType, long j16, int i17, String viewType, String specType, long j17) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(decodeType, "decodeType");
        kotlin.jvm.internal.o.g(preloadType, "preloadType");
        kotlin.jvm.internal.o.g(viewType, "viewType");
        kotlin.jvm.internal.o.g(specType, "specType");
        this.f425289a = mediaId;
        this.f425290b = i16;
        this.f425291c = decodeType;
        this.f425292d = preloadType;
        this.f425293e = j16;
        this.f425294f = i17;
        this.f425295g = viewType;
        this.f425296h = specType;
        this.f425297i = j17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y5)) {
            return false;
        }
        y5 y5Var = (y5) obj;
        return kotlin.jvm.internal.o.b(this.f425289a, y5Var.f425289a) && this.f425290b == y5Var.f425290b && kotlin.jvm.internal.o.b(this.f425291c, y5Var.f425291c) && kotlin.jvm.internal.o.b(this.f425292d, y5Var.f425292d) && this.f425293e == y5Var.f425293e && this.f425294f == y5Var.f425294f && kotlin.jvm.internal.o.b(this.f425295g, y5Var.f425295g) && kotlin.jvm.internal.o.b(this.f425296h, y5Var.f425296h) && this.f425297i == y5Var.f425297i;
    }

    public int hashCode() {
        return (((((((((((((((this.f425289a.hashCode() * 31) + Integer.hashCode(this.f425290b)) * 31) + this.f425291c.hashCode()) * 31) + this.f425292d.hashCode()) * 31) + Long.hashCode(this.f425293e)) * 31) + Integer.hashCode(this.f425294f)) * 31) + this.f425295g.hashCode()) * 31) + this.f425296h.hashCode()) * 31) + Long.hashCode(this.f425297i);
    }

    public String toString() {
        return "DebugInfoData(mediaId=" + this.f425289a + ", position=" + this.f425290b + ", decodeType=" + this.f425291c + ", preloadType=" + this.f425292d + ", firstFrameTime=" + this.f425293e + ", bufferingCount=" + this.f425294f + ", viewType=" + this.f425295g + ", specType=" + this.f425296h + ", videoBitRate=" + this.f425297i + ')';
    }
}
