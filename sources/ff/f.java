package ff;

/* loaded from: classes10.dex */
public final class f implements k {

    /* renamed from: a, reason: collision with root package name */
    public final float f228489a;

    /* renamed from: b, reason: collision with root package name */
    public final b f228490b;

    /* renamed from: c, reason: collision with root package name */
    public final String f228491c;

    /* renamed from: d, reason: collision with root package name */
    public final String f228492d;

    /* renamed from: e, reason: collision with root package name */
    public final String f228493e;

    /* renamed from: f, reason: collision with root package name */
    public final String f228494f;

    public f(float f16, b blendMode, String path, String str, String str2, String str3) {
        kotlin.jvm.internal.o.g(blendMode, "blendMode");
        kotlin.jvm.internal.o.g(path, "path");
        this.f228489a = f16;
        this.f228490b = blendMode;
        this.f228491c = path;
        this.f228492d = str;
        this.f228493e = str2;
        this.f228494f = str3;
        if (str2 == null || str2.length() == 0) {
            e[] eVarArr = e.f228483d;
        } else {
            e[] eVarArr2 = e.f228483d;
        }
    }

    @Override // ff.k
    public String a() {
        return "EyeShadowInfoV1(path='" + this.f228491c + "', pathMd5='" + this.f228492d + "', shimmerPosPath=" + this.f228493e + ", shimmerPosPathMd5='" + this.f228494f + "')";
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Float.compare(this.f228489a, fVar.f228489a) == 0 && this.f228490b == fVar.f228490b && kotlin.jvm.internal.o.b(this.f228491c, fVar.f228491c) && kotlin.jvm.internal.o.b(this.f228492d, fVar.f228492d) && kotlin.jvm.internal.o.b(this.f228493e, fVar.f228493e) && kotlin.jvm.internal.o.b(this.f228494f, fVar.f228494f);
    }

    public int hashCode() {
        int iHashCode = ((((Float.hashCode(this.f228489a) * 31) + this.f228490b.hashCode()) * 31) + this.f228491c.hashCode()) * 31;
        String str = this.f228492d;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f228493e;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f228494f;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "EyeShadowInfoV2(alpha=" + this.f228489a + ", blendMode=" + this.f228490b + ", path=" + this.f228491c + ", pathMd5=" + this.f228492d + ", shimmerPosPath=" + this.f228493e + ", shimmerPosPathMd5=" + this.f228494f + ')';
    }
}
