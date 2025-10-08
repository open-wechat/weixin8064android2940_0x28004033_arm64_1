package c74;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final int f20213a;

    /* renamed from: b, reason: collision with root package name */
    public final int f20214b;

    /* renamed from: c, reason: collision with root package name */
    public final int f20215c;

    /* renamed from: d, reason: collision with root package name */
    public final int f20216d;

    /* renamed from: e, reason: collision with root package name */
    public final int f20217e;

    /* renamed from: f, reason: collision with root package name */
    public final int f20218f;

    /* renamed from: g, reason: collision with root package name */
    public final int f20219g;

    /* renamed from: h, reason: collision with root package name */
    public final long f20220h;

    /* renamed from: i, reason: collision with root package name */
    public final int f20221i;

    /* renamed from: j, reason: collision with root package name */
    public final int f20222j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f20223k;

    public b(int i16, int i17, int i18, int i19, int i26, int i27, int i28, long j16, int i29, int i36, boolean z16) {
        this.f20213a = i16;
        this.f20214b = i17;
        this.f20215c = i18;
        this.f20216d = i19;
        this.f20217e = i26;
        this.f20218f = i27;
        this.f20219g = i28;
        this.f20220h = j16;
        this.f20221i = i29;
        this.f20222j = i36;
        this.f20223k = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f20213a == bVar.f20213a && this.f20214b == bVar.f20214b && this.f20215c == bVar.f20215c && this.f20216d == bVar.f20216d && this.f20217e == bVar.f20217e && this.f20218f == bVar.f20218f && this.f20219g == bVar.f20219g && this.f20220h == bVar.f20220h && this.f20221i == bVar.f20221i && this.f20222j == bVar.f20222j && this.f20223k == bVar.f20223k;
    }

    public int hashCode() {
        return (((((((((((((((((((Integer.hashCode(this.f20213a) * 31) + Integer.hashCode(this.f20214b)) * 31) + Integer.hashCode(this.f20215c)) * 31) + Integer.hashCode(this.f20216d)) * 31) + Integer.hashCode(this.f20217e)) * 31) + Integer.hashCode(this.f20218f)) * 31) + Integer.hashCode(this.f20219g)) * 31) + Long.hashCode(this.f20220h)) * 31) + Integer.hashCode(this.f20221i)) * 31) + Integer.hashCode(this.f20222j)) * 31) + Boolean.hashCode(this.f20223k);
    }

    public String toString() {
        return "Measurement(playDuration=" + this.f20213a + ", startWaitTime=" + this.f20214b + ", moovWaitTime=" + this.f20215c + ", bufferingCount=" + this.f20216d + ", avgBufferingDuration=" + this.f20217e + ", pageTime=" + this.f20218f + ", errorCode=" + this.f20219g + ", timeBeforeFirstFrame=" + this.f20220h + ", seekFlags=" + this.f20221i + ", maxProgressMilliseconds=" + this.f20222j + ", completed=" + this.f20223k + ')';
    }
}
