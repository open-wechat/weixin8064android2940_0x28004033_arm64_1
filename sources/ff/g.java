package ff;

/* loaded from: classes10.dex */
public final class g implements k {

    /* renamed from: a, reason: collision with root package name */
    public final int f228497a;

    /* renamed from: b, reason: collision with root package name */
    public final float f228498b;

    /* renamed from: c, reason: collision with root package name */
    public final String f228499c;

    /* renamed from: d, reason: collision with root package name */
    public final String f228500d;

    public g(int i16, float f16, String path, String str) {
        kotlin.jvm.internal.o.g(path, "path");
        this.f228497a = i16;
        this.f228498b = f16;
        this.f228499c = path;
        this.f228500d = str;
    }

    @Override // ff.k
    public String a() {
        return "FaceContourInfo(path='" + this.f228499c + "', pathMd5='" + this.f228500d + "')";
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f228497a == gVar.f228497a && Float.compare(this.f228498b, gVar.f228498b) == 0 && kotlin.jvm.internal.o.b(this.f228499c, gVar.f228499c) && kotlin.jvm.internal.o.b(this.f228500d, gVar.f228500d);
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.f228497a) * 31) + Float.hashCode(this.f228498b)) * 31) + this.f228499c.hashCode()) * 31;
        String str = this.f228500d;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "FaceContourInfo(faceModel=" + this.f228497a + ", alpha=" + this.f228498b + ", path=" + this.f228499c + ", pathMd5=" + this.f228500d + ')';
    }
}
