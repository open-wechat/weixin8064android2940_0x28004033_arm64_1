package kv4;

/* loaded from: classes12.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final long f294318a;

    /* renamed from: b, reason: collision with root package name */
    public final long f294319b;

    public e(long j16, long j17) {
        this.f294318a = j16;
        this.f294319b = j17;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("TimeRange(startTimeMs=");
        long j16 = this.f294318a;
        sb6.append(j16);
        sb6.append(", endTimeMs=");
        long j17 = this.f294319b;
        sb6.append(j17);
        sb6.append(" durationMS:");
        sb6.append(j17 - j16);
        sb6.append(')');
        return sb6.toString();
    }
}
