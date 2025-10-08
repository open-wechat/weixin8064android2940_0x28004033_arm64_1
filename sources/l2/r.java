package l2;

/* loaded from: classes12.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final long f295232a;

    public static final boolean a(long j16, long j17) {
        return j16 == j17;
    }

    public static String b(long j16) {
        return "PointerId(value=" + j16 + ')';
    }

    public boolean equals(Object obj) {
        if (obj instanceof r) {
            return this.f295232a == ((r) obj).f295232a;
        }
        return false;
    }

    public int hashCode() {
        return Long.hashCode(this.f295232a);
    }

    public String toString() {
        return b(this.f295232a);
    }
}
