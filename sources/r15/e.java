package r15;

/* loaded from: classes6.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final float f341499a;

    /* renamed from: b, reason: collision with root package name */
    public final long f341500b;

    /* renamed from: c, reason: collision with root package name */
    public final long f341501c;

    public e(float f16, long j16, long j17) {
        this.f341499a = f16;
        this.f341500b = j16;
        this.f341501c = j17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Float.compare(this.f341499a, eVar.f341499a) == 0 && this.f341500b == eVar.f341500b && this.f341501c == eVar.f341501c;
    }

    public int hashCode() {
        return (((Float.hashCode(this.f341499a) * 31) + Long.hashCode(this.f341500b)) * 31) + Long.hashCode(this.f341501c);
    }

    public String toString() {
        return "RotateAnimationPara(degree=" + this.f341499a + ", duration=" + this.f341500b + ", startOffset=" + this.f341501c + ')';
    }
}
