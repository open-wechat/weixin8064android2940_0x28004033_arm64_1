package gv;

/* loaded from: classes8.dex */
public final class x0 {

    /* renamed from: d */
    public static final w0 f256348d = new w0(null);

    /* renamed from: a */
    public final long f256349a;

    /* renamed from: b */
    public final int f256350b;

    /* renamed from: c */
    public final long f256351c;

    public x0(long j16, int i16, long j17) {
        this.f256349a = j16;
        this.f256350b = i16;
        this.f256351c = j17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x0)) {
            return false;
        }
        x0 x0Var = (x0) obj;
        return this.f256349a == x0Var.f256349a && this.f256350b == x0Var.f256350b && this.f256351c == x0Var.f256351c;
    }

    public int hashCode() {
        return (((Long.hashCode(this.f256349a) * 31) + Integer.hashCode(this.f256350b)) * 31) + Long.hashCode(this.f256351c);
    }

    public String toString() {
        return "RecreationConfig(disconnectAsCrashFreqThreshold=" + this.f256349a + ", maxCrashLimitBeforeCloseFeature=" + this.f256350b + ", recoverFeatureSwitchAfter=" + this.f256351c + ')';
    }
}
