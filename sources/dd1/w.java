package dd1;

/* loaded from: classes8.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final String f210230a;

    /* renamed from: b, reason: collision with root package name */
    public final String f210231b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f210232c;

    /* renamed from: d, reason: collision with root package name */
    public final String f210233d;

    /* renamed from: e, reason: collision with root package name */
    public final String f210234e;

    /* renamed from: f, reason: collision with root package name */
    public final Long f210235f;

    public w(String srcUrl, String finalSrcUrl, boolean z16, String str, String str2, Long l16) {
        kotlin.jvm.internal.o.g(srcUrl, "srcUrl");
        kotlin.jvm.internal.o.g(finalSrcUrl, "finalSrcUrl");
        this.f210230a = srcUrl;
        this.f210231b = finalSrcUrl;
        this.f210232c = z16;
        this.f210233d = str;
        this.f210234e = str2;
        this.f210235f = l16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return kotlin.jvm.internal.o.b(this.f210230a, wVar.f210230a) && kotlin.jvm.internal.o.b(this.f210231b, wVar.f210231b) && this.f210232c == wVar.f210232c && kotlin.jvm.internal.o.b(this.f210233d, wVar.f210233d) && kotlin.jvm.internal.o.b(this.f210234e, wVar.f210234e) && kotlin.jvm.internal.o.b(this.f210235f, wVar.f210235f);
    }

    public int hashCode() {
        int iHashCode = ((((this.f210230a.hashCode() * 31) + this.f210231b.hashCode()) * 31) + Boolean.hashCode(this.f210232c)) * 31;
        String str = this.f210233d;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f210234e;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l16 = this.f210235f;
        return iHashCode3 + (l16 != null ? l16.hashCode() : 0);
    }

    public String toString() {
        return "VideoDataSourceBasicPack(srcUrl=" + this.f210230a + ", finalSrcUrl=" + this.f210231b + ", isHls=" + this.f210232c + ", contentType=" + this.f210233d + ", transferEncoding=" + this.f210234e + ", totalContentLength=" + this.f210235f + ')';
    }
}
