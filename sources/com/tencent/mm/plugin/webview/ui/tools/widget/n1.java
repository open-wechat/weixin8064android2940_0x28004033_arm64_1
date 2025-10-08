package com.tencent.mm.plugin.webview.ui.tools.widget;

/* loaded from: classes6.dex */
public final class n1 {

    /* renamed from: a, reason: collision with root package name */
    public float f177254a;

    /* renamed from: b, reason: collision with root package name */
    public float f177255b;

    /* renamed from: c, reason: collision with root package name */
    public String f177256c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f177257d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f177258e;

    /* renamed from: f, reason: collision with root package name */
    public int f177259f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f177260g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f177261h;

    /* renamed from: i, reason: collision with root package name */
    public int f177262i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f177263j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f177264k;

    /* renamed from: l, reason: collision with root package name */
    public final int f177265l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f177266m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f177267n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f177268o;

    /* renamed from: p, reason: collision with root package name */
    public String f177269p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f177270q;

    /* renamed from: r, reason: collision with root package name */
    public int f177271r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f177272s;

    /* renamed from: t, reason: collision with root package name */
    public int f177273t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f177274u;

    public n1() {
        this(0.0f, 0.0f, null, false, false, 0, false, false, 0, false, false, 0, false, false, false, null, false, 0, false, 0, false, 2097151, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n1)) {
            return false;
        }
        n1 n1Var = (n1) obj;
        return Float.compare(this.f177254a, n1Var.f177254a) == 0 && Float.compare(this.f177255b, n1Var.f177255b) == 0 && kotlin.jvm.internal.o.b(this.f177256c, n1Var.f177256c) && this.f177257d == n1Var.f177257d && this.f177258e == n1Var.f177258e && this.f177259f == n1Var.f177259f && this.f177260g == n1Var.f177260g && this.f177261h == n1Var.f177261h && this.f177262i == n1Var.f177262i && this.f177263j == n1Var.f177263j && this.f177264k == n1Var.f177264k && this.f177265l == n1Var.f177265l && this.f177266m == n1Var.f177266m && this.f177267n == n1Var.f177267n && this.f177268o == n1Var.f177268o && kotlin.jvm.internal.o.b(this.f177269p, n1Var.f177269p) && this.f177270q == n1Var.f177270q && this.f177271r == n1Var.f177271r && this.f177272s == n1Var.f177272s && this.f177273t == n1Var.f177273t && this.f177274u == n1Var.f177274u;
    }

    public int hashCode() {
        int iHashCode = ((Float.hashCode(this.f177254a) * 31) + Float.hashCode(this.f177255b)) * 31;
        String str = this.f177256c;
        int iHashCode2 = (((((((((((((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.f177257d)) * 31) + Boolean.hashCode(this.f177258e)) * 31) + Integer.hashCode(this.f177259f)) * 31) + Boolean.hashCode(this.f177260g)) * 31) + Boolean.hashCode(this.f177261h)) * 31) + Integer.hashCode(this.f177262i)) * 31) + Boolean.hashCode(this.f177263j)) * 31) + Boolean.hashCode(this.f177264k)) * 31) + Integer.hashCode(this.f177265l)) * 31) + Boolean.hashCode(this.f177266m)) * 31) + Boolean.hashCode(this.f177267n)) * 31) + Boolean.hashCode(this.f177268o)) * 31;
        String str2 = this.f177269p;
        return ((((((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.f177270q)) * 31) + Integer.hashCode(this.f177271r)) * 31) + Boolean.hashCode(this.f177272s)) * 31) + Integer.hashCode(this.f177273t)) * 31) + Boolean.hashCode(this.f177274u);
    }

    public String toString() {
        return "HalfScreenWebViewOption(heightPercent=" + this.f177254a + ", maxWidthPercent=" + this.f177255b + ", extData=" + this.f177256c + ", reuseWebView=" + this.f177257d + ", showMenu=" + this.f177258e + ", backMode=" + this.f177259f + ", addDragLine=" + this.f177260g + ", immersiveUIStyle=" + this.f177261h + ", openType=" + this.f177262i + ", showBgMask=" + this.f177263j + ", closeWhenClickEmptyArea=" + this.f177264k + ", getA8KeyScene=" + this.f177265l + ", readMode=" + this.f177266m + ", showRefreshIcon=" + this.f177267n + ", showTitle=" + this.f177268o + ", hexBackgroundColor=" + this.f177269p + ", forcePortrait=" + this.f177270q + ", contentLayoutPosition=" + this.f177271r + ", windowFullScreen=" + this.f177272s + ", arrowBgMode=" + this.f177273t + ", isSupportHorizontalDrag=" + this.f177274u + ')';
    }

    public n1(float f16, float f17, String str, boolean z16, boolean z17, int i16, boolean z18, boolean z19, int i17, boolean z26, boolean z27, int i18, boolean z28, boolean z29, boolean z36, String str2, boolean z37, int i19, boolean z38, int i26, boolean z39, int i27, kotlin.jvm.internal.i iVar) {
        float f18 = (i27 & 1) != 0 ? 0.75f : f16;
        float f19 = (i27 & 2) != 0 ? 0.0f : f17;
        String str3 = (i27 & 4) != 0 ? null : str;
        boolean z46 = (i27 & 8) != 0 ? true : z16;
        boolean z47 = (i27 & 16) != 0 ? true : z17;
        int i28 = (i27 & 32) != 0 ? 0 : i16;
        boolean z48 = (i27 & 64) != 0 ? false : z18;
        boolean z49 = (i27 & 128) != 0 ? false : z19;
        int i29 = (i27 & 256) != 0 ? 0 : i17;
        boolean z56 = (i27 & 512) != 0 ? true : z26;
        boolean z57 = (i27 & 1024) != 0 ? true : z27;
        int i36 = (i27 & 2048) != 0 ? 80 : i18;
        boolean z58 = (i27 & 4096) != 0 ? false : z28;
        boolean z59 = (i27 & 8192) != 0 ? false : z29;
        boolean z66 = (i27 & 16384) != 0 ? true : z36;
        String str4 = (i27 & 32768) != 0 ? "" : str2;
        boolean z67 = (i27 & 65536) != 0 ? false : z37;
        int i37 = (i27 & 131072) != 0 ? 0 : i19;
        boolean z68 = (i27 & 262144) != 0 ? false : z38;
        int i38 = (i27 & 524288) != 0 ? 0 : i26;
        boolean z69 = (i27 & 1048576) != 0 ? false : z39;
        this.f177254a = f18;
        this.f177255b = f19;
        this.f177256c = str3;
        this.f177257d = z46;
        this.f177258e = z47;
        this.f177259f = i28;
        this.f177260g = z48;
        this.f177261h = z49;
        this.f177262i = i29;
        this.f177263j = z56;
        this.f177264k = z57;
        this.f177265l = i36;
        this.f177266m = z58;
        this.f177267n = z59;
        this.f177268o = z66;
        this.f177269p = str4;
        this.f177270q = z67;
        this.f177271r = i37;
        this.f177272s = z68;
        this.f177273t = i38;
        this.f177274u = z69;
    }
}
