package tk0;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final String f365137a;

    /* renamed from: b, reason: collision with root package name */
    public long f365138b;

    /* renamed from: c, reason: collision with root package name */
    public long f365139c;

    /* renamed from: d, reason: collision with root package name */
    public long f365140d;

    /* renamed from: e, reason: collision with root package name */
    public double f365141e;

    /* renamed from: f, reason: collision with root package name */
    public final ConcurrentHashMap f365142f;

    /* renamed from: g, reason: collision with root package name */
    public long f365143g;

    /* renamed from: h, reason: collision with root package name */
    public long f365144h;

    /* renamed from: i, reason: collision with root package name */
    public long f365145i;

    /* renamed from: j, reason: collision with root package name */
    public long f365146j;

    public u(String frameSetRootId, long j16, long j17, long j18, double d16, ConcurrentHashMap concurrentHashMap, long j19, long j26, long j27, long j28, int i16, kotlin.jvm.internal.i iVar) {
        long j29 = (i16 & 2) != 0 ? 0L : j16;
        long j36 = (i16 & 4) != 0 ? 0L : j17;
        long j37 = (i16 & 8) != 0 ? 0L : j18;
        double d17 = (i16 & 16) != 0 ? 0.0d : d16;
        ConcurrentHashMap renderStartMap = (i16 & 32) != 0 ? new ConcurrentHashMap() : concurrentHashMap;
        long j38 = (i16 & 64) != 0 ? 0L : j19;
        long j39 = (i16 & 128) != 0 ? 0L : j26;
        long j46 = (i16 & 256) != 0 ? 0L : j27;
        long j47 = (i16 & 512) != 0 ? 0L : j28;
        kotlin.jvm.internal.o.g(frameSetRootId, "frameSetRootId");
        kotlin.jvm.internal.o.g(renderStartMap, "renderStartMap");
        this.f365137a = frameSetRootId;
        this.f365138b = j29;
        this.f365139c = j36;
        this.f365140d = j37;
        this.f365141e = d17;
        this.f365142f = renderStartMap;
        this.f365143g = j38;
        this.f365144h = j39;
        this.f365145i = j46;
        this.f365146j = j47;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return kotlin.jvm.internal.o.b(this.f365137a, uVar.f365137a) && this.f365138b == uVar.f365138b && this.f365139c == uVar.f365139c && this.f365140d == uVar.f365140d && Double.compare(this.f365141e, uVar.f365141e) == 0 && kotlin.jvm.internal.o.b(this.f365142f, uVar.f365142f) && this.f365143g == uVar.f365143g && this.f365144h == uVar.f365144h && this.f365145i == uVar.f365145i && this.f365146j == uVar.f365146j;
    }

    public int hashCode() {
        return (((((((((((((((((this.f365137a.hashCode() * 31) + Long.hashCode(this.f365138b)) * 31) + Long.hashCode(this.f365139c)) * 31) + Long.hashCode(this.f365140d)) * 31) + Double.hashCode(this.f365141e)) * 31) + this.f365142f.hashCode()) * 31) + Long.hashCode(this.f365143g)) * 31) + Long.hashCode(this.f365144h)) * 31) + Long.hashCode(this.f365145i)) * 31) + Long.hashCode(this.f365146j);
    }

    public String toString() {
        return "MagicCardFrameSetCacheReportInfo(frameSetRootId=" + this.f365137a + ", totalCacheNum=" + this.f365138b + ", missCacheNum=" + this.f365139c + ", hitCacheNum=" + this.f365140d + ", totalRenderTime=" + this.f365141e + ", renderStartMap=" + this.f365142f + ", renderNum=" + this.f365143g + ", exposeNum=" + this.f365144h + ", entryStartTime=" + this.f365145i + ", sceneActiveTime=" + this.f365146j + ')';
    }
}
