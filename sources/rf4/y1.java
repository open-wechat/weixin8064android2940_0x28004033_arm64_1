package rf4;

/* loaded from: classes4.dex */
public final class y1 {

    /* renamed from: a, reason: collision with root package name */
    public final int f345187a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f345188b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f345189c;

    /* renamed from: d, reason: collision with root package name */
    public final di5.l f345190d;

    public y1(int i16, boolean z16, boolean z17, di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f345187a = i16;
        this.f345188b = z16;
        this.f345189c = z17;
        this.f345190d = callback;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y1)) {
            return false;
        }
        y1 y1Var = (y1) obj;
        return this.f345187a == y1Var.f345187a && this.f345188b == y1Var.f345188b && this.f345189c == y1Var.f345189c && kotlin.jvm.internal.o.b(this.f345190d, y1Var.f345190d);
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f345187a) * 31) + Boolean.hashCode(this.f345188b)) * 31) + Boolean.hashCode(this.f345189c)) * 31) + this.f345190d.hashCode();
    }

    public String toString() {
        return "Request(scene=" + this.f345187a + ", useCache=" + this.f345188b + ", alwaysDoScene=" + this.f345189c + ", callback=" + this.f345190d + ')';
    }
}
