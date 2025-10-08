package e2;

/* loaded from: classes12.dex */
public final class q extends a0 {

    /* renamed from: c, reason: collision with root package name */
    public final float f217929c;

    /* renamed from: d, reason: collision with root package name */
    public final float f217930d;

    /* renamed from: e, reason: collision with root package name */
    public final float f217931e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f217932f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f217933g;

    /* renamed from: h, reason: collision with root package name */
    public final float f217934h;

    /* renamed from: i, reason: collision with root package name */
    public final float f217935i;

    public q(float f16, float f17, float f18, boolean z16, boolean z17, float f19, float f26) {
        super(false, false, 3, null);
        this.f217929c = f16;
        this.f217930d = f17;
        this.f217931e = f18;
        this.f217932f = z16;
        this.f217933g = z17;
        this.f217934h = f19;
        this.f217935i = f26;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return kotlin.jvm.internal.o.b(Float.valueOf(this.f217929c), Float.valueOf(qVar.f217929c)) && kotlin.jvm.internal.o.b(Float.valueOf(this.f217930d), Float.valueOf(qVar.f217930d)) && kotlin.jvm.internal.o.b(Float.valueOf(this.f217931e), Float.valueOf(qVar.f217931e)) && this.f217932f == qVar.f217932f && this.f217933g == qVar.f217933g && kotlin.jvm.internal.o.b(Float.valueOf(this.f217934h), Float.valueOf(qVar.f217934h)) && kotlin.jvm.internal.o.b(Float.valueOf(this.f217935i), Float.valueOf(qVar.f217935i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = ((((Float.hashCode(this.f217929c) * 31) + Float.hashCode(this.f217930d)) * 31) + Float.hashCode(this.f217931e)) * 31;
        boolean z16 = this.f217932f;
        int i16 = z16;
        if (z16 != 0) {
            i16 = 1;
        }
        int i17 = (iHashCode + i16) * 31;
        boolean z17 = this.f217933g;
        return ((((i17 + (z17 ? 1 : z17 ? 1 : 0)) * 31) + Float.hashCode(this.f217934h)) * 31) + Float.hashCode(this.f217935i);
    }

    public String toString() {
        return "RelativeArcTo(horizontalEllipseRadius=" + this.f217929c + ", verticalEllipseRadius=" + this.f217930d + ", theta=" + this.f217931e + ", isMoreThanHalf=" + this.f217932f + ", isPositiveArc=" + this.f217933g + ", arcStartDx=" + this.f217934h + ", arcStartDy=" + this.f217935i + ')';
    }
}
