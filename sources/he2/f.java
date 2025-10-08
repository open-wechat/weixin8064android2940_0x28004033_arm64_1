package he2;

import android.graphics.Bitmap;

/* loaded from: classes3.dex */
public final class f {

    /* renamed from: a */
    public final long f260791a;

    /* renamed from: b */
    public Bitmap f260792b;

    /* renamed from: c */
    public final float f260793c;

    /* renamed from: d */
    public float f260794d;

    public f(long j16, Bitmap bitmap, float f16, float f17, int i16, kotlin.jvm.internal.i iVar) {
        j16 = (i16 & 1) != 0 ? 2500L : j16;
        bitmap = (i16 & 2) != 0 ? null : bitmap;
        if ((i16 & 4) != 0) {
            ud2.c1 c1Var = ud2.c1.f372194a;
            f16 = ((Number) ((oh5.n) ud2.c1.f372213t).getValue()).intValue();
        }
        f17 = (i16 & 8) != 0 ? 0.0f : f17;
        this.f260791a = j16;
        this.f260792b = bitmap;
        this.f260793c = f16;
        this.f260794d = f17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f260791a == fVar.f260791a && kotlin.jvm.internal.o.b(this.f260792b, fVar.f260792b) && Float.compare(this.f260793c, fVar.f260793c) == 0 && Float.compare(this.f260794d, fVar.f260794d) == 0;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.f260791a) * 31;
        Bitmap bitmap = this.f260792b;
        return ((((iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31) + Float.hashCode(this.f260793c)) * 31) + Float.hashCode(this.f260794d);
    }

    public String toString() {
        return "FlashFlightConfig(flashLightDuration=" + this.f260791a + ", bitmap=" + this.f260792b + ", radius=" + this.f260793c + ", borderWidth=" + this.f260794d + ')';
    }
}
