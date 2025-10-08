package e2;

/* loaded from: classes12.dex */
public final class z extends a0 {

    /* renamed from: c, reason: collision with root package name */
    public final float f218006c;

    public z(float f16) {
        super(false, false, 3, null);
        this.f218006c = f16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z) && kotlin.jvm.internal.o.b(Float.valueOf(this.f218006c), Float.valueOf(((z) obj).f218006c));
    }

    public int hashCode() {
        return Float.hashCode(this.f218006c);
    }

    public String toString() {
        return "VerticalTo(y=" + this.f218006c + ')';
    }
}
