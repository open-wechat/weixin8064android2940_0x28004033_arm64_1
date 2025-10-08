package e2;

/* loaded from: classes12.dex */
public final class k extends a0 {

    /* renamed from: c, reason: collision with root package name */
    public final float f217890c;

    public k(float f16) {
        super(false, false, 3, null);
        this.f217890c = f16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k) && kotlin.jvm.internal.o.b(Float.valueOf(this.f217890c), Float.valueOf(((k) obj).f217890c));
    }

    public int hashCode() {
        return Float.hashCode(this.f217890c);
    }

    public String toString() {
        return "HorizontalTo(x=" + this.f217890c + ')';
    }
}
