package gp0;

/* loaded from: classes6.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final float f255118a;

    /* renamed from: b, reason: collision with root package name */
    public final float f255119b;

    /* renamed from: c, reason: collision with root package name */
    public final float f255120c;

    /* renamed from: d, reason: collision with root package name */
    public final float f255121d;

    /* renamed from: e, reason: collision with root package name */
    public final float f255122e;

    /* renamed from: f, reason: collision with root package name */
    public final float f255123f;

    public l(float f16, float f17, float f18, float f19, float f26, float f27) {
        this.f255118a = f16;
        this.f255119b = f17;
        this.f255120c = f18;
        this.f255121d = f19;
        this.f255122e = f26;
        this.f255123f = f27;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Float.compare(this.f255118a, lVar.f255118a) == 0 && Float.compare(this.f255119b, lVar.f255119b) == 0 && Float.compare(this.f255120c, lVar.f255120c) == 0 && Float.compare(this.f255121d, lVar.f255121d) == 0 && Float.compare(this.f255122e, lVar.f255122e) == 0 && Float.compare(this.f255123f, lVar.f255123f) == 0;
    }

    public int hashCode() {
        return (((((((((Float.hashCode(this.f255118a) * 31) + Float.hashCode(this.f255119b)) * 31) + Float.hashCode(this.f255120c)) * 31) + Float.hashCode(this.f255121d)) * 31) + Float.hashCode(this.f255122e)) * 31) + Float.hashCode(this.f255123f);
    }

    public String toString() {
        return "MJSegmentColorInfo(brightness=" + this.f255118a + ", contrast=" + this.f255119b + ", saturation=" + this.f255120c + ", temperature=" + this.f255121d + ", vignette=" + this.f255122e + ", sharpness=" + this.f255123f + ')';
    }
}
