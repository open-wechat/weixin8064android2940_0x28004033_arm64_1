package e2;

/* loaded from: classes12.dex */
public final class r extends a0 {

    /* renamed from: c, reason: collision with root package name */
    public final float f217938c;

    /* renamed from: d, reason: collision with root package name */
    public final float f217939d;

    /* renamed from: e, reason: collision with root package name */
    public final float f217940e;

    /* renamed from: f, reason: collision with root package name */
    public final float f217941f;

    /* renamed from: g, reason: collision with root package name */
    public final float f217942g;

    /* renamed from: h, reason: collision with root package name */
    public final float f217943h;

    public r(float f16, float f17, float f18, float f19, float f26, float f27) {
        super(true, false, 2, null);
        this.f217938c = f16;
        this.f217939d = f17;
        this.f217940e = f18;
        this.f217941f = f19;
        this.f217942g = f26;
        this.f217943h = f27;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return kotlin.jvm.internal.o.b(Float.valueOf(this.f217938c), Float.valueOf(rVar.f217938c)) && kotlin.jvm.internal.o.b(Float.valueOf(this.f217939d), Float.valueOf(rVar.f217939d)) && kotlin.jvm.internal.o.b(Float.valueOf(this.f217940e), Float.valueOf(rVar.f217940e)) && kotlin.jvm.internal.o.b(Float.valueOf(this.f217941f), Float.valueOf(rVar.f217941f)) && kotlin.jvm.internal.o.b(Float.valueOf(this.f217942g), Float.valueOf(rVar.f217942g)) && kotlin.jvm.internal.o.b(Float.valueOf(this.f217943h), Float.valueOf(rVar.f217943h));
    }

    public int hashCode() {
        return (((((((((Float.hashCode(this.f217938c) * 31) + Float.hashCode(this.f217939d)) * 31) + Float.hashCode(this.f217940e)) * 31) + Float.hashCode(this.f217941f)) * 31) + Float.hashCode(this.f217942g)) * 31) + Float.hashCode(this.f217943h);
    }

    public String toString() {
        return "RelativeCurveTo(dx1=" + this.f217938c + ", dy1=" + this.f217939d + ", dx2=" + this.f217940e + ", dy2=" + this.f217941f + ", dx3=" + this.f217942g + ", dy3=" + this.f217943h + ')';
    }
}
