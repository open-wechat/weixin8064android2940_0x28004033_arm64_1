package kw4;

import android.view.animation.Interpolator;

/* loaded from: classes3.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final float f294421a;

    /* renamed from: b, reason: collision with root package name */
    public final Interpolator f294422b;

    public h(float f16, Interpolator interpolator, int i16, kotlin.jvm.internal.i iVar) {
        interpolator = (i16 & 2) != 0 ? null : interpolator;
        this.f294421a = f16;
        this.f294422b = interpolator;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Float.compare(this.f294421a, hVar.f294421a) == 0 && kotlin.jvm.internal.o.b(this.f294422b, hVar.f294422b);
    }

    public int hashCode() {
        int iHashCode = Float.hashCode(this.f294421a) * 31;
        Interpolator interpolator = this.f294422b;
        return iHashCode + (interpolator == null ? 0 : interpolator.hashCode());
    }

    public String toString() {
        return "FadeData(alpha=" + this.f294421a + ", interpolator=" + this.f294422b + ')';
    }
}
