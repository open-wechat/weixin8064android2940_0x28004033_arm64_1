package va5;

/* loaded from: classes5.dex */
public final class n {

    /* renamed from: b, reason: collision with root package name */
    public static final n f380724b = new n(200, 8);

    /* renamed from: c, reason: collision with root package name */
    public static final n f380725c = new n(0, 8);

    /* renamed from: a, reason: collision with root package name */
    public final long f380726a;

    public n(long j16, long j17) {
        this.f380726a = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof n) {
            return this.f380726a == ((n) obj).f380726a;
        }
        return false;
    }

    public int hashCode() {
        return (Long.hashCode(this.f380726a) * 31) + Long.hashCode(8L);
    }

    public String toString() {
        return "TileAnimationSpec(duration=" + this.f380726a + ", interval=8)";
    }
}
