package rx;

import kotlin.jvm.internal.i;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final float f350382a;

    /* renamed from: b, reason: collision with root package name */
    public final float f350383b;

    /* renamed from: c, reason: collision with root package name */
    public final float f350384c;

    /* renamed from: d, reason: collision with root package name */
    public final float f350385d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f350386e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f350387f;

    /* renamed from: g, reason: collision with root package name */
    public final float f350388g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f350389h;

    /* renamed from: i, reason: collision with root package name */
    public final float f350390i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f350391j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f350392k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f350393l;

    public b(float f16, float f17, float f18, float f19, boolean z16, boolean z17, float f26, boolean z18, float f27, boolean z19, boolean z26, boolean z27, int i16, i iVar) {
        z19 = (i16 & 512) != 0 ? false : z19;
        z26 = (i16 & 1024) != 0 ? false : z26;
        z27 = (i16 & 2048) != 0 ? true : z27;
        this.f350382a = f16;
        this.f350383b = f17;
        this.f350384c = f18;
        this.f350385d = f19;
        this.f350386e = z16;
        this.f350387f = z17;
        this.f350388g = f26;
        this.f350389h = z18;
        this.f350390i = f27;
        this.f350391j = z19;
        this.f350392k = z26;
        this.f350393l = z27;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Float.compare(this.f350382a, bVar.f350382a) == 0 && Float.compare(this.f350383b, bVar.f350383b) == 0 && Float.compare(this.f350384c, bVar.f350384c) == 0 && Float.compare(this.f350385d, bVar.f350385d) == 0 && this.f350386e == bVar.f350386e && this.f350387f == bVar.f350387f && Float.compare(this.f350388g, bVar.f350388g) == 0 && this.f350389h == bVar.f350389h && Float.compare(this.f350390i, bVar.f350390i) == 0 && this.f350391j == bVar.f350391j && this.f350392k == bVar.f350392k && this.f350393l == bVar.f350393l;
    }

    public int hashCode() {
        return (((((((((((((((((((((Float.hashCode(this.f350382a) * 31) + Float.hashCode(this.f350383b)) * 31) + Float.hashCode(this.f350384c)) * 31) + Float.hashCode(this.f350385d)) * 31) + Boolean.hashCode(this.f350386e)) * 31) + Boolean.hashCode(this.f350387f)) * 31) + Float.hashCode(this.f350388g)) * 31) + Boolean.hashCode(this.f350389h)) * 31) + Float.hashCode(this.f350390i)) * 31) + Boolean.hashCode(this.f350391j)) * 31) + Boolean.hashCode(this.f350392k)) * 31) + Boolean.hashCode(this.f350393l);
    }

    public String toString() {
        return "Config(sellPriceSizePx=" + this.f350382a + ", sellWordingSizePx=" + this.f350383b + ", priceBeginSize=" + this.f350384c + ", priceSuffixSizePx=" + this.f350385d + ", showSellWording=" + this.f350386e + ", showSellWordingBg=" + this.f350387f + ", marketPriceSizePx=" + this.f350388g + ", showMarketPrice=" + this.f350389h + ", maxWidth=" + this.f350390i + ", showBeginPrice=" + this.f350391j + ", showPriceSuffix=" + this.f350392k + ", forceLight=" + this.f350393l + ')';
    }
}
