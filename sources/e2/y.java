package e2;

/* loaded from: classes12.dex */
public final class y extends a0 {

    /* renamed from: c, reason: collision with root package name */
    public final float f218000c;

    public y(float f16) {
        super(false, false, 3, null);
        this.f218000c = f16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof y) && kotlin.jvm.internal.o.b(Float.valueOf(this.f218000c), Float.valueOf(((y) obj).f218000c));
    }

    public int hashCode() {
        return Float.hashCode(this.f218000c);
    }

    public String toString() {
        return "RelativeVerticalTo(dy=" + this.f218000c + ')';
    }
}
