package l75;

/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final long f296476a;

    public a(int i16, long j16, int i17) {
        this.f296476a = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        aVar.getClass();
        return this.f296476a == aVar.f296476a;
    }

    public int hashCode() {
        return (((Integer.hashCode(4) * 31) + Long.hashCode(this.f296476a)) * 31) + Integer.hashCode(2);
    }

    public String toString() {
        return "LoaderExtInfo(pullType=4, loaderId=" + this.f296476a + ", specialRequestScene=2)";
    }
}
