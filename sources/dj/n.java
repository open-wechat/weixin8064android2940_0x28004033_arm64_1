package dj;

/* loaded from: classes5.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f211850a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f211851b;

    public n(boolean z16, boolean z17) {
        this.f211850a = z16;
        this.f211851b = z17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f211850a == nVar.f211850a && this.f211851b == nVar.f211851b;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.f211850a) * 31) + Boolean.hashCode(this.f211851b);
    }

    public String toString() {
        return "CheckAdShowResult(canShow=" + this.f211850a + ", matchLetActiveCondition=" + this.f211851b + ')';
    }

    public /* synthetic */ n(boolean z16, boolean z17, int i16, kotlin.jvm.internal.i iVar) {
        this((i16 & 1) != 0 ? false : z16, (i16 & 2) != 0 ? false : z17);
    }
}
