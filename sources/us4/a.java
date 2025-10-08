package us4;

/* loaded from: classes5.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final long f375390a;

    /* renamed from: b, reason: collision with root package name */
    public final long f375391b;

    /* renamed from: c, reason: collision with root package name */
    public final long f375392c;

    public a(long j16, long j17, long j18) {
        this.f375390a = j16;
        this.f375391b = j17;
        this.f375392c = j18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f375390a == aVar.f375390a && this.f375391b == aVar.f375391b && this.f375392c == aVar.f375392c;
    }

    public int hashCode() {
        return (((Long.hashCode(this.f375390a) * 31) + Long.hashCode(this.f375391b)) * 31) + Long.hashCode(this.f375392c);
    }

    public String toString() {
        return "CheckCondition(startTime=" + this.f375390a + ", endTime=" + this.f375391b + ", interval=" + this.f375392c + ')';
    }
}
