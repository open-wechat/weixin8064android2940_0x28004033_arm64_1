package f73;

/* loaded from: classes5.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final int f226487a;

    /* renamed from: b, reason: collision with root package name */
    public long f226488b;

    /* renamed from: c, reason: collision with root package name */
    public long f226489c;

    /* renamed from: d, reason: collision with root package name */
    public int f226490d;

    public p(int i16, long j16, long j17, int i17) {
        this.f226487a = i16;
        this.f226488b = j16;
        this.f226489c = j17;
        this.f226490d = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f226487a == pVar.f226487a && this.f226488b == pVar.f226488b && this.f226489c == pVar.f226489c && this.f226490d == pVar.f226490d;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f226487a) * 31) + Long.hashCode(this.f226488b)) * 31) + Long.hashCode(this.f226489c)) * 31) + Integer.hashCode(this.f226490d);
    }

    public String toString() {
        return "CgiActionInfo(tabType=" + this.f226487a + ", startTimeMs=" + this.f226488b + ", endTimeMs=" + this.f226489c + ", respItemSize=" + this.f226490d + ')';
    }
}
