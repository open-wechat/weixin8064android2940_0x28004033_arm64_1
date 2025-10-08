package l92;

/* loaded from: classes3.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final float f296831a;

    /* renamed from: b, reason: collision with root package name */
    public final float f296832b;

    /* renamed from: c, reason: collision with root package name */
    public final float f296833c;

    /* renamed from: d, reason: collision with root package name */
    public final float f296834d;

    public g(float f16, float f17, float f18, float f19) {
        this.f296831a = f16;
        this.f296832b = f17;
        this.f296833c = f18;
        this.f296834d = f19;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Float.compare(this.f296831a, gVar.f296831a) == 0 && Float.compare(this.f296832b, gVar.f296832b) == 0 && Float.compare(this.f296833c, gVar.f296833c) == 0 && Float.compare(this.f296834d, gVar.f296834d) == 0;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.f296831a) * 31) + Float.hashCode(this.f296832b)) * 31) + Float.hashCode(this.f296833c)) * 31) + Float.hashCode(this.f296834d);
    }

    public String toString() {
        return "MicHoleInfo(xRatio=" + this.f296831a + ", yRatio=" + this.f296832b + ", wRatio=" + this.f296833c + ", hRatio=" + this.f296834d + ')';
    }
}
