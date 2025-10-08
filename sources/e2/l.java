package e2;

/* loaded from: classes12.dex */
public final class l extends a0 {

    /* renamed from: c, reason: collision with root package name */
    public final float f217893c;

    /* renamed from: d, reason: collision with root package name */
    public final float f217894d;

    public l(float f16, float f17) {
        super(false, false, 3, null);
        this.f217893c = f16;
        this.f217894d = f17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return kotlin.jvm.internal.o.b(Float.valueOf(this.f217893c), Float.valueOf(lVar.f217893c)) && kotlin.jvm.internal.o.b(Float.valueOf(this.f217894d), Float.valueOf(lVar.f217894d));
    }

    public int hashCode() {
        return (Float.hashCode(this.f217893c) * 31) + Float.hashCode(this.f217894d);
    }

    public String toString() {
        return "LineTo(x=" + this.f217893c + ", y=" + this.f217894d + ')';
    }
}
