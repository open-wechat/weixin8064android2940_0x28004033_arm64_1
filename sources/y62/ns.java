package y62;

/* loaded from: classes3.dex */
public final class ns {

    /* renamed from: a, reason: collision with root package name */
    public long f431366a;

    /* renamed from: b, reason: collision with root package name */
    public int f431367b;

    public ns(long j16, int i16, long j17, int i17) {
        this.f431366a = j17;
        this.f431367b = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ns)) {
            return false;
        }
        ns nsVar = (ns) obj;
        nsVar.getClass();
        return this.f431366a == nsVar.f431366a && this.f431367b == nsVar.f431367b;
    }

    public int hashCode() {
        return (((((Long.hashCode(0L) * 31) + Integer.hashCode(0)) * 31) + Long.hashCode(this.f431366a)) * 31) + Integer.hashCode(this.f431367b);
    }

    public String toString() {
        return "VisibleModifyInfo(lastChangeToVisibleTimeStamp=0, fastChangeToVisibleTimes=0, lastChangeToInvisibleTimes=" + this.f431366a + ", fastChangeToInvisibleTimes=" + this.f431367b + ')';
    }
}
