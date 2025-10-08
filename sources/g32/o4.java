package g32;

import wq4.jx0;

/* loaded from: classes2.dex */
public final class o4 {

    /* renamed from: a, reason: collision with root package name */
    public final long f235609a;

    /* renamed from: b, reason: collision with root package name */
    public final String f235610b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f235611c;

    /* renamed from: d, reason: collision with root package name */
    public final int f235612d;

    /* renamed from: e, reason: collision with root package name */
    public final int f235613e;

    /* renamed from: f, reason: collision with root package name */
    public final String f235614f;

    /* renamed from: g, reason: collision with root package name */
    public final jx0 f235615g;

    public o4(long j16, String objectNonceId, boolean z16, int i16, int i17, String str, jx0 newLifeReportInfo) {
        kotlin.jvm.internal.o.g(objectNonceId, "objectNonceId");
        kotlin.jvm.internal.o.g(newLifeReportInfo, "newLifeReportInfo");
        this.f235609a = j16;
        this.f235610b = objectNonceId;
        this.f235611c = z16;
        this.f235612d = i16;
        this.f235613e = i17;
        this.f235614f = str;
        this.f235615g = newLifeReportInfo;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o4)) {
            return false;
        }
        o4 o4Var = (o4) obj;
        return this.f235609a == o4Var.f235609a && kotlin.jvm.internal.o.b(this.f235610b, o4Var.f235610b) && this.f235611c == o4Var.f235611c && this.f235612d == o4Var.f235612d && this.f235613e == o4Var.f235613e && kotlin.jvm.internal.o.b(this.f235614f, o4Var.f235614f) && kotlin.jvm.internal.o.b(this.f235615g, o4Var.f235615g);
    }

    public int hashCode() {
        int iHashCode = ((((((((Long.hashCode(this.f235609a) * 31) + this.f235610b.hashCode()) * 31) + Boolean.hashCode(this.f235611c)) * 31) + Integer.hashCode(this.f235612d)) * 31) + Integer.hashCode(this.f235613e)) * 31;
        String str = this.f235614f;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f235615g.hashCode();
    }

    public String toString() {
        return "FinderFavCGIParams(feedId=" + this.f235609a + ", objectNonceId=" + this.f235610b + ", fav=" + this.f235611c + ", scene=" + this.f235612d + ", source=" + this.f235613e + ", memberProviderUsername=" + this.f235614f + ", newLifeReportInfo=" + this.f235615g + ')';
    }
}
