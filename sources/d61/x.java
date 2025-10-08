package d61;

/* loaded from: classes8.dex */
public final class x extends z {

    /* renamed from: a, reason: collision with root package name */
    public final int f208352a;

    /* renamed from: b, reason: collision with root package name */
    public final String f208353b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(int i16, String errMsg) {
        super(null);
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        this.f208352a = i16;
        this.f208353b = errMsg;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return this.f208352a == xVar.f208352a && kotlin.jvm.internal.o.b(this.f208353b, xVar.f208353b);
    }

    public int hashCode() {
        return (Integer.hashCode(this.f208352a) * 31) + this.f208353b.hashCode();
    }

    public String toString() {
        return "Failure(errCode=" + this.f208352a + ", errMsg=" + this.f208353b + ')';
    }
}
