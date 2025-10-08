package e2;

/* loaded from: classes12.dex */
public final class u extends a0 {

    /* renamed from: c, reason: collision with root package name */
    public final float f217972c;

    /* renamed from: d, reason: collision with root package name */
    public final float f217973d;

    public u(float f16, float f17) {
        super(false, false, 3, null);
        this.f217972c = f16;
        this.f217973d = f17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return kotlin.jvm.internal.o.b(Float.valueOf(this.f217972c), Float.valueOf(uVar.f217972c)) && kotlin.jvm.internal.o.b(Float.valueOf(this.f217973d), Float.valueOf(uVar.f217973d));
    }

    public int hashCode() {
        return (Float.hashCode(this.f217972c) * 31) + Float.hashCode(this.f217973d);
    }

    public String toString() {
        return "RelativeMoveTo(dx=" + this.f217972c + ", dy=" + this.f217973d + ')';
    }
}
