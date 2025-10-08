package bu0;

/* loaded from: classes6.dex */
public final class h0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f17845a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f17846b;

    /* renamed from: c, reason: collision with root package name */
    public final String f17847c;

    /* renamed from: d, reason: collision with root package name */
    public final String f17848d;

    /* renamed from: e, reason: collision with root package name */
    public final int f17849e;

    /* renamed from: f, reason: collision with root package name */
    public final int f17850f;

    /* renamed from: g, reason: collision with root package name */
    public final String f17851g;

    public h0(String urlKey, boolean z16, String brandName, String alias, int i16, int i17, String shareImageWatermarkParams) {
        kotlin.jvm.internal.o.g(urlKey, "urlKey");
        kotlin.jvm.internal.o.g(brandName, "brandName");
        kotlin.jvm.internal.o.g(alias, "alias");
        kotlin.jvm.internal.o.g(shareImageWatermarkParams, "shareImageWatermarkParams");
        this.f17845a = urlKey;
        this.f17846b = z16;
        this.f17847c = brandName;
        this.f17848d = alias;
        this.f17849e = i16;
        this.f17850f = i17;
        this.f17851g = shareImageWatermarkParams;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return kotlin.jvm.internal.o.b(this.f17845a, h0Var.f17845a) && this.f17846b == h0Var.f17846b && kotlin.jvm.internal.o.b(this.f17847c, h0Var.f17847c) && kotlin.jvm.internal.o.b(this.f17848d, h0Var.f17848d) && this.f17849e == h0Var.f17849e && this.f17850f == h0Var.f17850f && kotlin.jvm.internal.o.b(this.f17851g, h0Var.f17851g);
    }

    public int hashCode() {
        return (((((((((((this.f17845a.hashCode() * 31) + Boolean.hashCode(this.f17846b)) * 31) + this.f17847c.hashCode()) * 31) + this.f17848d.hashCode()) * 31) + Integer.hashCode(this.f17849e)) * 31) + Integer.hashCode(this.f17850f)) * 31) + this.f17851g.hashCode();
    }

    public String toString() {
        return "BizMpInfo(urlKey=" + this.f17845a + ", enableWaterMark=" + this.f17846b + ", brandName=" + this.f17847c + ", alias=" + this.f17848d + ", brandServiceType=" + this.f17849e + ", imageWatermarkType=" + this.f17850f + ", shareImageWatermarkParams=" + this.f17851g + ')';
    }
}
