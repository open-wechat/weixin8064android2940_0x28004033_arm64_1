package e2;

/* loaded from: classes12.dex */
public final class v extends a0 {

    /* renamed from: c, reason: collision with root package name */
    public final float f217977c;

    /* renamed from: d, reason: collision with root package name */
    public final float f217978d;

    /* renamed from: e, reason: collision with root package name */
    public final float f217979e;

    /* renamed from: f, reason: collision with root package name */
    public final float f217980f;

    public v(float f16, float f17, float f18, float f19) {
        super(false, true, 1, null);
        this.f217977c = f16;
        this.f217978d = f17;
        this.f217979e = f18;
        this.f217980f = f19;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return kotlin.jvm.internal.o.b(Float.valueOf(this.f217977c), Float.valueOf(vVar.f217977c)) && kotlin.jvm.internal.o.b(Float.valueOf(this.f217978d), Float.valueOf(vVar.f217978d)) && kotlin.jvm.internal.o.b(Float.valueOf(this.f217979e), Float.valueOf(vVar.f217979e)) && kotlin.jvm.internal.o.b(Float.valueOf(this.f217980f), Float.valueOf(vVar.f217980f));
    }

    public int hashCode() {
        return (((((Float.hashCode(this.f217977c) * 31) + Float.hashCode(this.f217978d)) * 31) + Float.hashCode(this.f217979e)) * 31) + Float.hashCode(this.f217980f);
    }

    public String toString() {
        return "RelativeQuadTo(dx1=" + this.f217977c + ", dy1=" + this.f217978d + ", dx2=" + this.f217979e + ", dy2=" + this.f217980f + ')';
    }
}
