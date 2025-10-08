package e2;

/* loaded from: classes12.dex */
public final class h extends a0 {

    /* renamed from: c, reason: collision with root package name */
    public final float f217843c;

    /* renamed from: d, reason: collision with root package name */
    public final float f217844d;

    /* renamed from: e, reason: collision with root package name */
    public final float f217845e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f217846f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f217847g;

    /* renamed from: h, reason: collision with root package name */
    public final float f217848h;

    /* renamed from: i, reason: collision with root package name */
    public final float f217849i;

    public h(float f16, float f17, float f18, boolean z16, boolean z17, float f19, float f26) {
        super(false, false, 3, null);
        this.f217843c = f16;
        this.f217844d = f17;
        this.f217845e = f18;
        this.f217846f = z16;
        this.f217847g = z17;
        this.f217848h = f19;
        this.f217849i = f26;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return kotlin.jvm.internal.o.b(Float.valueOf(this.f217843c), Float.valueOf(hVar.f217843c)) && kotlin.jvm.internal.o.b(Float.valueOf(this.f217844d), Float.valueOf(hVar.f217844d)) && kotlin.jvm.internal.o.b(Float.valueOf(this.f217845e), Float.valueOf(hVar.f217845e)) && this.f217846f == hVar.f217846f && this.f217847g == hVar.f217847g && kotlin.jvm.internal.o.b(Float.valueOf(this.f217848h), Float.valueOf(hVar.f217848h)) && kotlin.jvm.internal.o.b(Float.valueOf(this.f217849i), Float.valueOf(hVar.f217849i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = ((((Float.hashCode(this.f217843c) * 31) + Float.hashCode(this.f217844d)) * 31) + Float.hashCode(this.f217845e)) * 31;
        boolean z16 = this.f217846f;
        int i16 = z16;
        if (z16 != 0) {
            i16 = 1;
        }
        int i17 = (iHashCode + i16) * 31;
        boolean z17 = this.f217847g;
        return ((((i17 + (z17 ? 1 : z17 ? 1 : 0)) * 31) + Float.hashCode(this.f217848h)) * 31) + Float.hashCode(this.f217849i);
    }

    public String toString() {
        return "ArcTo(horizontalEllipseRadius=" + this.f217843c + ", verticalEllipseRadius=" + this.f217844d + ", theta=" + this.f217845e + ", isMoreThanHalf=" + this.f217846f + ", isPositiveArc=" + this.f217847g + ", arcStartX=" + this.f217848h + ", arcStartY=" + this.f217849i + ')';
    }
}
