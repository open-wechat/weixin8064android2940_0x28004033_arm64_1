package e2;

/* loaded from: classes12.dex */
public final class x extends a0 {

    /* renamed from: c, reason: collision with root package name */
    public final float f217995c;

    /* renamed from: d, reason: collision with root package name */
    public final float f217996d;

    public x(float f16, float f17) {
        super(false, true, 1, null);
        this.f217995c = f16;
        this.f217996d = f17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return kotlin.jvm.internal.o.b(Float.valueOf(this.f217995c), Float.valueOf(xVar.f217995c)) && kotlin.jvm.internal.o.b(Float.valueOf(this.f217996d), Float.valueOf(xVar.f217996d));
    }

    public int hashCode() {
        return (Float.hashCode(this.f217995c) * 31) + Float.hashCode(this.f217996d);
    }

    public String toString() {
        return "RelativeReflectiveQuadTo(dx=" + this.f217995c + ", dy=" + this.f217996d + ')';
    }
}
