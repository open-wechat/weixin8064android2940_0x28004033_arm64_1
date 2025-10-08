package h1;

/* loaded from: classes12.dex */
public final class g0 implements w4 {
    public g0(float f16) {
    }

    @Override // h1.w4
    public float a(i3.f fVar, float f16, float f17) {
        kotlin.jvm.internal.o.g(fVar, "<this>");
        return j3.a.a(f16, f17, 0.5f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        Float fValueOf = Float.valueOf(0.5f);
        ((g0) obj).getClass();
        return kotlin.jvm.internal.o.b(fValueOf, Float.valueOf(0.5f));
    }

    public int hashCode() {
        return Float.hashCode(0.5f);
    }

    public String toString() {
        return "FractionalThreshold(fraction=0.5)";
    }
}
