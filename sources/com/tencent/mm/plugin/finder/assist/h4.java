package com.tencent.mm.plugin.finder.assist;

/* loaded from: classes2.dex */
public final class h4 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f96714a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f96715b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f96716c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f96717d;

    /* renamed from: e, reason: collision with root package name */
    public final String f96718e;

    /* renamed from: f, reason: collision with root package name */
    public final String f96719f;

    /* renamed from: g, reason: collision with root package name */
    public final String f96720g;

    /* renamed from: h, reason: collision with root package name */
    public final String f96721h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f96722i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f96723j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f96724k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f96725l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f96726m;

    public h4(boolean z16, boolean z17, boolean z18, boolean z19, String forwardTip, String snsTip, String favTip, String forwardWeWorkTip, boolean z26, boolean z27, boolean z28, boolean z29, boolean z36) {
        kotlin.jvm.internal.o.g(forwardTip, "forwardTip");
        kotlin.jvm.internal.o.g(snsTip, "snsTip");
        kotlin.jvm.internal.o.g(favTip, "favTip");
        kotlin.jvm.internal.o.g(forwardWeWorkTip, "forwardWeWorkTip");
        this.f96714a = z16;
        this.f96715b = z17;
        this.f96716c = z18;
        this.f96717d = z19;
        this.f96718e = forwardTip;
        this.f96719f = snsTip;
        this.f96720g = favTip;
        this.f96721h = forwardWeWorkTip;
        this.f96722i = z26;
        this.f96723j = z27;
        this.f96724k = z28;
        this.f96725l = z29;
        this.f96726m = z36;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h4)) {
            return false;
        }
        h4 h4Var = (h4) obj;
        return this.f96714a == h4Var.f96714a && this.f96715b == h4Var.f96715b && this.f96716c == h4Var.f96716c && this.f96717d == h4Var.f96717d && kotlin.jvm.internal.o.b(this.f96718e, h4Var.f96718e) && kotlin.jvm.internal.o.b(this.f96719f, h4Var.f96719f) && kotlin.jvm.internal.o.b(this.f96720g, h4Var.f96720g) && kotlin.jvm.internal.o.b(this.f96721h, h4Var.f96721h) && this.f96722i == h4Var.f96722i && this.f96723j == h4Var.f96723j && this.f96724k == h4Var.f96724k && this.f96725l == h4Var.f96725l && this.f96726m == h4Var.f96726m;
    }

    public int hashCode() {
        return (((((((((((((((((((((((Boolean.hashCode(this.f96714a) * 31) + Boolean.hashCode(this.f96715b)) * 31) + Boolean.hashCode(this.f96716c)) * 31) + Boolean.hashCode(this.f96717d)) * 31) + this.f96718e.hashCode()) * 31) + this.f96719f.hashCode()) * 31) + this.f96720g.hashCode()) * 31) + this.f96721h.hashCode()) * 31) + Boolean.hashCode(this.f96722i)) * 31) + Boolean.hashCode(this.f96723j)) * 31) + Boolean.hashCode(this.f96724k)) * 31) + Boolean.hashCode(this.f96725l)) * 31) + Boolean.hashCode(this.f96726m);
    }

    public String toString() {
        return "ActionMenuInfo(forwardDisable=" + this.f96714a + ", snsDisable=" + this.f96715b + ", favDisable=" + this.f96716c + ", forwardWeWorkDisable=" + this.f96717d + ", forwardTip=" + this.f96718e + ", snsTip=" + this.f96719f + ", favTip=" + this.f96720g + ", forwardWeWorkTip=" + this.f96721h + ", hideForward=" + this.f96722i + ", hideSns=" + this.f96723j + ", hideGlobalFav=" + this.f96724k + ", hideForwardWeWork=" + this.f96725l + ", disableGlobalFav=" + this.f96726m + ')';
    }
}
