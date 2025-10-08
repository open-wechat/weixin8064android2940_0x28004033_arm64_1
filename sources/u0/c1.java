package u0;

/* loaded from: classes6.dex */
public final class c1 {

    /* renamed from: a, reason: collision with root package name */
    public final float f368571a;

    /* renamed from: b, reason: collision with root package name */
    public final float f368572b;

    /* renamed from: c, reason: collision with root package name */
    public final long f368573c;

    public c1(float f16, float f17, long j16) {
        this.f368571a = f16;
        this.f368572b = f17;
        this.f368573c = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c1)) {
            return false;
        }
        c1 c1Var = (c1) obj;
        return kotlin.jvm.internal.o.b(Float.valueOf(this.f368571a), Float.valueOf(c1Var.f368571a)) && kotlin.jvm.internal.o.b(Float.valueOf(this.f368572b), Float.valueOf(c1Var.f368572b)) && this.f368573c == c1Var.f368573c;
    }

    public int hashCode() {
        return (((Float.hashCode(this.f368571a) * 31) + Float.hashCode(this.f368572b)) * 31) + Long.hashCode(this.f368573c);
    }

    public String toString() {
        return "FlingInfo(initialVelocity=" + this.f368571a + ", distance=" + this.f368572b + ", duration=" + this.f368573c + ')';
    }
}
