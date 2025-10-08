package ou;

/* loaded from: classes8.dex */
public final class e0 {

    /* renamed from: d */
    public static final d0 f322378d = new d0(null);

    /* renamed from: a */
    public final long f322379a;

    /* renamed from: b */
    public final int f322380b;

    /* renamed from: c */
    public final long f322381c;

    public e0(long j16, int i16, long j17) {
        this.f322379a = j16;
        this.f322380b = i16;
        this.f322381c = j17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return this.f322379a == e0Var.f322379a && this.f322380b == e0Var.f322380b && this.f322381c == e0Var.f322381c;
    }

    public int hashCode() {
        return (((Long.hashCode(this.f322379a) * 31) + Integer.hashCode(this.f322380b)) * 31) + Long.hashCode(this.f322381c);
    }

    public String toString() {
        return "RecreationConfig(disconnectAsCrashFreqThreshold=" + this.f322379a + ", maxCrashLimitBeforeCloseFeature=" + this.f322380b + ", recoverFeatureSwitchAfter=" + this.f322381c + ')';
    }
}
