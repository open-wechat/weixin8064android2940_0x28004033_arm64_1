package jp2;

/* loaded from: classes9.dex */
public final class i implements c {

    /* renamed from: a, reason: collision with root package name */
    public final Float f281715a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f281716b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f281717c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f281718d;

    public i(Float f16, boolean z16, boolean z17, boolean z18) {
        this.f281715a = f16;
        this.f281716b = z16;
        this.f281717c = z17;
        this.f281718d = z18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return kotlin.jvm.internal.o.b(this.f281715a, iVar.f281715a) && this.f281716b == iVar.f281716b && this.f281717c == iVar.f281717c && this.f281718d == iVar.f281718d;
    }

    public int hashCode() {
        Float f16 = this.f281715a;
        return ((((((f16 == null ? 0 : f16.hashCode()) * 31) + Boolean.hashCode(this.f281716b)) * 31) + Boolean.hashCode(this.f281717c)) * 31) + Boolean.hashCode(this.f281718d);
    }

    public String toString() {
        return "Config(priceSizePx=" + this.f281715a + ", showSellWording=" + this.f281716b + ", showSaleNum=" + this.f281717c + ", showBegin=" + this.f281718d + ')';
    }
}
