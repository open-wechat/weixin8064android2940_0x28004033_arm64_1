package mh1;

/* loaded from: classes3.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final long f304962a;

    /* renamed from: b, reason: collision with root package name */
    public final long f304963b;

    public o(long j16, long j17) {
        this.f304962a = j16;
        this.f304963b = j17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f304962a == oVar.f304962a && this.f304963b == oVar.f304963b;
    }

    public int hashCode() {
        return (Long.hashCode(this.f304962a) * 31) + Long.hashCode(this.f304963b);
    }

    public String toString() {
        return "StateInfo(length=" + this.f304962a + ", lastModified=" + this.f304963b + ')';
    }
}
