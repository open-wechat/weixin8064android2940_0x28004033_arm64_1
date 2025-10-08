package aw0;

/* loaded from: classes10.dex */
public final class b2 {

    /* renamed from: a, reason: collision with root package name */
    public final int f9690a;

    /* renamed from: b, reason: collision with root package name */
    public final float f9691b;

    /* renamed from: c, reason: collision with root package name */
    public final int f9692c;

    /* renamed from: d, reason: collision with root package name */
    public final int f9693d;

    public b2(int i16, float f16, int i17, int i18) {
        this.f9690a = i16;
        this.f9691b = f16;
        this.f9692c = i17;
        this.f9693d = i18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b2)) {
            return false;
        }
        b2 b2Var = (b2) obj;
        return this.f9690a == b2Var.f9690a && Float.compare(this.f9691b, b2Var.f9691b) == 0 && this.f9692c == b2Var.f9692c && this.f9693d == b2Var.f9693d;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f9690a) * 31) + Float.hashCode(this.f9691b)) * 31) + Integer.hashCode(this.f9692c)) * 31) + Integer.hashCode(this.f9693d);
    }

    public String toString() {
        return "SoftEncoderConfig(softEncodePreset=" + this.f9690a + ", crf=" + this.f9691b + ", vbvBufferSize=" + this.f9692c + ", roiSwitch=" + this.f9693d + ')';
    }

    public /* synthetic */ b2(int i16, float f16, int i17, int i18, int i19, kotlin.jvm.internal.i iVar) {
        this((i19 & 1) != 0 ? -1 : i16, (i19 & 2) != 0 ? -1.0f : f16, (i19 & 4) != 0 ? -1 : i17, (i19 & 8) != 0 ? 0 : i18);
    }
}
