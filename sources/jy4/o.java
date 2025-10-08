package jy4;

/* loaded from: classes6.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final String f284764a;

    /* renamed from: b, reason: collision with root package name */
    public final String f284765b;

    /* renamed from: c, reason: collision with root package name */
    public final String f284766c;

    /* renamed from: d, reason: collision with root package name */
    public final String f284767d;

    /* renamed from: e, reason: collision with root package name */
    public final String f284768e;

    /* renamed from: f, reason: collision with root package name */
    public final String f284769f;

    public o(String fileExt, String defaultAppName, String defaultPkgName, String fileName, String mimeType, String filePath) {
        kotlin.jvm.internal.o.g(fileExt, "fileExt");
        kotlin.jvm.internal.o.g(defaultAppName, "defaultAppName");
        kotlin.jvm.internal.o.g(defaultPkgName, "defaultPkgName");
        kotlin.jvm.internal.o.g(fileName, "fileName");
        kotlin.jvm.internal.o.g(mimeType, "mimeType");
        kotlin.jvm.internal.o.g(filePath, "filePath");
        this.f284764a = fileExt;
        this.f284765b = defaultAppName;
        this.f284766c = defaultPkgName;
        this.f284767d = fileName;
        this.f284768e = mimeType;
        this.f284769f = filePath;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return kotlin.jvm.internal.o.b(this.f284764a, oVar.f284764a) && kotlin.jvm.internal.o.b(this.f284765b, oVar.f284765b) && kotlin.jvm.internal.o.b(this.f284766c, oVar.f284766c) && kotlin.jvm.internal.o.b(this.f284767d, oVar.f284767d) && kotlin.jvm.internal.o.b(this.f284768e, oVar.f284768e) && kotlin.jvm.internal.o.b(this.f284769f, oVar.f284769f);
    }

    public int hashCode() {
        return (((((((((this.f284764a.hashCode() * 31) + this.f284765b.hashCode()) * 31) + this.f284766c.hashCode()) * 31) + this.f284767d.hashCode()) * 31) + this.f284768e.hashCode()) * 31) + this.f284769f.hashCode();
    }

    public String toString() {
        return "FileUIBasicParams(fileExt=" + this.f284764a + ", defaultAppName=" + this.f284765b + ", defaultPkgName=" + this.f284766c + ", fileName=" + this.f284767d + ", mimeType=" + this.f284768e + ", filePath=" + this.f284769f + ')';
    }
}
