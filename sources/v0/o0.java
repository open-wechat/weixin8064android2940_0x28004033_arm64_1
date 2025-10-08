package v0;

/* loaded from: classes12.dex */
public final class o0 implements o {

    /* renamed from: a, reason: collision with root package name */
    public final f0 f377549a;

    /* renamed from: b, reason: collision with root package name */
    public final i1 f377550b;

    /* renamed from: c, reason: collision with root package name */
    public final long f377551c;

    public o0(f0 f0Var, i1 i1Var, long j16, kotlin.jvm.internal.i iVar) {
        this.f377549a = f0Var;
        this.f377550b = i1Var;
        this.f377551c = j16;
    }

    @Override // v0.o
    public q3 a(v2 converter) {
        kotlin.jvm.internal.o.g(converter, "converter");
        return new a4(this.f377549a.a(converter), this.f377550b, this.f377551c, null);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) obj;
        if (kotlin.jvm.internal.o.b(o0Var.f377549a, this.f377549a) && o0Var.f377550b == this.f377550b) {
            return (o0Var.f377551c > this.f377551c ? 1 : (o0Var.f377551c == this.f377551c ? 0 : -1)) == 0;
        }
        return false;
    }

    public int hashCode() {
        return (((this.f377549a.hashCode() * 31) + this.f377550b.hashCode()) * 31) + Long.hashCode(this.f377551c);
    }
}
