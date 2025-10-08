package h3;

/* loaded from: classes10.dex */
public final class m {

    /* renamed from: c, reason: collision with root package name */
    public static final m f258625c = new m(1.0f, 0.0f);

    /* renamed from: a, reason: collision with root package name */
    public final float f258626a;

    /* renamed from: b, reason: collision with root package name */
    public final float f258627b;

    public m(float f16, float f17) {
        this.f258626a = f16;
        this.f258627b = f17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        if (this.f258626a == mVar.f258626a) {
            return (this.f258627b > mVar.f258627b ? 1 : (this.f258627b == mVar.f258627b ? 0 : -1)) == 0;
        }
        return false;
    }

    public int hashCode() {
        return (Float.hashCode(this.f258626a) * 31) + Float.hashCode(this.f258627b);
    }

    public String toString() {
        return "TextGeometricTransform(scaleX=" + this.f258626a + ", skewX=" + this.f258627b + ')';
    }
}
