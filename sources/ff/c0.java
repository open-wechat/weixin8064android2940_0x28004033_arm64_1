package ff;

/* loaded from: classes10.dex */
public final class c0 implements k {

    /* renamed from: a, reason: collision with root package name */
    public final float f228466a;

    /* renamed from: b, reason: collision with root package name */
    public final y f228467b;

    /* renamed from: c, reason: collision with root package name */
    public final a0 f228468c;

    /* renamed from: d, reason: collision with root package name */
    public final int f228469d;

    /* renamed from: e, reason: collision with root package name */
    public final b0 f228470e;

    public c0(float f16, y color, a0 type, int i16, b0 mouthShape) {
        kotlin.jvm.internal.o.g(color, "color");
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(mouthShape, "mouthShape");
        this.f228466a = f16;
        this.f228467b = color;
        this.f228468c = type;
        this.f228469d = i16;
        this.f228470e = mouthShape;
    }

    @Override // ff.k
    public String a() {
        return "LipStickInfoV2()";
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return Float.compare(this.f228466a, c0Var.f228466a) == 0 && kotlin.jvm.internal.o.b(this.f228467b, c0Var.f228467b) && this.f228468c == c0Var.f228468c && this.f228469d == c0Var.f228469d && this.f228470e == c0Var.f228470e;
    }

    public int hashCode() {
        return (((((((Float.hashCode(this.f228466a) * 31) + this.f228467b.hashCode()) * 31) + this.f228468c.hashCode()) * 31) + Integer.hashCode(this.f228469d)) * 31) + this.f228470e.hashCode();
    }

    public String toString() {
        return "LipStickInfoV2(alpha=" + this.f228466a + ", color=" + this.f228467b + ", type=" + this.f228468c + ", faceModel=" + this.f228469d + ", mouthShape=" + this.f228470e + ')';
    }
}
