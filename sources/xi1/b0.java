package xi1;

/* loaded from: classes5.dex */
public final class b0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f423978a;

    /* renamed from: b, reason: collision with root package name */
    public final long f423979b;

    /* renamed from: c, reason: collision with root package name */
    public final long f423980c;

    public b0(long j16, long j17, long j18) {
        this.f423978a = j16;
        this.f423979b = j17;
        this.f423980c = j18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return this.f423978a == b0Var.f423978a && this.f423979b == b0Var.f423979b && this.f423980c == b0Var.f423980c;
    }

    public int hashCode() {
        return (((Long.hashCode(this.f423978a) * 31) + Long.hashCode(this.f423979b)) * 31) + Long.hashCode(this.f423980c);
    }

    public String toString() {
        return "TripletInfo(mid=" + this.f423978a + ", idx=" + this.f423979b + ", bizUin=" + this.f423980c + ')';
    }
}
