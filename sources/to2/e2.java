package to2;

/* loaded from: classes2.dex */
public final class e2 {

    /* renamed from: a, reason: collision with root package name */
    public final long f366201a;

    /* renamed from: b, reason: collision with root package name */
    public final int f366202b;

    /* renamed from: c, reason: collision with root package name */
    public int f366203c;

    /* renamed from: d, reason: collision with root package name */
    public long f366204d;

    /* renamed from: e, reason: collision with root package name */
    public float f366205e = 1.0f;

    /* renamed from: f, reason: collision with root package name */
    public final long f366206f = System.currentTimeMillis();

    /* renamed from: g, reason: collision with root package name */
    public boolean f366207g;

    public e2(long j16, int i16) {
        this.f366201a = j16;
        this.f366202b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e2)) {
            return false;
        }
        e2 e2Var = (e2) obj;
        return this.f366201a == e2Var.f366201a && this.f366202b == e2Var.f366202b;
    }

    public int hashCode() {
        return (Long.hashCode(this.f366201a) * 31) + Integer.hashCode(this.f366202b);
    }

    public String toString() {
        return "Cache(feedId=" + this.f366201a + ", tabType=" + this.f366202b + ')';
    }
}
