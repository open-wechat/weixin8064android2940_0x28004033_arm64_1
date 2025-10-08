package vh0;

/* loaded from: classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final String f381742a;

    /* renamed from: b, reason: collision with root package name */
    public int f381743b;

    /* renamed from: c, reason: collision with root package name */
    public String f381744c;

    /* renamed from: d, reason: collision with root package name */
    public final String f381745d;

    public r(String url, int i16, String str, String str2) {
        kotlin.jvm.internal.o.g(url, "url");
        this.f381742a = url;
        this.f381743b = i16;
        this.f381744c = str;
        this.f381745d = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return kotlin.jvm.internal.o.b(this.f381742a, rVar.f381742a) && this.f381743b == rVar.f381743b && kotlin.jvm.internal.o.b(this.f381744c, rVar.f381744c) && kotlin.jvm.internal.o.b(this.f381745d, rVar.f381745d);
    }

    public int hashCode() {
        int iHashCode = ((this.f381742a.hashCode() * 31) + Integer.hashCode(this.f381743b)) * 31;
        String str = this.f381744c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f381745d;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "url:" + this.f381742a + ", level:" + this.f381743b + ", desc:" + this.f381744c + " backUrl: " + this.f381745d;
    }
}
