package gj4;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public long f247408a;

    /* renamed from: b, reason: collision with root package name */
    public int f247409b;

    public k(long j16, int i16) {
        this.f247408a = j16;
        this.f247409b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f247408a == kVar.f247408a && this.f247409b == kVar.f247409b;
    }

    public int hashCode() {
        return (Long.hashCode(this.f247408a) * 31) + Integer.hashCode(this.f247409b);
    }

    public String toString() {
        return "JsApiCallInfo(time=" + this.f247408a + ", count=" + this.f247409b + ')';
    }
}
