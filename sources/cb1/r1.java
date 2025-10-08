package cb1;

/* loaded from: classes8.dex */
public final class r1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f21655a;

    /* renamed from: b, reason: collision with root package name */
    public final String f21656b;

    /* renamed from: c, reason: collision with root package name */
    public final String f21657c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f21658d;

    /* renamed from: e, reason: collision with root package name */
    public final int f21659e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f21660f;

    /* renamed from: g, reason: collision with root package name */
    public final di5.a f21661g;

    public r1(String wording, String iconUrl, String darkModeIconUrl, Integer num, int i16, boolean z16, di5.a aVar) {
        kotlin.jvm.internal.o.g(wording, "wording");
        kotlin.jvm.internal.o.g(iconUrl, "iconUrl");
        kotlin.jvm.internal.o.g(darkModeIconUrl, "darkModeIconUrl");
        this.f21655a = wording;
        this.f21656b = iconUrl;
        this.f21657c = darkModeIconUrl;
        this.f21658d = num;
        this.f21659e = i16;
        this.f21660f = z16;
        this.f21661g = aVar;
    }

    public final boolean a() {
        String str = this.f21656b;
        if (str != null) {
            if (str.length() > 0) {
                return true;
            }
        }
        return this.f21658d != null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r1)) {
            return false;
        }
        r1 r1Var = (r1) obj;
        return kotlin.jvm.internal.o.b(this.f21655a, r1Var.f21655a) && kotlin.jvm.internal.o.b(this.f21656b, r1Var.f21656b) && kotlin.jvm.internal.o.b(this.f21657c, r1Var.f21657c) && kotlin.jvm.internal.o.b(this.f21658d, r1Var.f21658d) && this.f21659e == r1Var.f21659e && this.f21660f == r1Var.f21660f && kotlin.jvm.internal.o.b(this.f21661g, r1Var.f21661g);
    }

    public int hashCode() {
        int iHashCode = ((((this.f21655a.hashCode() * 31) + this.f21656b.hashCode()) * 31) + this.f21657c.hashCode()) * 31;
        Integer num = this.f21658d;
        int iHashCode2 = (((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + Integer.hashCode(this.f21659e)) * 31) + Boolean.hashCode(this.f21660f)) * 31;
        di5.a aVar = this.f21661g;
        return iHashCode2 + (aVar != null ? aVar.hashCode() : 0);
    }

    public String toString() {
        return "CapsuleTipsConfig(wording=" + this.f21655a + ", iconUrl=" + this.f21656b + ", darkModeIconUrl=" + this.f21657c + ", iconResourceId=" + this.f21658d + ", type=" + this.f21659e + ", enableClickable=" + this.f21660f + ", onClick=" + this.f21661g + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public r1(String str, String str2, String str3, Integer num, int i16, boolean z16, di5.a aVar, int i17, kotlin.jvm.internal.i iVar) {
        int i18;
        String str4 = (i17 & 2) != 0 ? "" : str2;
        String str5 = (i17 & 4) == 0 ? str3 : "";
        Integer num2 = (i17 & 8) != 0 ? null : num;
        if ((i17 & 16) != 0) {
            z0 z0Var = z0.f21722e;
            i18 = 0;
        } else {
            i18 = i16;
        }
        this(str, str4, str5, num2, i18, (i17 & 32) == 0 ? z16 : false, (i17 & 64) == 0 ? aVar : null);
    }
}
