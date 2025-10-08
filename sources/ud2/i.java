package ud2;

import android.graphics.drawable.Drawable;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes3.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public String f372258a;

    /* renamed from: b, reason: collision with root package name */
    public int f372259b;

    /* renamed from: c, reason: collision with root package name */
    public int f372260c;

    /* renamed from: d, reason: collision with root package name */
    public String f372261d;

    /* renamed from: e, reason: collision with root package name */
    public int f372262e;

    /* renamed from: f, reason: collision with root package name */
    public int f372263f;

    /* renamed from: g, reason: collision with root package name */
    public Drawable f372264g;

    /* renamed from: h, reason: collision with root package name */
    public int f372265h;

    /* renamed from: i, reason: collision with root package name */
    public int f372266i;

    /* renamed from: j, reason: collision with root package name */
    public Drawable f372267j;

    /* renamed from: k, reason: collision with root package name */
    public int f372268k;

    /* renamed from: l, reason: collision with root package name */
    public int f372269l;

    /* renamed from: m, reason: collision with root package name */
    public int f372270m;

    /* renamed from: n, reason: collision with root package name */
    public int f372271n;

    /* renamed from: o, reason: collision with root package name */
    public int f372272o;

    /* renamed from: p, reason: collision with root package name */
    public int f372273p;

    /* renamed from: q, reason: collision with root package name */
    public int f372274q;

    /* renamed from: r, reason: collision with root package name */
    public int f372275r;

    /* renamed from: s, reason: collision with root package name */
    public int f372276s;

    /* renamed from: t, reason: collision with root package name */
    public final int f372277t;

    public i(String str, int i16, int i17, String str2, int i18, int i19, Drawable drawable, int i26, int i27, Drawable drawable2, int i28, int i29, int i36, int i37, int i38, int i39, int i46, int i47, int i48, int i49, kotlin.jvm.internal.i iVar) {
        String level = (i49 & 1) != 0 ? "" : str;
        int color = (i49 & 2) != 0 ? a3.f181960a.getResources().getColor(R.color.f35393an) : i16;
        int iD = (i49 & 4) != 0 ? c1.f372194a.d() : i17;
        String fansName = (i49 & 8) == 0 ? str2 : "";
        int color2 = (i49 & 16) != 0 ? a3.f181960a.getResources().getColor(R.color.f35393an) : i18;
        int iD2 = (i49 & 32) != 0 ? c1.f372194a.d() : i19;
        Drawable drawable3 = (i49 & 64) != 0 ? null : drawable;
        int iG = (i49 & 128) != 0 ? c1.f372194a.g() : i26;
        int iG2 = (i49 & 256) != 0 ? c1.f372194a.g() : i27;
        Drawable drawable4 = (i49 & 512) == 0 ? drawable2 : null;
        int iH = (i49 & 1024) != 0 ? c1.f372194a.h() : i28;
        int iG3 = (i49 & 2048) != 0 ? c1.f372194a.g() : i29;
        int color3 = (i49 & 4096) != 0 ? a3.f181960a.getResources().getColor(R.color.BW_100_Alpha_0_3) : i36;
        int iF = (i49 & 8192) != 0 ? c1.f372194a.f() : i37;
        int iJ = (i49 & 16384) != 0 ? c1.f372194a.j() : i38;
        int iJ2 = (i49 & 32768) != 0 ? c1.f372194a.j() : i39;
        int i56 = (i49 & 65536) != 0 ? 0 : i46;
        int i57 = (i49 & 131072) != 0 ? 1 : i47;
        int i58 = (i49 & 262144) != 0 ? 0 : i48;
        kotlin.jvm.internal.o.g(level, "level");
        kotlin.jvm.internal.o.g(fansName, "fansName");
        this.f372258a = level;
        this.f372259b = color;
        this.f372260c = iD;
        this.f372261d = fansName;
        this.f372262e = color2;
        this.f372263f = iD2;
        this.f372264g = drawable3;
        this.f372265h = iG;
        this.f372266i = iG2;
        this.f372267j = drawable4;
        this.f372268k = iH;
        this.f372269l = iG3;
        this.f372270m = color3;
        this.f372271n = iF;
        this.f372272o = iJ;
        this.f372273p = iJ2;
        this.f372274q = i56;
        this.f372275r = i57;
        this.f372276s = i58;
        this.f372277t = a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.f36464bn);
    }

    public final int a() {
        Drawable drawable = this.f372264g;
        int i16 = this.f372277t;
        int i17 = drawable == null ? i16 : this.f372265h;
        if (this.f372267j != null) {
            i16 = this.f372268k / 2;
        }
        return (int) (i17 + this.f372276s + this.f372275r + c1.f372194a.o(this.f372261d, this.f372263f) + i16);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return kotlin.jvm.internal.o.b(this.f372258a, iVar.f372258a) && this.f372259b == iVar.f372259b && this.f372260c == iVar.f372260c && kotlin.jvm.internal.o.b(this.f372261d, iVar.f372261d) && this.f372262e == iVar.f372262e && this.f372263f == iVar.f372263f && kotlin.jvm.internal.o.b(this.f372264g, iVar.f372264g) && this.f372265h == iVar.f372265h && this.f372266i == iVar.f372266i && kotlin.jvm.internal.o.b(this.f372267j, iVar.f372267j) && this.f372268k == iVar.f372268k && this.f372269l == iVar.f372269l && this.f372270m == iVar.f372270m && this.f372271n == iVar.f372271n && this.f372272o == iVar.f372272o && this.f372273p == iVar.f372273p && this.f372274q == iVar.f372274q && this.f372275r == iVar.f372275r && this.f372276s == iVar.f372276s;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.f372258a.hashCode() * 31) + Integer.hashCode(this.f372259b)) * 31) + Integer.hashCode(this.f372260c)) * 31) + this.f372261d.hashCode()) * 31) + Integer.hashCode(this.f372262e)) * 31) + Integer.hashCode(this.f372263f)) * 31;
        Drawable drawable = this.f372264g;
        int iHashCode2 = (((((iHashCode + (drawable == null ? 0 : drawable.hashCode())) * 31) + Integer.hashCode(this.f372265h)) * 31) + Integer.hashCode(this.f372266i)) * 31;
        Drawable drawable2 = this.f372267j;
        return ((((((((((((((((((iHashCode2 + (drawable2 != null ? drawable2.hashCode() : 0)) * 31) + Integer.hashCode(this.f372268k)) * 31) + Integer.hashCode(this.f372269l)) * 31) + Integer.hashCode(this.f372270m)) * 31) + Integer.hashCode(this.f372271n)) * 31) + Integer.hashCode(this.f372272o)) * 31) + Integer.hashCode(this.f372273p)) * 31) + Integer.hashCode(this.f372274q)) * 31) + Integer.hashCode(this.f372275r)) * 31) + Integer.hashCode(this.f372276s);
    }

    public String toString() {
        return "FinderLiveFansSpanParams(level=" + this.f372258a + ", levelColor=" + this.f372259b + ", levelSize=" + this.f372260c + ", fansName=" + this.f372261d + ", fansNameColor=" + this.f372262e + ", fansNameSize=" + this.f372263f + ", leftIcon=" + this.f372264g + ", leftIconWidth=" + this.f372265h + ", leftIconHeight=" + this.f372266i + ", rightIcon=" + this.f372267j + ", rightIconWidth=" + this.f372268k + ", rightIconHeight=" + this.f372269l + ", bgColor=" + this.f372270m + ", bgHeight=" + this.f372271n + ", leftMargin=" + this.f372272o + ", rightMargin=" + this.f372273p + ", bgDrawable=" + this.f372274q + ", nameLeftMargin=" + this.f372275r + ", leftIconMargin=" + this.f372276s + ')';
    }
}
