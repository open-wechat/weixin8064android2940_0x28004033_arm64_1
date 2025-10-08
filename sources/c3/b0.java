package c3;

/* loaded from: classes12.dex */
public final class b0 implements d {

    /* renamed from: a, reason: collision with root package name */
    public final int f19274a;

    /* renamed from: b, reason: collision with root package name */
    public final int f19275b;

    public b0(int i16, int i17) {
        this.f19274a = i16;
        this.f19275b = i17;
    }

    @Override // c3.d
    public void a(f buffer) {
        kotlin.jvm.internal.o.g(buffer, "buffer");
        int iF = ji5.p.f(this.f19274a, 0, buffer.c());
        int iF2 = ji5.p.f(this.f19275b, 0, buffer.c());
        if (iF < iF2) {
            buffer.f(iF, iF2);
        } else {
            buffer.f(iF2, iF);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return this.f19274a == b0Var.f19274a && this.f19275b == b0Var.f19275b;
    }

    public int hashCode() {
        return (this.f19274a * 31) + this.f19275b;
    }

    public String toString() {
        return "SetSelectionCommand(start=" + this.f19274a + ", end=" + this.f19275b + ')';
    }
}
