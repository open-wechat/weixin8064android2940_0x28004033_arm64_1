package qi2;

/* loaded from: classes5.dex */
public final class k0 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f337372a;

    /* renamed from: b, reason: collision with root package name */
    public final String f337373b;

    /* renamed from: c, reason: collision with root package name */
    public final String f337374c;

    /* renamed from: d, reason: collision with root package name */
    public final int f337375d;

    public k0(boolean z16, String failReason, String errMsg, int i16) {
        kotlin.jvm.internal.o.g(failReason, "failReason");
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        this.f337372a = z16;
        this.f337373b = failReason;
        this.f337374c = errMsg;
        this.f337375d = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return this.f337372a == k0Var.f337372a && kotlin.jvm.internal.o.b(this.f337373b, k0Var.f337373b) && kotlin.jvm.internal.o.b(this.f337374c, k0Var.f337374c) && this.f337375d == k0Var.f337375d;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.f337372a) * 31) + this.f337373b.hashCode()) * 31) + this.f337374c.hashCode()) * 31) + Integer.hashCode(this.f337375d);
    }

    public String toString() {
        return "PayResult(success=" + this.f337372a + ", failReason=" + this.f337373b + ", errMsg=" + this.f337374c + ", errorCode=" + this.f337375d + ')';
    }
}
