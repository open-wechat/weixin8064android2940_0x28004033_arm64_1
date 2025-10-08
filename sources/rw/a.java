package rw;

/* loaded from: classes9.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f350231a;

    /* renamed from: b, reason: collision with root package name */
    public final String f350232b;

    /* renamed from: c, reason: collision with root package name */
    public final String f350233c;

    /* renamed from: d, reason: collision with root package name */
    public String f350234d;

    /* renamed from: e, reason: collision with root package name */
    public final dm.g f350235e;

    /* renamed from: f, reason: collision with root package name */
    public final String f350236f;

    public a(boolean z16, String second, String unZipPath, String errorMsg, dm.g gVar, String url) {
        kotlin.jvm.internal.o.g(second, "second");
        kotlin.jvm.internal.o.g(unZipPath, "unZipPath");
        kotlin.jvm.internal.o.g(errorMsg, "errorMsg");
        kotlin.jvm.internal.o.g(url, "url");
        this.f350231a = z16;
        this.f350232b = second;
        this.f350233c = unZipPath;
        this.f350234d = errorMsg;
        this.f350235e = gVar;
        this.f350236f = url;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f350231a == aVar.f350231a && kotlin.jvm.internal.o.b(this.f350232b, aVar.f350232b) && kotlin.jvm.internal.o.b(this.f350233c, aVar.f350233c) && kotlin.jvm.internal.o.b(this.f350234d, aVar.f350234d) && kotlin.jvm.internal.o.b(this.f350235e, aVar.f350235e) && kotlin.jvm.internal.o.b(this.f350236f, aVar.f350236f);
    }

    public int hashCode() {
        int iHashCode = ((((((Boolean.hashCode(this.f350231a) * 31) + this.f350232b.hashCode()) * 31) + this.f350233c.hashCode()) * 31) + this.f350234d.hashCode()) * 31;
        dm.g gVar = this.f350235e;
        return ((iHashCode + (gVar == null ? 0 : gVar.hashCode())) * 31) + this.f350236f.hashCode();
    }

    public String toString() {
        return "DownloadResultParams(success=" + this.f350231a + ", second=" + this.f350232b + ", unZipPath=" + this.f350233c + ", errorMsg=" + this.f350234d + ", result=" + this.f350235e + ", url=" + this.f350236f + ')';
    }
}
