package bu0;

/* loaded from: classes5.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final long f17824a;

    /* renamed from: b, reason: collision with root package name */
    public final int f17825b;

    /* renamed from: c, reason: collision with root package name */
    public final long f17826c;

    public g(long j16, int i16, long j17) {
        this.f17824a = j16;
        this.f17825b = i16;
        this.f17826c = j17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f17824a == gVar.f17824a && this.f17825b == gVar.f17825b && this.f17826c == gVar.f17826c;
    }

    public int hashCode() {
        return (((Long.hashCode(this.f17824a) * 31) + Integer.hashCode(this.f17825b)) * 31) + Long.hashCode(this.f17826c);
    }

    public String toString() {
        return "BrandServiceMsgTripletInfo(mid=" + this.f17824a + ", idx=" + this.f17825b + ", bizUin=" + this.f17826c + ')';
    }
}
