package p35;

import db5.n;
import wa5.s;
import wa5.t;

/* loaded from: classes14.dex */
public final class a implements n {

    /* renamed from: b, reason: collision with root package name */
    public final float f324102b;

    public a(float f16) {
        this.f324102b = f16;
    }

    @Override // db5.n
    public long a(long j16, long j17) {
        float fB = t.b(j16);
        float fMin = Math.min(t.b(j17) / fB, t.a(j17) / Math.min(t.a(j16), fB / this.f324102b));
        return s.a(fMin, fMin);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Float.compare(this.f324102b, ((a) obj).f324102b) == 0;
    }

    public int hashCode() {
        return Float.hashCode(this.f324102b);
    }

    public String toString() {
        return "ImageBottomSheetContentScaleCompat(minRatio=" + this.f324102b + ')';
    }
}
