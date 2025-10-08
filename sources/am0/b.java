package am0;

/* loaded from: classes10.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f4289a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f4290b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f4291c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f4292d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f4293e;

    public b(boolean z16, boolean z17, boolean z18, boolean z19, boolean z26, int i16, kotlin.jvm.internal.i iVar) {
        z16 = (i16 & 1) != 0 ? false : z16;
        z17 = (i16 & 2) != 0 ? false : z17;
        z18 = (i16 & 4) != 0 ? false : z18;
        z19 = (i16 & 8) != 0 ? true : z19;
        z26 = (i16 & 16) != 0 ? true : z26;
        this.f4289a = z16;
        this.f4290b = z17;
        this.f4291c = z18;
        this.f4292d = z19;
        this.f4293e = z26;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f4289a == bVar.f4289a && this.f4290b == bVar.f4290b && this.f4291c == bVar.f4291c && this.f4292d == bVar.f4292d && this.f4293e == bVar.f4293e;
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.f4289a) * 31) + Boolean.hashCode(this.f4290b)) * 31) + Boolean.hashCode(this.f4291c)) * 31) + Boolean.hashCode(this.f4292d)) * 31) + Boolean.hashCode(this.f4293e);
    }

    public String toString() {
        return "CameraKitAbilitySetting(isUseTakePicture=" + this.f4289a + ", isUseFlash=" + this.f4290b + ", isUseAdjustExpo=" + this.f4291c + ", isUseFocusOn=" + this.f4292d + ", isUseDoubleTapToSwitchCamera=" + this.f4293e + ')';
    }
}
