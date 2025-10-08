package gd1;

/* loaded from: classes14.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final String f237583a;

    /* renamed from: b, reason: collision with root package name */
    public final String f237584b;

    /* renamed from: c, reason: collision with root package name */
    public final String f237585c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f237586d;

    public t(String srcUrl, String downloadId, String cachePath, boolean z16) {
        kotlin.jvm.internal.o.g(srcUrl, "srcUrl");
        kotlin.jvm.internal.o.g(downloadId, "downloadId");
        kotlin.jvm.internal.o.g(cachePath, "cachePath");
        this.f237583a = srcUrl;
        this.f237584b = downloadId;
        this.f237585c = cachePath;
        this.f237586d = z16;
    }

    public static t a(t tVar, String srcUrl, String downloadId, String cachePath, boolean z16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            srcUrl = tVar.f237583a;
        }
        if ((i16 & 2) != 0) {
            downloadId = tVar.f237584b;
        }
        if ((i16 & 4) != 0) {
            cachePath = tVar.f237585c;
        }
        if ((i16 & 8) != 0) {
            z16 = tVar.f237586d;
        }
        tVar.getClass();
        kotlin.jvm.internal.o.g(srcUrl, "srcUrl");
        kotlin.jvm.internal.o.g(downloadId, "downloadId");
        kotlin.jvm.internal.o.g(cachePath, "cachePath");
        return new t(srcUrl, downloadId, cachePath, z16);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return kotlin.jvm.internal.o.b(this.f237583a, tVar.f237583a) && kotlin.jvm.internal.o.b(this.f237584b, tVar.f237584b) && kotlin.jvm.internal.o.b(this.f237585c, tVar.f237585c) && this.f237586d == tVar.f237586d;
    }

    public int hashCode() {
        return (((((this.f237583a.hashCode() * 31) + this.f237584b.hashCode()) * 31) + this.f237585c.hashCode()) * 31) + Boolean.hashCode(this.f237586d);
    }

    public String toString() {
        return "CacheInfo(srcUrl=" + this.f237583a + ", downloadId=" + this.f237584b + ", cachePath=" + this.f237585c + ", isCacheFinished=" + this.f237586d + ')';
    }
}
