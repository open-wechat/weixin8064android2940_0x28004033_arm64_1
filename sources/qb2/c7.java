package qb2;

/* loaded from: classes3.dex */
public final class c7 {

    /* renamed from: a, reason: collision with root package name */
    public final long f334236a;

    /* renamed from: b, reason: collision with root package name */
    public final int f334237b;

    public c7(long j16, int i16) {
        this.f334236a = j16;
        this.f334237b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c7)) {
            return false;
        }
        c7 c7Var = (c7) obj;
        return this.f334236a == c7Var.f334236a && this.f334237b == c7Var.f334237b;
    }

    public int hashCode() {
        return (Long.hashCode(this.f334236a) * 31) + Integer.hashCode(this.f334237b);
    }

    public String toString() {
        return "FinderLiveInviteData(timeOut=" + this.f334236a + ", invitePos=" + this.f334237b + ')';
    }
}
