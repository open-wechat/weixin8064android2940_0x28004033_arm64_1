package e2;

/* loaded from: classes12.dex */
public final class o extends a0 {

    /* renamed from: c, reason: collision with root package name */
    public final float f217908c;

    /* renamed from: d, reason: collision with root package name */
    public final float f217909d;

    /* renamed from: e, reason: collision with root package name */
    public final float f217910e;

    /* renamed from: f, reason: collision with root package name */
    public final float f217911f;

    public o(float f16, float f17, float f18, float f19) {
        super(true, false, 2, null);
        this.f217908c = f16;
        this.f217909d = f17;
        this.f217910e = f18;
        this.f217911f = f19;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return kotlin.jvm.internal.o.b(Float.valueOf(this.f217908c), Float.valueOf(oVar.f217908c)) && kotlin.jvm.internal.o.b(Float.valueOf(this.f217909d), Float.valueOf(oVar.f217909d)) && kotlin.jvm.internal.o.b(Float.valueOf(this.f217910e), Float.valueOf(oVar.f217910e)) && kotlin.jvm.internal.o.b(Float.valueOf(this.f217911f), Float.valueOf(oVar.f217911f));
    }

    public int hashCode() {
        return (((((Float.hashCode(this.f217908c) * 31) + Float.hashCode(this.f217909d)) * 31) + Float.hashCode(this.f217910e)) * 31) + Float.hashCode(this.f217911f);
    }

    public String toString() {
        return "ReflectiveCurveTo(x1=" + this.f217908c + ", y1=" + this.f217909d + ", x2=" + this.f217910e + ", y2=" + this.f217911f + ')';
    }
}
