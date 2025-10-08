package oe0;

import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f318872a;

    /* renamed from: b, reason: collision with root package name */
    public final int f318873b;

    /* renamed from: c, reason: collision with root package name */
    public final float f318874c;

    /* renamed from: d, reason: collision with root package name */
    public final int f318875d;

    /* renamed from: e, reason: collision with root package name */
    public final float f318876e;

    public a(String ocrText, int i16, float f16, int i17, float f17) {
        o.g(ocrText, "ocrText");
        this.f318872a = ocrText;
        this.f318873b = i16;
        this.f318874c = f16;
        this.f318875d = i17;
        this.f318876e = f17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f318872a, aVar.f318872a) && this.f318873b == aVar.f318873b && Float.compare(this.f318874c, aVar.f318874c) == 0 && this.f318875d == aVar.f318875d && Float.compare(this.f318876e, aVar.f318876e) == 0;
    }

    public int hashCode() {
        return (((((((this.f318872a.hashCode() * 31) + Integer.hashCode(this.f318873b)) * 31) + Float.hashCode(this.f318874c)) * 31) + Integer.hashCode(this.f318875d)) * 31) + Float.hashCode(this.f318876e);
    }

    public String toString() {
        return "ScanCodeOcrResult{result.length: " + this.f318872a.length() + ", color: " + this.f318873b + ", colorScore: " + this.f318874c + ", cls: " + this.f318875d + ", clsScore: " + this.f318876e + '}';
    }
}
