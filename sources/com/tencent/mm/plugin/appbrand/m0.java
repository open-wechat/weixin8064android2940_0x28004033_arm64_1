package com.tencent.mm.plugin.appbrand;

/* loaded from: classes9.dex */
public final class m0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f80776a;

    /* renamed from: b, reason: collision with root package name */
    public final String f80777b;

    /* renamed from: c, reason: collision with root package name */
    public final int f80778c;

    /* renamed from: d, reason: collision with root package name */
    public final int f80779d;

    /* renamed from: e, reason: collision with root package name */
    public final CharSequence f80780e;

    /* renamed from: f, reason: collision with root package name */
    public final CharSequence f80781f;

    /* renamed from: g, reason: collision with root package name */
    public final CharSequence f80782g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f80783h;

    /* renamed from: i, reason: collision with root package name */
    public final com.tencent.mm.ui.widget.dialog.l3 f80784i;

    public m0(String title, String pagFileName, int i16, int i17, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, boolean z16, com.tencent.mm.ui.widget.dialog.l3 l3Var) {
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(pagFileName, "pagFileName");
        this.f80776a = title;
        this.f80777b = pagFileName;
        this.f80778c = i16;
        this.f80779d = i17;
        this.f80780e = charSequence;
        this.f80781f = charSequence2;
        this.f80782g = charSequence3;
        this.f80783h = z16;
        this.f80784i = l3Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) obj;
        return kotlin.jvm.internal.o.b(this.f80776a, m0Var.f80776a) && kotlin.jvm.internal.o.b(this.f80777b, m0Var.f80777b) && this.f80778c == m0Var.f80778c && this.f80779d == m0Var.f80779d && kotlin.jvm.internal.o.b(this.f80780e, m0Var.f80780e) && kotlin.jvm.internal.o.b(this.f80781f, m0Var.f80781f) && kotlin.jvm.internal.o.b(this.f80782g, m0Var.f80782g) && this.f80783h == m0Var.f80783h && kotlin.jvm.internal.o.b(this.f80784i, m0Var.f80784i);
    }

    public int hashCode() {
        int iHashCode = ((((((this.f80776a.hashCode() * 31) + this.f80777b.hashCode()) * 31) + Integer.hashCode(this.f80778c)) * 31) + Integer.hashCode(this.f80779d)) * 31;
        CharSequence charSequence = this.f80780e;
        int iHashCode2 = (iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        CharSequence charSequence2 = this.f80781f;
        int iHashCode3 = (iHashCode2 + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
        CharSequence charSequence3 = this.f80782g;
        int iHashCode4 = (((iHashCode3 + (charSequence3 == null ? 0 : charSequence3.hashCode())) * 31) + Boolean.hashCode(this.f80783h)) * 31;
        com.tencent.mm.ui.widget.dialog.l3 l3Var = this.f80784i;
        return iHashCode4 + (l3Var != null ? l3Var.hashCode() : 0);
    }

    public String toString() {
        return "GuideInfo(title=" + this.f80776a + ", pagFileName=" + this.f80777b + ", repeatCount=" + this.f80778c + ", btnType=" + this.f80779d + ", singleBtnText=" + ((Object) this.f80780e) + ", leftBtnText=" + ((Object) this.f80781f) + ", rightBtnText=" + ((Object) this.f80782g) + ", cancelable=" + this.f80783h + ", rightBtnCallBack=" + this.f80784i + ')';
    }
}
