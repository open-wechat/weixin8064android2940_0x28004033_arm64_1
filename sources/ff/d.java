package ff;

/* loaded from: classes10.dex */
public final class d implements k {

    /* renamed from: a, reason: collision with root package name */
    public final float f228474a;

    /* renamed from: b, reason: collision with root package name */
    public final int f228475b;

    /* renamed from: c, reason: collision with root package name */
    public final b f228476c;

    /* renamed from: d, reason: collision with root package name */
    public final String f228477d;

    /* renamed from: e, reason: collision with root package name */
    public final String f228478e;

    /* renamed from: f, reason: collision with root package name */
    public final float f228479f;

    public d(float f16, int i16, b blendMode, String path, String str, float f17) {
        kotlin.jvm.internal.o.g(blendMode, "blendMode");
        kotlin.jvm.internal.o.g(path, "path");
        this.f228474a = f16;
        this.f228475b = i16;
        this.f228476c = blendMode;
        this.f228477d = path;
        this.f228478e = str;
        this.f228479f = f17;
    }

    @Override // ff.k
    public String a() {
        return "EyeBrowInfo(path='" + this.f228477d + "', pathMd5='" + this.f228478e + "')";
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Float.compare(this.f228474a, dVar.f228474a) == 0 && this.f228475b == dVar.f228475b && this.f228476c == dVar.f228476c && kotlin.jvm.internal.o.b(this.f228477d, dVar.f228477d) && kotlin.jvm.internal.o.b(this.f228478e, dVar.f228478e) && Float.compare(this.f228479f, dVar.f228479f) == 0;
    }

    public int hashCode() {
        int iHashCode = ((((((Float.hashCode(this.f228474a) * 31) + Integer.hashCode(this.f228475b)) * 31) + this.f228476c.hashCode()) * 31) + this.f228477d.hashCode()) * 31;
        String str = this.f228478e;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Float.hashCode(this.f228479f);
    }

    public String toString() {
        return "EyeBrowInfo(alpha=" + this.f228474a + ", faceModel=" + this.f228475b + ", blendMode=" + this.f228476c + ", path=" + this.f228477d + ", pathMd5=" + this.f228478e + ", shrinkRate=" + this.f228479f + ')';
    }
}
