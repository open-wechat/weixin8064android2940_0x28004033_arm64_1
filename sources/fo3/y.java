package fo3;

/* loaded from: classes5.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public final xn3.z f232500a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f232501b;

    public y(xn3.z data, boolean z16) {
        kotlin.jvm.internal.o.g(data, "data");
        this.f232500a = data;
        this.f232501b = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return kotlin.jvm.internal.o.b(this.f232500a, yVar.f232500a) && this.f232501b == yVar.f232501b;
    }

    public int hashCode() {
        return (this.f232500a.hashCode() * 31) + Boolean.hashCode(this.f232501b);
    }

    public String toString() {
        return "ScanMergeSuccessDataWrapper(data=" + this.f232500a + ", needSuccessMarkAnimation=" + this.f232501b + ')';
    }
}
