package dk2;

/* loaded from: classes3.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public String f212110a;

    /* renamed from: b, reason: collision with root package name */
    public String f212111b;

    /* renamed from: c, reason: collision with root package name */
    public String f212112c;

    public g(String session, String productId, String source, int i16, kotlin.jvm.internal.i iVar) {
        session = (i16 & 1) != 0 ? "" : session;
        productId = (i16 & 2) != 0 ? "" : productId;
        source = (i16 & 4) != 0 ? "" : source;
        kotlin.jvm.internal.o.g(session, "session");
        kotlin.jvm.internal.o.g(productId, "productId");
        kotlin.jvm.internal.o.g(source, "source");
        this.f212110a = session;
        this.f212111b = productId;
        this.f212112c = source;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return kotlin.jvm.internal.o.b(this.f212110a, gVar.f212110a) && kotlin.jvm.internal.o.b(this.f212111b, gVar.f212111b) && kotlin.jvm.internal.o.b(this.f212112c, gVar.f212112c);
    }

    public int hashCode() {
        return (((this.f212110a.hashCode() * 31) + this.f212111b.hashCode()) * 31) + this.f212112c.hashCode();
    }

    public String toString() {
        return "session:" + this.f212110a + ",productId:" + this.f212111b + ",source:" + this.f212112c;
    }
}
