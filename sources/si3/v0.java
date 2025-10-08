package si3;

/* loaded from: classes13.dex */
public final class v0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f356642a;

    /* renamed from: b, reason: collision with root package name */
    public final fn0.b f356643b;

    static {
        new u0(null);
    }

    public v0(int i16, fn0.b bVar) {
        this.f356642a = i16;
        this.f356643b = bVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v0)) {
            return false;
        }
        v0 v0Var = (v0) obj;
        return this.f356642a == v0Var.f356642a && kotlin.jvm.internal.o.b(this.f356643b, v0Var.f356643b);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f356642a) * 31;
        fn0.b bVar = this.f356643b;
        return iHashCode + (bVar == null ? 0 : bVar.hashCode());
    }

    public String toString() {
        return "TemplateResult(result=" + this.f356642a + ", captureInfo=" + this.f356643b + ')';
    }
}
