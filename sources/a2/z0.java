package a2;

/* loaded from: classes12.dex */
public final class z0 {

    /* renamed from: d, reason: collision with root package name */
    public static final z0 f783d = new z0(0, 0, 0.0f, 7, null);

    /* renamed from: a, reason: collision with root package name */
    public final long f784a;

    /* renamed from: b, reason: collision with root package name */
    public final long f785b;

    /* renamed from: c, reason: collision with root package name */
    public final float f786c;

    public z0(long j16, long j17, float f16, kotlin.jvm.internal.i iVar) {
        this.f784a = j16;
        this.f785b = j17;
        this.f786c = f16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z0)) {
            return false;
        }
        z0 z0Var = (z0) obj;
        if (y.c(this.f784a, z0Var.f784a) && z1.e.a(this.f785b, z0Var.f785b)) {
            return (this.f786c > z0Var.f786c ? 1 : (this.f786c == z0Var.f786c ? 0 : -1)) == 0;
        }
        return false;
    }

    public int hashCode() {
        int i16 = y.f778k;
        int iHashCode = Long.hashCode(this.f784a) * 31;
        int i17 = z1.e.f441010e;
        return ((iHashCode + Long.hashCode(this.f785b)) * 31) + Float.hashCode(this.f786c);
    }

    public String toString() {
        return "Shadow(color=" + ((Object) y.i(this.f784a)) + ", offset=" + ((Object) z1.e.h(this.f785b)) + ", blurRadius=" + this.f786c + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public z0(long j16, long j17, float f16, int i16, kotlin.jvm.internal.i iVar) {
        long jC = (i16 & 1) != 0 ? a0.c(4278190080L) : j16;
        if ((i16 & 2) != 0) {
            int i17 = z1.e.f441010e;
            j17 = z1.e.f441007b;
        }
        this(jC, j17, (i16 & 4) != 0 ? 0.0f : f16, null);
    }
}
