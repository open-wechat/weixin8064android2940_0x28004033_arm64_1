package i3;

/* loaded from: classes12.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final long f266519a;

    public static final boolean a(long j16, long j17) {
        return j16 == j17;
    }

    public static String b(long j16) {
        return a(j16, 0L) ? "Unspecified" : a(j16, 4294967296L) ? "Sp" : a(j16, 8589934592L) ? "Em" : "Invalid";
    }

    public boolean equals(Object obj) {
        if (obj instanceof v) {
            return this.f266519a == ((v) obj).f266519a;
        }
        return false;
    }

    public int hashCode() {
        return Long.hashCode(this.f266519a);
    }

    public String toString() {
        return b(this.f266519a);
    }
}
