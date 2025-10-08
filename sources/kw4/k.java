package kw4;

import android.view.animation.Interpolator;

/* loaded from: classes10.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final float f294423a;

    /* renamed from: b, reason: collision with root package name */
    public final float f294424b;

    /* renamed from: c, reason: collision with root package name */
    public final Interpolator f294425c;

    /* renamed from: d, reason: collision with root package name */
    public final p f294426d;

    public k(float f16, float f17, Interpolator interpolator, p scaleType, int i16, kotlin.jvm.internal.i iVar) {
        interpolator = (i16 & 4) != 0 ? null : interpolator;
        scaleType = (i16 & 8) != 0 ? m.f294428a : scaleType;
        kotlin.jvm.internal.o.g(scaleType, "scaleType");
        this.f294423a = f16;
        this.f294424b = f17;
        this.f294425c = interpolator;
        this.f294426d = scaleType;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Float.compare(this.f294423a, kVar.f294423a) == 0 && Float.compare(this.f294424b, kVar.f294424b) == 0 && kotlin.jvm.internal.o.b(this.f294425c, kVar.f294425c) && kotlin.jvm.internal.o.b(this.f294426d, kVar.f294426d);
    }

    public int hashCode() {
        int iHashCode = ((Float.hashCode(this.f294423a) * 31) + Float.hashCode(this.f294424b)) * 31;
        Interpolator interpolator = this.f294425c;
        return ((iHashCode + (interpolator == null ? 0 : interpolator.hashCode())) * 31) + this.f294426d.hashCode();
    }

    public String toString() {
        return "ScaleData(scaleX=" + this.f294423a + ", scaleY=" + this.f294424b + ", interpolator=" + this.f294425c + ", scaleType=" + this.f294426d + ')';
    }
}
