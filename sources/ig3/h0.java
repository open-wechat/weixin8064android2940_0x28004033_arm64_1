package ig3;

/* loaded from: classes3.dex */
public final class h0 {

    /* renamed from: a, reason: collision with root package name */
    public final float f269961a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f269962b;

    public h0(float f16, boolean z16, boolean z17) {
        this.f269961a = f16;
        this.f269962b = z17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return Float.compare(this.f269961a, h0Var.f269961a) == 0 && this.f269962b == h0Var.f269962b;
    }

    public int hashCode() {
        return (((Float.hashCode(this.f269961a) * 31) + Boolean.hashCode(true)) * 31) + Boolean.hashCode(this.f269962b);
    }

    public String toString() {
        return "ImageRadiusInfo(radius=" + this.f269961a + ", topRound=true, bottomRound=" + this.f269962b + ')';
    }
}
