package sp2;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f357869a;

    /* renamed from: b, reason: collision with root package name */
    public final long f357870b;

    public a(int i16, long j16) {
        this.f357869a = i16;
        this.f357870b = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f357869a == aVar.f357869a && this.f357870b == aVar.f357870b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f357869a) * 31) + Long.hashCode(this.f357870b);
    }

    public String toString() {
        return "ServerLimit(count=" + this.f357869a + ", time=" + this.f357870b + ')';
    }
}
