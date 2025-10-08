package e2;

/* loaded from: classes12.dex */
public final class w extends a0 {

    /* renamed from: c, reason: collision with root package name */
    public final float f217983c;

    /* renamed from: d, reason: collision with root package name */
    public final float f217984d;

    /* renamed from: e, reason: collision with root package name */
    public final float f217985e;

    /* renamed from: f, reason: collision with root package name */
    public final float f217986f;

    public w(float f16, float f17, float f18, float f19) {
        super(true, false, 2, null);
        this.f217983c = f16;
        this.f217984d = f17;
        this.f217985e = f18;
        this.f217986f = f19;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return kotlin.jvm.internal.o.b(Float.valueOf(this.f217983c), Float.valueOf(wVar.f217983c)) && kotlin.jvm.internal.o.b(Float.valueOf(this.f217984d), Float.valueOf(wVar.f217984d)) && kotlin.jvm.internal.o.b(Float.valueOf(this.f217985e), Float.valueOf(wVar.f217985e)) && kotlin.jvm.internal.o.b(Float.valueOf(this.f217986f), Float.valueOf(wVar.f217986f));
    }

    public int hashCode() {
        return (((((Float.hashCode(this.f217983c) * 31) + Float.hashCode(this.f217984d)) * 31) + Float.hashCode(this.f217985e)) * 31) + Float.hashCode(this.f217986f);
    }

    public String toString() {
        return "RelativeReflectiveCurveTo(dx1=" + this.f217983c + ", dy1=" + this.f217984d + ", dx2=" + this.f217985e + ", dy2=" + this.f217986f + ')';
    }
}
