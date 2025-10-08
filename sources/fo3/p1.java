package fo3;

/* loaded from: classes3.dex */
public final class p1 {

    /* renamed from: a, reason: collision with root package name */
    public final int f232455a;

    /* renamed from: b, reason: collision with root package name */
    public final String f232456b;

    public p1(int i16, String scanTabTitle) {
        kotlin.jvm.internal.o.g(scanTabTitle, "scanTabTitle");
        this.f232455a = i16;
        this.f232456b = scanTabTitle;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p1)) {
            return false;
        }
        p1 p1Var = (p1) obj;
        return this.f232455a == p1Var.f232455a && kotlin.jvm.internal.o.b(this.f232456b, p1Var.f232456b);
    }

    public int hashCode() {
        return (Integer.hashCode(this.f232455a) * 31) + this.f232456b.hashCode();
    }

    public String toString() {
        return "ScanTabInfo(scanTabId=" + this.f232455a + ", scanTabTitle=" + this.f232456b + ')';
    }
}
