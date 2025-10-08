package vt0;

/* loaded from: classes8.dex */
public final class v0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f385997a;

    /* renamed from: b, reason: collision with root package name */
    public final String f385998b;

    /* renamed from: c, reason: collision with root package name */
    public final int f385999c;

    /* renamed from: d, reason: collision with root package name */
    public final int f386000d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f386001e;

    /* renamed from: f, reason: collision with root package name */
    public final String f386002f;

    /* renamed from: g, reason: collision with root package name */
    public final String f386003g;

    /* renamed from: h, reason: collision with root package name */
    public final int f386004h;

    /* renamed from: i, reason: collision with root package name */
    public final String f386005i;

    /* renamed from: j, reason: collision with root package name */
    public final int f386006j;

    /* renamed from: k, reason: collision with root package name */
    public final double f386007k;

    /* renamed from: l, reason: collision with root package name */
    public final double f386008l;

    public v0(String mimeType, String imagePath, int i16, int i17, boolean z16, String livePhotoVideoPath, String materialName, int i18, String livePhotoFileName, int i19, double d16, double d17) {
        kotlin.jvm.internal.o.g(mimeType, "mimeType");
        kotlin.jvm.internal.o.g(imagePath, "imagePath");
        kotlin.jvm.internal.o.g(livePhotoVideoPath, "livePhotoVideoPath");
        kotlin.jvm.internal.o.g(materialName, "materialName");
        kotlin.jvm.internal.o.g(livePhotoFileName, "livePhotoFileName");
        this.f385997a = mimeType;
        this.f385998b = imagePath;
        this.f385999c = i16;
        this.f386000d = i17;
        this.f386001e = z16;
        this.f386002f = livePhotoVideoPath;
        this.f386003g = materialName;
        this.f386004h = i18;
        this.f386005i = livePhotoFileName;
        this.f386006j = i19;
        this.f386007k = d16;
        this.f386008l = d17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v0)) {
            return false;
        }
        v0 v0Var = (v0) obj;
        return kotlin.jvm.internal.o.b(this.f385997a, v0Var.f385997a) && kotlin.jvm.internal.o.b(this.f385998b, v0Var.f385998b) && this.f385999c == v0Var.f385999c && this.f386000d == v0Var.f386000d && this.f386001e == v0Var.f386001e && kotlin.jvm.internal.o.b(this.f386002f, v0Var.f386002f) && kotlin.jvm.internal.o.b(this.f386003g, v0Var.f386003g) && this.f386004h == v0Var.f386004h && kotlin.jvm.internal.o.b(this.f386005i, v0Var.f386005i) && this.f386006j == v0Var.f386006j && Double.compare(this.f386007k, v0Var.f386007k) == 0 && Double.compare(this.f386008l, v0Var.f386008l) == 0;
    }

    public int hashCode() {
        return (((((((((((((((((((((this.f385997a.hashCode() * 31) + this.f385998b.hashCode()) * 31) + Integer.hashCode(this.f385999c)) * 31) + Integer.hashCode(this.f386000d)) * 31) + Boolean.hashCode(this.f386001e)) * 31) + this.f386002f.hashCode()) * 31) + this.f386003g.hashCode()) * 31) + Integer.hashCode(this.f386004h)) * 31) + this.f386005i.hashCode()) * 31) + Integer.hashCode(this.f386006j)) * 31) + Double.hashCode(this.f386007k)) * 31) + Double.hashCode(this.f386008l);
    }

    public String toString() {
        return "PersonalCreatorExtraData(mimeType=" + this.f385997a + ", imagePath=" + this.f385998b + ", width=" + this.f385999c + ", height=" + this.f386000d + ", isLivePhoto=" + this.f386001e + ", livePhotoVideoPath=" + this.f386002f + ", materialName=" + this.f386003g + ", materialSize=" + this.f386004h + ", livePhotoFileName=" + this.f386005i + ", livePhotoFileSize=" + this.f386006j + ", latitude=" + this.f386007k + ", longitude=" + this.f386008l + ')';
    }
}
