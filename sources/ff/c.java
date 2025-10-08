package ff;

/* loaded from: classes10.dex */
public final class c implements k {

    /* renamed from: a, reason: collision with root package name */
    public final float f228461a;

    /* renamed from: b, reason: collision with root package name */
    public final int f228462b;

    /* renamed from: c, reason: collision with root package name */
    public final b f228463c;

    /* renamed from: d, reason: collision with root package name */
    public final String f228464d;

    /* renamed from: e, reason: collision with root package name */
    public final String f228465e;

    public c(float f16, int i16, b blendMode, String path, String str) {
        kotlin.jvm.internal.o.g(blendMode, "blendMode");
        kotlin.jvm.internal.o.g(path, "path");
        this.f228461a = f16;
        this.f228462b = i16;
        this.f228463c = blendMode;
        this.f228464d = path;
        this.f228465e = str;
    }

    @Override // ff.k
    public String a() {
        return "BlusherStickInfo(path='" + this.f228464d + "', pathMd5='" + this.f228465e + "')";
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Float.compare(this.f228461a, cVar.f228461a) == 0 && this.f228462b == cVar.f228462b && this.f228463c == cVar.f228463c && kotlin.jvm.internal.o.b(this.f228464d, cVar.f228464d) && kotlin.jvm.internal.o.b(this.f228465e, cVar.f228465e);
    }

    public int hashCode() {
        int iHashCode = ((((((Float.hashCode(this.f228461a) * 31) + Integer.hashCode(this.f228462b)) * 31) + this.f228463c.hashCode()) * 31) + this.f228464d.hashCode()) * 31;
        String str = this.f228465e;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "BlusherStickInfo(alpha=" + this.f228461a + ", faceModel=" + this.f228462b + ", blendMode=" + this.f228463c + ", path=" + this.f228464d + ", pathMd5=" + this.f228465e + ')';
    }
}
