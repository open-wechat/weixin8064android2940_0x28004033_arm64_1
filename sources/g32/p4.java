package g32;

/* loaded from: classes2.dex */
public final class p4 {

    /* renamed from: a, reason: collision with root package name */
    public final long f235631a;

    /* renamed from: b, reason: collision with root package name */
    public final String f235632b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f235633c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f235634d;

    /* renamed from: e, reason: collision with root package name */
    public final int f235635e;

    /* renamed from: f, reason: collision with root package name */
    public final int f235636f;

    /* renamed from: g, reason: collision with root package name */
    public final String f235637g;

    /* renamed from: h, reason: collision with root package name */
    public final String f235638h;

    public p4(long j16, String objectNonceId, boolean z16, boolean z17, int i16, int i17, String str, String str2) {
        kotlin.jvm.internal.o.g(objectNonceId, "objectNonceId");
        this.f235631a = j16;
        this.f235632b = objectNonceId;
        this.f235633c = z16;
        this.f235634d = z17;
        this.f235635e = i16;
        this.f235636f = i17;
        this.f235637g = str;
        this.f235638h = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p4)) {
            return false;
        }
        p4 p4Var = (p4) obj;
        return this.f235631a == p4Var.f235631a && kotlin.jvm.internal.o.b(this.f235632b, p4Var.f235632b) && this.f235633c == p4Var.f235633c && this.f235634d == p4Var.f235634d && this.f235635e == p4Var.f235635e && this.f235636f == p4Var.f235636f && kotlin.jvm.internal.o.b(this.f235637g, p4Var.f235637g) && kotlin.jvm.internal.o.b(this.f235638h, p4Var.f235638h);
    }

    public int hashCode() {
        int iHashCode = ((((((((((Long.hashCode(this.f235631a) * 31) + this.f235632b.hashCode()) * 31) + Boolean.hashCode(this.f235633c)) * 31) + Boolean.hashCode(this.f235634d)) * 31) + Integer.hashCode(this.f235635e)) * 31) + Integer.hashCode(this.f235636f)) * 31;
        String str = this.f235637g;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f235638h;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "FinderLikeCGIParams(feedId=" + this.f235631a + ", objectNonceId=" + this.f235632b + ", like=" + this.f235633c + ", isPrivate=" + this.f235634d + ", scene=" + this.f235635e + ", source=" + this.f235636f + ", exportID=" + this.f235637g + ", newLifeSearchClickId=" + this.f235638h + ')';
    }
}
