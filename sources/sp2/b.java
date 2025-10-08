package sp2;

/* loaded from: classes5.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public int f357871a;

    /* renamed from: b, reason: collision with root package name */
    public long f357872b;

    public b(int i16, long j16) {
        this.f357871a = i16;
        this.f357872b = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f357871a == bVar.f357871a && this.f357872b == bVar.f357872b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f357871a) * 31) + Long.hashCode(this.f357872b);
    }

    public String toString() {
        return "TimeLimit(count=" + this.f357871a + ", lastTryTime=" + this.f357872b + ')';
    }
}
