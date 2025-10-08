package eb5;

/* loaded from: classes14.dex */
public final class m {

    /* renamed from: f, reason: collision with root package name */
    public static final m f220280f;

    /* renamed from: a, reason: collision with root package name */
    public final float f220281a;

    /* renamed from: b, reason: collision with root package name */
    public final float f220282b;

    /* renamed from: c, reason: collision with root package name */
    public final float f220283c;

    /* renamed from: d, reason: collision with root package name */
    public final wa5.v f220284d;

    /* renamed from: e, reason: collision with root package name */
    public final wa5.v f220285e;

    static {
        wa5.v vVar = wa5.v.f390267f;
        f220280f = new m(1.0f, 1.0f, 1.0f, vVar, vVar);
    }

    public m(float f16, float f17, float f18, wa5.v baseTransform, wa5.v userTransform) {
        kotlin.jvm.internal.o.g(baseTransform, "baseTransform");
        kotlin.jvm.internal.o.g(userTransform, "userTransform");
        this.f220281a = f16;
        this.f220282b = f17;
        this.f220283c = f18;
        this.f220284d = baseTransform;
        this.f220285e = userTransform;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Float.compare(this.f220281a, mVar.f220281a) == 0 && Float.compare(this.f220282b, mVar.f220282b) == 0 && Float.compare(this.f220283c, mVar.f220283c) == 0 && kotlin.jvm.internal.o.b(this.f220284d, mVar.f220284d) && kotlin.jvm.internal.o.b(this.f220285e, mVar.f220285e);
    }

    public int hashCode() {
        return (((((((Float.hashCode(this.f220281a) * 31) + Float.hashCode(this.f220282b)) * 31) + Float.hashCode(this.f220283c)) * 31) + this.f220284d.hashCode()) * 31) + this.f220285e.hashCode();
    }

    public String toString() {
        return "InitialZoom(minScale=" + this.f220281a + ", mediumScale=" + this.f220282b + ", maxScale=" + this.f220283c + ", baseTransform=" + this.f220284d + ", userTransform=" + this.f220285e + ')';
    }
}
