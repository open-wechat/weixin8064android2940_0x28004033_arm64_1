package u0;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final float f368545a;

    /* renamed from: b, reason: collision with root package name */
    public final float f368546b;

    public a(float f16, float f17) {
        this.f368545a = f16;
        this.f368546b = f17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.o.b(Float.valueOf(this.f368545a), Float.valueOf(aVar.f368545a)) && kotlin.jvm.internal.o.b(Float.valueOf(this.f368546b), Float.valueOf(aVar.f368546b));
    }

    public int hashCode() {
        return (Float.hashCode(this.f368545a) * 31) + Float.hashCode(this.f368546b);
    }

    public String toString() {
        return "FlingResult(distanceCoefficient=" + this.f368545a + ", velocityCoefficient=" + this.f368546b + ')';
    }
}
