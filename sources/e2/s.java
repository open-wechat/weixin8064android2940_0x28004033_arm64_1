package e2;

/* loaded from: classes12.dex */
public final class s extends a0 {

    /* renamed from: c, reason: collision with root package name */
    public final float f217947c;

    public s(float f16) {
        super(false, false, 3, null);
        this.f217947c = f16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s) && kotlin.jvm.internal.o.b(Float.valueOf(this.f217947c), Float.valueOf(((s) obj).f217947c));
    }

    public int hashCode() {
        return Float.hashCode(this.f217947c);
    }

    public String toString() {
        return "RelativeHorizontalTo(dx=" + this.f217947c + ')';
    }
}
