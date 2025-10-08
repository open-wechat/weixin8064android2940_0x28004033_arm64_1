package hg3;

/* loaded from: classes3.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final int f261471a;

    /* renamed from: b, reason: collision with root package name */
    public final int f261472b;

    public f(int i16, int i17) {
        this.f261471a = i16;
        this.f261472b = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f261471a == fVar.f261471a && this.f261472b == fVar.f261472b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f261471a) * 31) + Integer.hashCode(this.f261472b);
    }

    public String toString() {
        return "DeleteData(appMsgId=" + this.f261471a + ", index=" + this.f261472b + ')';
    }
}
