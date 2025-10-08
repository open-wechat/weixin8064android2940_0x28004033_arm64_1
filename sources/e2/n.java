package e2;

/* loaded from: classes12.dex */
public final class n extends a0 {

    /* renamed from: c, reason: collision with root package name */
    public final float f217901c;

    /* renamed from: d, reason: collision with root package name */
    public final float f217902d;

    /* renamed from: e, reason: collision with root package name */
    public final float f217903e;

    /* renamed from: f, reason: collision with root package name */
    public final float f217904f;

    public n(float f16, float f17, float f18, float f19) {
        super(false, true, 1, null);
        this.f217901c = f16;
        this.f217902d = f17;
        this.f217903e = f18;
        this.f217904f = f19;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return kotlin.jvm.internal.o.b(Float.valueOf(this.f217901c), Float.valueOf(nVar.f217901c)) && kotlin.jvm.internal.o.b(Float.valueOf(this.f217902d), Float.valueOf(nVar.f217902d)) && kotlin.jvm.internal.o.b(Float.valueOf(this.f217903e), Float.valueOf(nVar.f217903e)) && kotlin.jvm.internal.o.b(Float.valueOf(this.f217904f), Float.valueOf(nVar.f217904f));
    }

    public int hashCode() {
        return (((((Float.hashCode(this.f217901c) * 31) + Float.hashCode(this.f217902d)) * 31) + Float.hashCode(this.f217903e)) * 31) + Float.hashCode(this.f217904f);
    }

    public String toString() {
        return "QuadTo(x1=" + this.f217901c + ", y1=" + this.f217902d + ", x2=" + this.f217903e + ", y2=" + this.f217904f + ')';
    }
}
