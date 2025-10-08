package c3;

/* loaded from: classes12.dex */
public final class z implements d {

    /* renamed from: a, reason: collision with root package name */
    public final int f19351a;

    /* renamed from: b, reason: collision with root package name */
    public final int f19352b;

    public z(int i16, int i17) {
        this.f19351a = i16;
        this.f19352b = i17;
    }

    @Override // c3.d
    public void a(f buffer) {
        kotlin.jvm.internal.o.g(buffer, "buffer");
        if (buffer.f19288d != -1) {
            buffer.f19288d = -1;
            buffer.f19289e = -1;
        }
        int iF = ji5.p.f(this.f19351a, 0, buffer.c());
        int iF2 = ji5.p.f(this.f19352b, 0, buffer.c());
        if (iF != iF2) {
            if (iF < iF2) {
                buffer.e(iF, iF2);
            } else {
                buffer.e(iF2, iF);
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return this.f19351a == zVar.f19351a && this.f19352b == zVar.f19352b;
    }

    public int hashCode() {
        return (this.f19351a * 31) + this.f19352b;
    }

    public String toString() {
        return "SetComposingRegionCommand(start=" + this.f19351a + ", end=" + this.f19352b + ')';
    }
}
