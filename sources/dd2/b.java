package dd2;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final long f210238a;

    /* renamed from: b, reason: collision with root package name */
    public int f210239b;

    /* renamed from: c, reason: collision with root package name */
    public int f210240c;

    /* renamed from: d, reason: collision with root package name */
    public int f210241d;

    /* renamed from: e, reason: collision with root package name */
    public int f210242e;

    public b(long j16, int i16, int i17, int i18, int i19) {
        this.f210238a = j16;
        this.f210239b = i16;
        this.f210240c = i17;
        this.f210241d = i18;
        this.f210242e = i19;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f210238a == bVar.f210238a && this.f210239b == bVar.f210239b && this.f210240c == bVar.f210240c && this.f210241d == bVar.f210241d && this.f210242e == bVar.f210242e;
    }

    public int hashCode() {
        return (((((((Long.hashCode(this.f210238a) * 31) + Integer.hashCode(this.f210239b)) * 31) + Integer.hashCode(this.f210240c)) * 31) + Integer.hashCode(this.f210241d)) * 31) + Integer.hashCode(this.f210242e);
    }

    public String toString() {
        return "liveId:" + this.f210238a + ",time:(" + this.f210239b + ", " + this.f210240c + "),payForLive:" + this.f210241d + ",invalid:" + this.f210242e;
    }

    public /* synthetic */ b(long j16, int i16, int i17, int i18, int i19, int i26, kotlin.jvm.internal.i iVar) {
        this((i26 & 1) != 0 ? 0L : j16, (i26 & 2) != 0 ? 0 : i16, (i26 & 4) != 0 ? 0 : i17, (i26 & 8) != 0 ? 0 : i18, (i26 & 16) != 0 ? 0 : i19);
    }
}
