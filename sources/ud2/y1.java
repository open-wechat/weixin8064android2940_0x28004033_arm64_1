package ud2;

/* loaded from: classes3.dex */
public final class y1 {

    /* renamed from: a, reason: collision with root package name */
    public float f372396a;

    /* renamed from: b, reason: collision with root package name */
    public final int f372397b;

    /* renamed from: c, reason: collision with root package name */
    public final int f372398c;

    /* renamed from: d, reason: collision with root package name */
    public final int f372399d;

    /* renamed from: e, reason: collision with root package name */
    public final int f372400e;

    /* renamed from: f, reason: collision with root package name */
    public final float f372401f;

    public y1(float f16, int i16, int i17, int i18, int i19, float f17) {
        this.f372396a = f16;
        this.f372397b = i16;
        this.f372398c = i17;
        this.f372399d = i18;
        this.f372400e = i19;
        this.f372401f = f17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y1)) {
            return false;
        }
        y1 y1Var = (y1) obj;
        return Float.compare(this.f372396a, y1Var.f372396a) == 0 && this.f372397b == y1Var.f372397b && this.f372398c == y1Var.f372398c && this.f372399d == y1Var.f372399d && this.f372400e == y1Var.f372400e && Float.compare(this.f372401f, y1Var.f372401f) == 0;
    }

    public int hashCode() {
        return (((((((((Float.hashCode(this.f372396a) * 31) + Integer.hashCode(this.f372397b)) * 31) + Integer.hashCode(this.f372398c)) * 31) + Integer.hashCode(this.f372399d)) * 31) + Integer.hashCode(this.f372400e)) * 31) + Float.hashCode(this.f372401f);
    }

    public String toString() {
        return "BgParams(bgRadius=" + this.f372396a + ", bgLeftTopColor=" + this.f372397b + ", bgRightBottomColor=" + this.f372398c + ", bgMaskColor=" + this.f372399d + ", borderColor=" + this.f372400e + ", borderWidth=" + this.f372401f + ')';
    }
}
