package e2;

/* loaded from: classes12.dex */
public final class t extends a0 {

    /* renamed from: c, reason: collision with root package name */
    public final float f217951c;

    /* renamed from: d, reason: collision with root package name */
    public final float f217952d;

    public t(float f16, float f17) {
        super(false, false, 3, null);
        this.f217951c = f16;
        this.f217952d = f17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return kotlin.jvm.internal.o.b(Float.valueOf(this.f217951c), Float.valueOf(tVar.f217951c)) && kotlin.jvm.internal.o.b(Float.valueOf(this.f217952d), Float.valueOf(tVar.f217952d));
    }

    public int hashCode() {
        return (Float.hashCode(this.f217951c) * 31) + Float.hashCode(this.f217952d);
    }

    public String toString() {
        return "RelativeLineTo(dx=" + this.f217951c + ", dy=" + this.f217952d + ')';
    }
}
