package tt;

/* loaded from: classes3.dex */
public final class b0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f366870a;

    /* renamed from: b, reason: collision with root package name */
    public final int f366871b;

    /* renamed from: c, reason: collision with root package name */
    public final String f366872c;

    public b0(int i16, int i17, String tempPath) {
        kotlin.jvm.internal.o.g(tempPath, "tempPath");
        this.f366870a = i16;
        this.f366871b = i17;
        this.f366872c = tempPath;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return this.f366870a == b0Var.f366870a && this.f366871b == b0Var.f366871b && kotlin.jvm.internal.o.b(this.f366872c, b0Var.f366872c);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f366870a) * 31) + Integer.hashCode(this.f366871b)) * 31) + this.f366872c.hashCode();
    }

    public String toString() {
        return "MediaLoadResultInfo(error=" + this.f366870a + ", deviceType=" + this.f366871b + ", tempPath=" + this.f366872c + ')';
    }
}
