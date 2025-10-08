package ud2;

import android.graphics.drawable.Drawable;

/* loaded from: classes3.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public int f372315a;

    /* renamed from: b, reason: collision with root package name */
    public int f372316b;

    /* renamed from: c, reason: collision with root package name */
    public int f372317c;

    /* renamed from: d, reason: collision with root package name */
    public int f372318d;

    /* renamed from: e, reason: collision with root package name */
    public int f372319e;

    /* renamed from: f, reason: collision with root package name */
    public int f372320f;

    /* renamed from: g, reason: collision with root package name */
    public int f372321g;

    /* renamed from: h, reason: collision with root package name */
    public int f372322h;

    /* renamed from: i, reason: collision with root package name */
    public int f372323i;

    /* renamed from: j, reason: collision with root package name */
    public CharSequence f372324j;

    /* renamed from: k, reason: collision with root package name */
    public int f372325k;

    /* renamed from: l, reason: collision with root package name */
    public int f372326l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f372327m;

    /* renamed from: n, reason: collision with root package name */
    public Drawable f372328n;

    /* renamed from: o, reason: collision with root package name */
    public int f372329o;

    /* renamed from: p, reason: collision with root package name */
    public int f372330p;

    /* renamed from: q, reason: collision with root package name */
    public int f372331q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f372332r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f372333s;

    /* renamed from: t, reason: collision with root package name */
    public int f372334t;

    public o(int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29, int i36, CharSequence charSequence, int i37, int i38, boolean z16, Drawable drawable, int i39, int i46, int i47, boolean z17, boolean z18, int i48, kotlin.jvm.internal.i iVar) {
        int iIntValue;
        int iIntValue2;
        int i49 = (i48 & 1) != 0 ? 0 : i16;
        int iJ = (i48 & 2) != 0 ? c1.f372194a.j() : i17;
        int iJ2 = (i48 & 4) != 0 ? c1.f372194a.j() : i18;
        int iIntValue3 = (i48 & 8) != 0 ? ((Number) ((oh5.n) c1.f372197d).getValue()).intValue() : i19;
        int i56 = (i48 & 16) != 0 ? c1.f372194a.i() : i26;
        int i57 = (i48 & 32) != 0 ? 0 : i27;
        int i58 = (i48 & 64) != 0 ? 0 : i28;
        int iF = (i48 & 128) != 0 ? c1.f372194a.f() : i29;
        int iH = (i48 & 256) != 0 ? c1.f372194a.h() : i36;
        CharSequence text = (i48 & 512) != 0 ? "" : charSequence;
        int i59 = (i48 & 1024) != 0 ? 0 : i37;
        int iD = (i48 & 2048) != 0 ? c1.f372194a.d() : i38;
        boolean z19 = (i48 & 4096) != 0 ? false : z16;
        Drawable drawable2 = (i48 & 8192) != 0 ? null : drawable;
        if ((i48 & 16384) != 0) {
            c1 c1Var = c1.f372194a;
            iIntValue = ((Number) ((oh5.n) c1.f372210q).getValue()).intValue();
        } else {
            iIntValue = i39;
        }
        if ((i48 & 32768) != 0) {
            c1 c1Var2 = c1.f372194a;
            iIntValue2 = ((Number) ((oh5.n) c1.f372210q).getValue()).intValue();
        } else {
            iIntValue2 = i46;
        }
        int i66 = (i48 & 65536) != 0 ? 0 : i47;
        boolean z26 = (i48 & 131072) != 0 ? true : z17;
        boolean z27 = (i48 & 262144) != 0 ? true : z18;
        kotlin.jvm.internal.o.g(text, "text");
        this.f372315a = i49;
        this.f372316b = iJ;
        this.f372317c = iJ2;
        this.f372318d = iIntValue3;
        this.f372319e = i56;
        this.f372320f = i57;
        this.f372321g = i58;
        this.f372322h = iF;
        this.f372323i = iH;
        this.f372324j = text;
        this.f372325k = i59;
        this.f372326l = iD;
        this.f372327m = z19;
        this.f372328n = drawable2;
        this.f372329o = iIntValue;
        this.f372330p = iIntValue2;
        this.f372331q = i66;
        this.f372332r = z26;
        this.f372333s = z27;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f372315a == oVar.f372315a && this.f372316b == oVar.f372316b && this.f372317c == oVar.f372317c && this.f372318d == oVar.f372318d && this.f372319e == oVar.f372319e && this.f372320f == oVar.f372320f && this.f372321g == oVar.f372321g && this.f372322h == oVar.f372322h && this.f372323i == oVar.f372323i && kotlin.jvm.internal.o.b(this.f372324j, oVar.f372324j) && this.f372325k == oVar.f372325k && this.f372326l == oVar.f372326l && this.f372327m == oVar.f372327m && kotlin.jvm.internal.o.b(this.f372328n, oVar.f372328n) && this.f372329o == oVar.f372329o && this.f372330p == oVar.f372330p && this.f372331q == oVar.f372331q && this.f372332r == oVar.f372332r && this.f372333s == oVar.f372333s;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((Integer.hashCode(this.f372315a) * 31) + Integer.hashCode(this.f372316b)) * 31) + Integer.hashCode(this.f372317c)) * 31) + Integer.hashCode(this.f372318d)) * 31) + Integer.hashCode(this.f372319e)) * 31) + Integer.hashCode(this.f372320f)) * 31) + Integer.hashCode(this.f372321g)) * 31) + Integer.hashCode(this.f372322h)) * 31) + Integer.hashCode(this.f372323i)) * 31) + this.f372324j.hashCode()) * 31) + Integer.hashCode(this.f372325k)) * 31) + Integer.hashCode(this.f372326l)) * 31) + Boolean.hashCode(this.f372327m)) * 31;
        Drawable drawable = this.f372328n;
        return ((((((((((iHashCode + (drawable == null ? 0 : drawable.hashCode())) * 31) + Integer.hashCode(this.f372329o)) * 31) + Integer.hashCode(this.f372330p)) * 31) + Integer.hashCode(this.f372331q)) * 31) + Boolean.hashCode(this.f372332r)) * 31) + Boolean.hashCode(this.f372333s);
    }

    public String toString() {
        return "FinderLiveImageSpanParams(leftMargin=" + this.f372315a + ", rightMargin=" + this.f372316b + ", leftPading=" + this.f372317c + ", rightPading=" + this.f372318d + ", itemPading=" + this.f372319e + ", bgColor=" + this.f372320f + ", bgDrawableId=" + this.f372321g + ", bgHeight=" + this.f372322h + ", bgRadius=" + this.f372323i + ", text=" + ((Object) this.f372324j) + ", textColor=" + this.f372325k + ", textSize=" + this.f372326l + ", textBold=" + this.f372327m + ", leftIcon=" + this.f372328n + ", leftIconWidth=" + this.f372329o + ", leftIconHeight=" + this.f372330p + ", leftIconColor=" + this.f372331q + ", drawBg=" + this.f372332r + ", leftIconColorFilling=" + this.f372333s + ')';
    }
}
