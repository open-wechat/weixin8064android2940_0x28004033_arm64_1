package j53;

/* loaded from: classes3.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final float f277339a;

    /* renamed from: b, reason: collision with root package name */
    public final float f277340b;

    /* renamed from: c, reason: collision with root package name */
    public final float f277341c;

    /* renamed from: d, reason: collision with root package name */
    public final float f277342d;

    public l(float f16, float f17, float f18, float f19, int i16, kotlin.jvm.internal.i iVar) {
        f16 = (i16 & 1) != 0 ? 1.0f : f16;
        f17 = (i16 & 2) != 0 ? 1.0f : f17;
        f18 = (i16 & 4) != 0 ? 5.0f : f18;
        f19 = (i16 & 8) != 0 ? 2.0f : f19;
        this.f277339a = f16;
        this.f277340b = f17;
        this.f277341c = f18;
        this.f277342d = f19;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Float.compare(this.f277339a, lVar.f277339a) == 0 && Float.compare(this.f277340b, lVar.f277340b) == 0 && Float.compare(this.f277341c, lVar.f277341c) == 0 && Float.compare(this.f277342d, lVar.f277342d) == 0;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.f277339a) * 31) + Float.hashCode(this.f277340b)) * 31) + Float.hashCode(this.f277341c)) * 31) + Float.hashCode(this.f277342d);
    }

    public String toString() {
        return "PreviewScaleConfig(extraScaleFactor=" + this.f277339a + ", minScaleRate=" + this.f277340b + ", maxScaleRate=" + this.f277341c + ", doubleTapScaleRate=" + this.f277342d + ')';
    }
}
