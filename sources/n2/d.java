package n2;

/* loaded from: classes3.dex */
public final class d implements i2.a {

    /* renamed from: a, reason: collision with root package name */
    public final float f308236a;

    /* renamed from: b, reason: collision with root package name */
    public final float f308237b;

    /* renamed from: c, reason: collision with root package name */
    public final long f308238c;

    public d(float f16, float f17, long j16) {
        this.f308236a = f16;
        this.f308237b = f17;
        this.f308238c = j16;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (dVar.f308236a == this.f308236a) {
            return ((dVar.f308237b > this.f308237b ? 1 : (dVar.f308237b == this.f308237b ? 0 : -1)) == 0) && dVar.f308238c == this.f308238c;
        }
        return false;
    }

    public int hashCode() {
        return ((((0 + Float.hashCode(this.f308236a)) * 31) + Float.hashCode(this.f308237b)) * 31) + Long.hashCode(this.f308238c);
    }

    public String toString() {
        return "RotaryScrollEvent(verticalScrollPixels=" + this.f308236a + ",horizontalScrollPixels=" + this.f308237b + ",uptimeMillis=" + this.f308238c + ')';
    }
}
