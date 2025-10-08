package he2;

import md2.k4;

/* loaded from: classes3.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f260803a;

    /* renamed from: b, reason: collision with root package name */
    public final long f260804b;

    /* renamed from: c, reason: collision with root package name */
    public final long f260805c;

    /* renamed from: d, reason: collision with root package name */
    public final long f260806d;

    /* renamed from: e, reason: collision with root package name */
    public final long f260807e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f260808f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f260809g;

    /* renamed from: h, reason: collision with root package name */
    public final long f260810h;

    /* renamed from: i, reason: collision with root package name */
    public final int f260811i;

    /* renamed from: j, reason: collision with root package name */
    public final f f260812j;

    /* renamed from: k, reason: collision with root package name */
    public final g f260813k;

    /* renamed from: l, reason: collision with root package name */
    public long f260814l;

    /* renamed from: m, reason: collision with root package name */
    public final long f260815m;

    /* renamed from: n, reason: collision with root package name */
    public i f260816n;

    public h(boolean z16, long j16, long j17, long j18, long j19, boolean z17, boolean z18, long j26, int i16, f fVar, g gVar, long j27, long j28, i iVar, int i17, kotlin.jvm.internal.i iVar2) {
        boolean z19 = (i17 & 1) != 0 ? !k4.f304092a.A1() : z16;
        long j29 = (i17 & 2) != 0 ? 200L : j16;
        long j36 = (i17 & 4) != 0 ? 150L : j17;
        long j37 = (i17 & 8) != 0 ? 250L : j18;
        long j38 = (i17 & 16) != 0 ? 250L : j19;
        boolean z26 = (i17 & 32) != 0 ? false : z17;
        boolean z27 = (i17 & 64) == 0 ? z18 : false;
        long j39 = (i17 & 128) == 0 ? j26 : 250L;
        int i18 = (i17 & 256) != 0 ? -500 : i16;
        f flashLightConfig = (i17 & 512) != 0 ? new f(0L, null, 0.0f, 0.0f, 15, null) : fVar;
        long j46 = j39;
        g floatCoverConfig = (i17 & 1024) != 0 ? new g(0L, 0L, 0L, null, 15, null) : gVar;
        long j47 = (i17 & 2048) != 0 ? 1500L : j27;
        long j48 = (i17 & 4096) != 0 ? 1500L : j28;
        i iVar3 = (i17 & 8192) != 0 ? null : iVar;
        kotlin.jvm.internal.o.g(flashLightConfig, "flashLightConfig");
        kotlin.jvm.internal.o.g(floatCoverConfig, "floatCoverConfig");
        this.f260803a = z19;
        this.f260804b = j29;
        this.f260805c = j36;
        this.f260806d = j37;
        this.f260807e = j38;
        this.f260808f = z26;
        this.f260809g = z27;
        this.f260810h = j46;
        this.f260811i = i18;
        this.f260812j = flashLightConfig;
        this.f260813k = floatCoverConfig;
        this.f260814l = j47;
        this.f260815m = j48;
        this.f260816n = iVar3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f260803a == hVar.f260803a && this.f260804b == hVar.f260804b && this.f260805c == hVar.f260805c && this.f260806d == hVar.f260806d && this.f260807e == hVar.f260807e && this.f260808f == hVar.f260808f && this.f260809g == hVar.f260809g && this.f260810h == hVar.f260810h && this.f260811i == hVar.f260811i && kotlin.jvm.internal.o.b(this.f260812j, hVar.f260812j) && kotlin.jvm.internal.o.b(this.f260813k, hVar.f260813k) && this.f260814l == hVar.f260814l && this.f260815m == hVar.f260815m && kotlin.jvm.internal.o.b(this.f260816n, hVar.f260816n);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((Boolean.hashCode(this.f260803a) * 31) + Long.hashCode(this.f260804b)) * 31) + Long.hashCode(this.f260805c)) * 31) + Long.hashCode(this.f260806d)) * 31) + Long.hashCode(this.f260807e)) * 31) + Boolean.hashCode(this.f260808f)) * 31) + Boolean.hashCode(this.f260809g)) * 31) + Long.hashCode(this.f260810h)) * 31) + Integer.hashCode(this.f260811i)) * 31) + this.f260812j.hashCode()) * 31) + this.f260813k.hashCode()) * 31) + Long.hashCode(this.f260814l)) * 31) + Long.hashCode(this.f260815m)) * 31;
        i iVar = this.f260816n;
        return iHashCode + (iVar == null ? 0 : iVar.hashCode());
    }

    public String toString() {
        return "HightLevelAnimParams(scale=" + this.f260803a + ", scaleInDelay=" + this.f260804b + ", scaleInDuration=" + this.f260805c + ", scaleBackDuration=" + this.f260806d + ", alphaOutDuration=" + this.f260807e + ", flashLight=" + this.f260808f + ", floatCover=" + this.f260809g + ", startDuration=" + this.f260810h + ", startFromTranslationX=" + this.f260811i + ", flashLightConfig=" + this.f260812j + ", floatCoverConfig=" + this.f260813k + ", beforeNextCheckDuration=" + this.f260814l + ", beforeAnimOutDuration=" + this.f260815m + ", LightStarConfig=" + this.f260816n + ')';
    }
}
