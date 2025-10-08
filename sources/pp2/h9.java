package pp2;

import wq4.kr2;
import wq4.m70;

/* loaded from: classes9.dex */
public final class h9 {

    /* renamed from: a */
    public final m70 f329471a;

    /* renamed from: b */
    public final int f329472b;

    /* renamed from: c */
    public final boolean f329473c;

    /* renamed from: d */
    public final CharSequence f329474d;

    /* renamed from: e */
    public final int f329475e;

    /* renamed from: f */
    public com.tencent.mm.plugin.finder.extension.reddot.ra f329476f;

    /* renamed from: g */
    public kr2 f329477g;

    /* renamed from: h */
    public int f329478h;

    /* renamed from: i */
    public int f329479i;

    /* renamed from: j */
    public String f329480j;

    public h9() {
        this(null, 0, false, null, 0, null, null, 127, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h9)) {
            return false;
        }
        h9 h9Var = (h9) obj;
        return this.f329471a == h9Var.f329471a && this.f329472b == h9Var.f329472b && this.f329473c == h9Var.f329473c && kotlin.jvm.internal.o.b(this.f329474d, h9Var.f329474d) && this.f329475e == h9Var.f329475e && kotlin.jvm.internal.o.b(this.f329476f, h9Var.f329476f) && kotlin.jvm.internal.o.b(this.f329477g, h9Var.f329477g);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.f329471a.hashCode() * 31) + Integer.hashCode(this.f329472b)) * 31) + Boolean.hashCode(this.f329473c)) * 31) + this.f329474d.hashCode()) * 31) + Integer.hashCode(this.f329475e)) * 31;
        com.tencent.mm.plugin.finder.extension.reddot.ra raVar = this.f329476f;
        int iHashCode2 = (iHashCode + (raVar == null ? 0 : raVar.hashCode())) * 31;
        kr2 kr2Var = this.f329477g;
        return iHashCode2 + (kr2Var != null ? kr2Var.hashCode() : 0);
    }

    public String toString() {
        return "DslRenderInfo(dslRenderState=" + this.f329471a + ", friendRemarkFlag=" + this.f329472b + ", hasInit=" + this.f329473c + ", showTitle=" + ((Object) this.f329474d) + ", showLines=" + this.f329475e + ", renderCtrlInfo=" + this.f329476f + ", renderShowInfo=" + this.f329477g + ')';
    }

    public h9(m70 dslRenderState, int i16, boolean z16, CharSequence showTitle, int i17, com.tencent.mm.plugin.finder.extension.reddot.ra raVar, kr2 kr2Var) {
        kotlin.jvm.internal.o.g(dslRenderState, "dslRenderState");
        kotlin.jvm.internal.o.g(showTitle, "showTitle");
        this.f329471a = dslRenderState;
        this.f329472b = i16;
        this.f329473c = z16;
        this.f329474d = showTitle;
        this.f329475e = i17;
        this.f329476f = raVar;
        this.f329477g = kr2Var;
    }

    public /* synthetic */ h9(m70 m70Var, int i16, boolean z16, String str, int i17, com.tencent.mm.plugin.finder.extension.reddot.ra raVar, kr2 kr2Var, int i18, kotlin.jvm.internal.i iVar) {
        this((i18 & 1) != 0 ? m70.ORIGINAL_CONTENT : m70Var, (i18 & 2) != 0 ? 0 : i16, (i18 & 4) != 0 ? false : z16, (i18 & 8) != 0 ? "" : str, (i18 & 16) == 0 ? i17 : 0, (i18 & 32) != 0 ? null : raVar, (i18 & 64) != 0 ? null : kr2Var);
    }
}
