package w2;

/* loaded from: classes5.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final o f388581a;

    /* renamed from: b, reason: collision with root package name */
    public final int f388582b;

    /* renamed from: c, reason: collision with root package name */
    public final int f388583c;

    public n(o intrinsics, int i16, int i17) {
        kotlin.jvm.internal.o.g(intrinsics, "intrinsics");
        this.f388581a = intrinsics;
        this.f388582b = i16;
        this.f388583c = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return kotlin.jvm.internal.o.b(this.f388581a, nVar.f388581a) && this.f388582b == nVar.f388582b && this.f388583c == nVar.f388583c;
    }

    public int hashCode() {
        return (((this.f388581a.hashCode() * 31) + Integer.hashCode(this.f388582b)) * 31) + Integer.hashCode(this.f388583c);
    }

    public String toString() {
        return "ParagraphIntrinsicInfo(intrinsics=" + this.f388581a + ", startIndex=" + this.f388582b + ", endIndex=" + this.f388583c + ')';
    }
}
