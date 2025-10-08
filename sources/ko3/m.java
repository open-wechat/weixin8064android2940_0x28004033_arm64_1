package ko3;

/* loaded from: classes4.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public boolean f292751a;

    /* renamed from: b, reason: collision with root package name */
    public final int f292752b;

    public m(boolean z16, int i16) {
        this.f292751a = z16;
        this.f292752b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f292751a == mVar.f292751a && this.f292752b == mVar.f292752b;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.f292751a) * 31) + Integer.hashCode(this.f292752b);
    }

    public String toString() {
        return "UserStats(disable=" + this.f292751a + ", time=" + this.f292752b + ')';
    }
}
