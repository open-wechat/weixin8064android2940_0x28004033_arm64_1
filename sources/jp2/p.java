package jp2;

import gf5.m4;

/* loaded from: classes9.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final m4 f281745a;

    /* renamed from: b, reason: collision with root package name */
    public final float f281746b;

    /* renamed from: c, reason: collision with root package name */
    public final float f281747c;

    /* renamed from: d, reason: collision with root package name */
    public final int f281748d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f281749e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f281750f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f281751g;

    public p(m4 item, float f16, float f17, int i16, boolean z16, boolean z17, boolean z18) {
        kotlin.jvm.internal.o.g(item, "item");
        this.f281745a = item;
        this.f281746b = f16;
        this.f281747c = f17;
        this.f281748d = i16;
        this.f281749e = z16;
        this.f281750f = z17;
        this.f281751g = z18;
    }

    public static p a(p pVar, m4 item, float f16, float f17, int i16, boolean z16, boolean z17, boolean z18, int i17, Object obj) {
        if ((i17 & 1) != 0) {
            item = pVar.f281745a;
        }
        if ((i17 & 2) != 0) {
            f16 = pVar.f281746b;
        }
        float f18 = f16;
        if ((i17 & 4) != 0) {
            f17 = pVar.f281747c;
        }
        float f19 = f17;
        if ((i17 & 8) != 0) {
            i16 = pVar.f281748d;
        }
        int i18 = i16;
        if ((i17 & 16) != 0) {
            z16 = pVar.f281749e;
        }
        boolean z19 = z16;
        if ((i17 & 32) != 0) {
            z17 = pVar.f281750f;
        }
        boolean z26 = z17;
        if ((i17 & 64) != 0) {
            z18 = pVar.f281751g;
        }
        pVar.getClass();
        kotlin.jvm.internal.o.g(item, "item");
        return new p(item, f18, f19, i18, z19, z26, z18);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return kotlin.jvm.internal.o.b(this.f281745a, pVar.f281745a) && Float.compare(this.f281746b, pVar.f281746b) == 0 && Float.compare(this.f281747c, pVar.f281747c) == 0 && this.f281748d == pVar.f281748d && this.f281749e == pVar.f281749e && this.f281750f == pVar.f281750f && this.f281751g == pVar.f281751g;
    }

    public int hashCode() {
        return (((((((((((this.f281745a.hashCode() * 31) + Float.hashCode(this.f281746b)) * 31) + Float.hashCode(this.f281747c)) * 31) + Integer.hashCode(this.f281748d)) * 31) + Boolean.hashCode(this.f281749e)) * 31) + Boolean.hashCode(this.f281750f)) * 31) + Boolean.hashCode(this.f281751g);
    }

    public String toString() {
        return "Config(item=" + this.f281745a + ", priceSizePx=" + this.f281746b + ", sellWordingSizePx=" + this.f281747c + ", maxWidthPx=" + this.f281748d + ", showSellWording=" + this.f281749e + ", showSaleNum=" + this.f281750f + ", showBegin=" + this.f281751g + ')';
    }
}
