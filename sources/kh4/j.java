package kh4;

/* loaded from: classes6.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f289529a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f289530b;

    /* renamed from: c, reason: collision with root package name */
    public final String f289531c;

    /* renamed from: d, reason: collision with root package name */
    public final String f289532d;

    /* renamed from: e, reason: collision with root package name */
    public final String f289533e;

    public j(boolean z16, boolean z17, String str, String assetsPath, String appId) {
        kotlin.jvm.internal.o.g(assetsPath, "assetsPath");
        kotlin.jvm.internal.o.g(appId, "appId");
        this.f289529a = z16;
        this.f289530b = z17;
        this.f289531c = str;
        this.f289532d = assetsPath;
        this.f289533e = appId;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f289529a == jVar.f289529a && this.f289530b == jVar.f289530b && kotlin.jvm.internal.o.b(this.f289531c, jVar.f289531c) && kotlin.jvm.internal.o.b(this.f289532d, jVar.f289532d) && kotlin.jvm.internal.o.b(this.f289533e, jVar.f289533e);
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.f289529a) * 31) + Boolean.hashCode(this.f289530b)) * 31;
        String str = this.f289531c;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f289532d.hashCode()) * 31) + this.f289533e.hashCode();
    }

    public String toString() {
        return "ReadPkgInfo(isDebugger=" + this.f289529a + ", isPreview=" + this.f289530b + ", resPath=" + this.f289531c + ", assetsPath=" + this.f289532d + ", appId=" + this.f289533e + ')';
    }
}
