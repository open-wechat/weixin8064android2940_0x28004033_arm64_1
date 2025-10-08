package hf2;

/* loaded from: classes.dex */
public final class b0 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f261098a;

    /* renamed from: b, reason: collision with root package name */
    public final String f261099b;

    /* renamed from: c, reason: collision with root package name */
    public final String f261100c;

    public b0(boolean z16, String failReason, String errMsg) {
        kotlin.jvm.internal.o.g(failReason, "failReason");
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        this.f261098a = z16;
        this.f261099b = failReason;
        this.f261100c = errMsg;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return this.f261098a == b0Var.f261098a && kotlin.jvm.internal.o.b(this.f261099b, b0Var.f261099b) && kotlin.jvm.internal.o.b(this.f261100c, b0Var.f261100c);
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.f261098a) * 31) + this.f261099b.hashCode()) * 31) + this.f261100c.hashCode();
    }

    public String toString() {
        return "PayResult(success=" + this.f261098a + ", failReason=" + this.f261099b + ", errMsg=" + this.f261100c + ')';
    }
}
