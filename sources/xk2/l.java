package xk2;

/* loaded from: classes3.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final long f424444a;

    /* renamed from: b, reason: collision with root package name */
    public int f424445b;

    /* renamed from: c, reason: collision with root package name */
    public long f424446c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f424447d;

    public l(long j16, int i16, long j17, boolean z16, int i17, kotlin.jvm.internal.i iVar) {
        i16 = (i17 & 2) != 0 ? 1 : i16;
        j17 = (i17 & 4) != 0 ? System.currentTimeMillis() : j17;
        z16 = (i17 & 8) != 0 ? false : z16;
        this.f424444a = j16;
        this.f424445b = i16;
        this.f424446c = j17;
        this.f424447d = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f424444a == lVar.f424444a && this.f424445b == lVar.f424445b && this.f424446c == lVar.f424446c && this.f424447d == lVar.f424447d;
    }

    public int hashCode() {
        return (((((Long.hashCode(this.f424444a) * 31) + Integer.hashCode(this.f424445b)) * 31) + Long.hashCode(this.f424446c)) * 31) + Boolean.hashCode(this.f424447d);
    }

    public String toString() {
        return "RefreshNote(productId=" + this.f424444a + ", refreshTimes=" + this.f424445b + ", lastRefreshTime=" + this.f424446c + ", refreshing=" + this.f424447d + ')';
    }
}
