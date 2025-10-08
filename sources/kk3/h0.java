package kk3;

/* loaded from: classes4.dex */
public final class h0 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f290934a;

    /* renamed from: b, reason: collision with root package name */
    public final String f290935b;

    public h0(boolean z16, String extData) {
        kotlin.jvm.internal.o.g(extData, "extData");
        this.f290934a = z16;
        this.f290935b = extData;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return this.f290934a == h0Var.f290934a && kotlin.jvm.internal.o.b(this.f290935b, h0Var.f290935b);
    }

    public int hashCode() {
        return (Boolean.hashCode(this.f290934a) * 31) + this.f290935b.hashCode();
    }

    public String toString() {
        return "Result(exist=" + this.f290934a + ", extData=" + this.f290935b + ')';
    }
}
