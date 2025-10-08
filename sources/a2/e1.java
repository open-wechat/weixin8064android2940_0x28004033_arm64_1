package a2;

/* loaded from: classes12.dex */
public final class e1 extends r {

    /* renamed from: b, reason: collision with root package name */
    public final long f710b;

    public e1(long j16, kotlin.jvm.internal.i iVar) {
        super(null);
        this.f710b = j16;
    }

    @Override // a2.r
    public void a(long j16, n0 p16, float f16) {
        long jB;
        kotlin.jvm.internal.o.g(p16, "p");
        g gVar = (g) p16;
        gVar.c(1.0f);
        if (f16 == 1.0f) {
            jB = this.f710b;
        } else {
            long j17 = this.f710b;
            jB = y.b(j17, y.d(j17) * f16, 0.0f, 0.0f, 0.0f, 14, null);
        }
        gVar.e(jB);
        if (gVar.f715c != null) {
            gVar.h(null);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e1) {
            return y.c(this.f710b, ((e1) obj).f710b);
        }
        return false;
    }

    public int hashCode() {
        int i16 = y.f778k;
        return Long.hashCode(this.f710b);
    }

    public String toString() {
        return "SolidColor(value=" + ((Object) y.i(this.f710b)) + ')';
    }
}
