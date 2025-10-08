package r44;

/* loaded from: classes10.dex */
public final class c0 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f341977a;

    /* renamed from: b, reason: collision with root package name */
    public final long f341978b;

    /* renamed from: c, reason: collision with root package name */
    public final long f341979c;

    public c0(boolean z16, long j16, long j17) {
        this.f341977a = z16;
        this.f341978b = j16;
        this.f341979c = j17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return this.f341977a == c0Var.f341977a && this.f341978b == c0Var.f341978b && this.f341979c == c0Var.f341979c;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.f341977a) * 31) + Long.hashCode(this.f341978b)) * 31) + Long.hashCode(this.f341979c);
    }

    public String toString() {
        return "StatusAffTransferJobResult(isComplete=" + this.f341977a + ", oldDBCount=" + this.f341978b + ", successCount=" + this.f341979c + ')';
    }
}
