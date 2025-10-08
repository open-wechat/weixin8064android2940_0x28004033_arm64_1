package wc2;

/* loaded from: classes.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final long f390518a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f390519b;

    public t(long j16, boolean z16) {
        this.f390518a = j16;
        this.f390519b = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.f390518a == tVar.f390518a && this.f390519b == tVar.f390519b;
    }

    public int hashCode() {
        return (Long.hashCode(this.f390518a) * 31) + Boolean.hashCode(this.f390519b);
    }

    public String toString() {
        return "ItemData(content=" + this.f390518a + ", isSelect=" + this.f390519b + ')';
    }
}
