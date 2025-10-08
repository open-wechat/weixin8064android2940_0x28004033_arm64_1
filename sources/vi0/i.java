package vi0;

/* loaded from: classes9.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final String f382003a;

    /* renamed from: b, reason: collision with root package name */
    public final String f382004b;

    /* renamed from: c, reason: collision with root package name */
    public final int f382005c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f382006d;

    /* renamed from: e, reason: collision with root package name */
    public final int f382007e;

    /* renamed from: f, reason: collision with root package name */
    public final String f382008f;

    /* renamed from: g, reason: collision with root package name */
    public final String f382009g;

    /* renamed from: h, reason: collision with root package name */
    public final String f382010h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f382011i;

    /* renamed from: j, reason: collision with root package name */
    public final int f382012j;

    /* renamed from: k, reason: collision with root package name */
    public final int f382013k;

    /* renamed from: l, reason: collision with root package name */
    public final int f382014l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f382015m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f382016n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f382017o;

    /* renamed from: p, reason: collision with root package name */
    public final String f382018p;

    /* renamed from: q, reason: collision with root package name */
    public final String f382019q;

    /* renamed from: r, reason: collision with root package name */
    public final String f382020r;

    public i(String id6, String displayName, int i16, boolean z16, int i17, String badgeId, String optionGroup, String driver, boolean z17, int i18, int i19, int i26, boolean z18, boolean z19, boolean z26, String positiveResourcePath, String negativeResourcePath, String iconPath) {
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(displayName, "displayName");
        kotlin.jvm.internal.o.g(badgeId, "badgeId");
        kotlin.jvm.internal.o.g(optionGroup, "optionGroup");
        kotlin.jvm.internal.o.g(driver, "driver");
        kotlin.jvm.internal.o.g(positiveResourcePath, "positiveResourcePath");
        kotlin.jvm.internal.o.g(negativeResourcePath, "negativeResourcePath");
        kotlin.jvm.internal.o.g(iconPath, "iconPath");
        this.f382003a = id6;
        this.f382004b = displayName;
        this.f382005c = i16;
        this.f382006d = z16;
        this.f382007e = i17;
        this.f382008f = badgeId;
        this.f382009g = optionGroup;
        this.f382010h = driver;
        this.f382011i = z17;
        this.f382012j = i18;
        this.f382013k = i19;
        this.f382014l = i26;
        this.f382015m = z18;
        this.f382016n = z19;
        this.f382017o = z26;
        this.f382018p = positiveResourcePath;
        this.f382019q = negativeResourcePath;
        this.f382020r = iconPath;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return kotlin.jvm.internal.o.b(this.f382003a, iVar.f382003a) && kotlin.jvm.internal.o.b(this.f382004b, iVar.f382004b) && this.f382005c == iVar.f382005c && this.f382006d == iVar.f382006d && this.f382007e == iVar.f382007e && kotlin.jvm.internal.o.b(this.f382008f, iVar.f382008f) && kotlin.jvm.internal.o.b(this.f382009g, iVar.f382009g) && kotlin.jvm.internal.o.b(this.f382010h, iVar.f382010h) && this.f382011i == iVar.f382011i && this.f382012j == iVar.f382012j && this.f382013k == iVar.f382013k && this.f382014l == iVar.f382014l && this.f382015m == iVar.f382015m && this.f382016n == iVar.f382016n && this.f382017o == iVar.f382017o && kotlin.jvm.internal.o.b(this.f382018p, iVar.f382018p) && kotlin.jvm.internal.o.b(this.f382019q, iVar.f382019q) && kotlin.jvm.internal.o.b(this.f382020r, iVar.f382020r);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((this.f382003a.hashCode() * 31) + this.f382004b.hashCode()) * 31) + Integer.hashCode(this.f382005c)) * 31) + Boolean.hashCode(this.f382006d)) * 31) + Integer.hashCode(this.f382007e)) * 31) + this.f382008f.hashCode()) * 31) + this.f382009g.hashCode()) * 31) + this.f382010h.hashCode()) * 31) + Boolean.hashCode(this.f382011i)) * 31) + Integer.hashCode(this.f382012j)) * 31) + Integer.hashCode(this.f382013k)) * 31) + Integer.hashCode(this.f382014l)) * 31) + Boolean.hashCode(this.f382015m)) * 31) + Boolean.hashCode(this.f382016n)) * 31) + Boolean.hashCode(this.f382017o)) * 31) + this.f382018p.hashCode()) * 31) + this.f382019q.hashCode()) * 31) + this.f382020r.hashCode();
    }

    public String toString() {
        return "BeautyOption(id=" + this.f382003a + ", displayName=" + this.f382004b + ", uiBackgroundColor=" + this.f382005c + ", applyBlurring=" + this.f382006d + ", order=" + this.f382007e + ", badgeId=" + this.f382008f + ", optionGroup=" + this.f382009g + ", driver=" + this.f382010h + ", lowPerformanceRequirements=" + this.f382011i + ", minimum=" + this.f382012j + ", maximum=" + this.f382013k + ", defaultValue=" + this.f382014l + ", reverseValueDisplay=" + this.f382015m + ", applyAbsoluteValue=" + this.f382016n + ", useOpaqueResources=" + this.f382017o + ", positiveResourcePath=" + this.f382018p + ", negativeResourcePath=" + this.f382019q + ", iconPath=" + this.f382020r + ')';
    }
}
