package u0;

/* loaded from: classes12.dex */
public final class b1 {

    /* renamed from: a, reason: collision with root package name */
    public final float f368568a;

    /* renamed from: b, reason: collision with root package name */
    public final v0.j0 f368569b;

    public b1(float f16, v0.j0 animationSpec) {
        kotlin.jvm.internal.o.g(animationSpec, "animationSpec");
        this.f368568a = f16;
        this.f368569b = animationSpec;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b1)) {
            return false;
        }
        b1 b1Var = (b1) obj;
        return kotlin.jvm.internal.o.b(Float.valueOf(this.f368568a), Float.valueOf(b1Var.f368568a)) && kotlin.jvm.internal.o.b(this.f368569b, b1Var.f368569b);
    }

    public int hashCode() {
        return (Float.hashCode(this.f368568a) * 31) + this.f368569b.hashCode();
    }

    public String toString() {
        return "Fade(alpha=" + this.f368568a + ", animationSpec=" + this.f368569b + ')';
    }
}
