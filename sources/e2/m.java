package e2;

/* loaded from: classes12.dex */
public final class m extends a0 {

    /* renamed from: c, reason: collision with root package name */
    public final float f217897c;

    /* renamed from: d, reason: collision with root package name */
    public final float f217898d;

    public m(float f16, float f17) {
        super(false, false, 3, null);
        this.f217897c = f16;
        this.f217898d = f17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return kotlin.jvm.internal.o.b(Float.valueOf(this.f217897c), Float.valueOf(mVar.f217897c)) && kotlin.jvm.internal.o.b(Float.valueOf(this.f217898d), Float.valueOf(mVar.f217898d));
    }

    public int hashCode() {
        return (Float.hashCode(this.f217897c) * 31) + Float.hashCode(this.f217898d);
    }

    public String toString() {
        return "MoveTo(x=" + this.f217897c + ", y=" + this.f217898d + ')';
    }
}
