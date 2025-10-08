package ud2;

import android.graphics.Bitmap;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class h1 {

    /* renamed from: a, reason: collision with root package name */
    public CharSequence f372239a;

    /* renamed from: b, reason: collision with root package name */
    public CharSequence f372240b;

    /* renamed from: c, reason: collision with root package name */
    public int f372241c;

    /* renamed from: d, reason: collision with root package name */
    public int f372242d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f372243e;

    /* renamed from: f, reason: collision with root package name */
    public int f372244f;

    /* renamed from: g, reason: collision with root package name */
    public int f372245g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f372246h;

    /* renamed from: i, reason: collision with root package name */
    public int f372247i;

    /* renamed from: j, reason: collision with root package name */
    public int f372248j;

    /* renamed from: k, reason: collision with root package name */
    public int f372249k;

    /* renamed from: l, reason: collision with root package name */
    public int f372250l;

    /* renamed from: m, reason: collision with root package name */
    public int f372251m;

    /* renamed from: n, reason: collision with root package name */
    public int f372252n;

    /* renamed from: o, reason: collision with root package name */
    public float f372253o;

    /* renamed from: p, reason: collision with root package name */
    public Bitmap f372254p;

    /* renamed from: q, reason: collision with root package name */
    public int[] f372255q;

    /* renamed from: r, reason: collision with root package name */
    public int f372256r;

    /* renamed from: s, reason: collision with root package name */
    public int f372257s;

    public h1(CharSequence charSequence, CharSequence charSequence2, int i16, int i17, boolean z16, int i18, int i19, boolean z17, int i26, int i27, int i28, int i29, int i36, int i37, float f16, Bitmap bitmap, int[] iArr, int i38, kotlin.jvm.internal.i iVar) {
        int iIntValue;
        int iIntValue2;
        CharSequence textContent = (i38 & 1) != 0 ? "" : charSequence;
        CharSequence number = (i38 & 2) == 0 ? charSequence2 : "";
        int color = (i38 & 4) != 0 ? a3.f181960a.getResources().getColor(R.color.f36366ab0) : i16;
        int iD = (i38 & 8) != 0 ? c1.f372194a.d() : i17;
        boolean z18 = (i38 & 16) != 0 ? false : z16;
        int i39 = (i38 & 32) != 0 ? 0 : i18;
        int i46 = (i38 & 64) != 0 ? 255 : i19;
        boolean z19 = (i38 & 128) != 0 ? false : z17;
        int iJ = (i38 & 256) != 0 ? c1.f372194a.j() : i26;
        if ((i38 & 512) != 0) {
            c1 c1Var = c1.f372194a;
            iIntValue = ((Number) ((oh5.n) c1.f372196c).getValue()).intValue();
        } else {
            iIntValue = i27;
        }
        if ((i38 & 1024) != 0) {
            c1 c1Var2 = c1.f372194a;
            iIntValue2 = ((Number) ((oh5.n) c1.f372196c).getValue()).intValue();
        } else {
            iIntValue2 = i28;
        }
        int i47 = (i38 & 2048) != 0 ? 0 : i29;
        int i48 = (i38 & 4096) == 0 ? i36 : 0;
        int iF = (i38 & 8192) != 0 ? c1.f372194a.f() : i37;
        float f17 = (i38 & 16384) != 0 ? 0.0f : f16;
        Bitmap bitmap2 = (i38 & 32768) != 0 ? null : bitmap;
        int[] iArr2 = (i38 & 65536) != 0 ? null : iArr;
        kotlin.jvm.internal.o.g(textContent, "textContent");
        kotlin.jvm.internal.o.g(number, "number");
        this.f372239a = textContent;
        this.f372240b = number;
        this.f372241c = color;
        this.f372242d = iD;
        this.f372243e = z18;
        this.f372244f = i39;
        this.f372245g = i46;
        this.f372246h = z19;
        this.f372247i = iJ;
        this.f372248j = iIntValue;
        this.f372249k = iIntValue2;
        this.f372250l = i47;
        this.f372251m = i48;
        this.f372252n = iF;
        this.f372253o = f17;
        this.f372254p = bitmap2;
        this.f372255q = iArr2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h1)) {
            return false;
        }
        h1 h1Var = (h1) obj;
        return kotlin.jvm.internal.o.b(this.f372239a, h1Var.f372239a) && kotlin.jvm.internal.o.b(this.f372240b, h1Var.f372240b) && this.f372241c == h1Var.f372241c && this.f372242d == h1Var.f372242d && this.f372243e == h1Var.f372243e && this.f372244f == h1Var.f372244f && this.f372245g == h1Var.f372245g && this.f372246h == h1Var.f372246h && this.f372247i == h1Var.f372247i && this.f372248j == h1Var.f372248j && this.f372249k == h1Var.f372249k && this.f372250l == h1Var.f372250l && this.f372251m == h1Var.f372251m && this.f372252n == h1Var.f372252n && Float.compare(this.f372253o, h1Var.f372253o) == 0 && kotlin.jvm.internal.o.b(this.f372254p, h1Var.f372254p) && kotlin.jvm.internal.o.b(this.f372255q, h1Var.f372255q);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((((this.f372239a.hashCode() * 31) + this.f372240b.hashCode()) * 31) + Integer.hashCode(this.f372241c)) * 31) + Integer.hashCode(this.f372242d)) * 31) + Boolean.hashCode(this.f372243e)) * 31) + Integer.hashCode(this.f372244f)) * 31) + Integer.hashCode(this.f372245g)) * 31) + Boolean.hashCode(this.f372246h)) * 31) + Integer.hashCode(this.f372247i)) * 31) + Integer.hashCode(this.f372248j)) * 31) + Integer.hashCode(this.f372249k)) * 31) + Integer.hashCode(this.f372250l)) * 31) + Integer.hashCode(this.f372251m)) * 31) + Integer.hashCode(this.f372252n)) * 31) + Float.hashCode(this.f372253o)) * 31;
        Bitmap bitmap = this.f372254p;
        int iHashCode2 = (iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
        int[] iArr = this.f372255q;
        return iHashCode2 + (iArr != null ? Arrays.hashCode(iArr) : 0);
    }

    public String toString() {
        return "FinderLiveTagImageSpanConfig(textContent=" + ((Object) this.f372239a) + ", number=" + ((Object) this.f372240b) + ", textColor=" + this.f372241c + ", textSize=" + this.f372242d + ", textBold=" + this.f372243e + ", leftMargin=" + this.f372244f + ", alpha=" + this.f372245g + ", hasFrame=" + this.f372246h + ", rightMargin=" + this.f372247i + ", leftPading=" + this.f372248j + ", rightPading=" + this.f372249k + ", centerPading=" + this.f372250l + ", bgColor=" + this.f372251m + ", bgHeight=" + this.f372252n + ", radius=" + this.f372253o + ", bgBitmap=" + this.f372254p + ", gradientColor=" + Arrays.toString(this.f372255q) + ')';
    }
}
