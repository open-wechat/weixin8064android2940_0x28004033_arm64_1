package androidx.appcompat.app;

/* loaded from: classes11.dex */
public class r0 {

    /* renamed from: d, reason: collision with root package name */
    public static r0 f5065d;

    /* renamed from: a, reason: collision with root package name */
    public long f5066a;

    /* renamed from: b, reason: collision with root package name */
    public long f5067b;

    /* renamed from: c, reason: collision with root package name */
    public int f5068c;

    public void a(long j16, double d16, double d17) {
        double d18 = (0.01720197f * ((j16 - 946728000000L) / 8.64E7f)) + 6.24006f;
        double dSin = (Math.sin(d18) * 0.03341960161924362d) + d18 + (Math.sin(2.0f * r4) * 3.4906598739326E-4d) + (Math.sin(r4 * 3.0f) * 5.236000106378924E-6d) + 1.796593063d + 3.141592653589793d;
        double dRound = Math.round((r3 - 9.0E-4f) - r7) + 9.0E-4f + ((-d17) / 360.0d) + (Math.sin(d18) * 0.0053d) + (Math.sin(2.0d * dSin) * (-0.0069d));
        double dAsin = Math.asin(Math.sin(dSin) * Math.sin(0.4092797040939331d));
        double d19 = 0.01745329238474369d * d16;
        double dSin2 = (Math.sin(-0.10471975803375244d) - (Math.sin(d19) * Math.sin(dAsin))) / (Math.cos(d19) * Math.cos(dAsin));
        if (dSin2 >= 1.0d) {
            this.f5068c = 1;
            this.f5066a = -1L;
            this.f5067b = -1L;
        } else {
            if (dSin2 <= -1.0d) {
                this.f5068c = 0;
                this.f5066a = -1L;
                this.f5067b = -1L;
                return;
            }
            double dAcos = (float) (Math.acos(dSin2) / 6.283185307179586d);
            this.f5066a = Math.round((dRound + dAcos) * 8.64E7d) + 946728000000L;
            long jRound = Math.round((dRound - dAcos) * 8.64E7d) + 946728000000L;
            this.f5067b = jRound;
            if (jRound >= j16 || this.f5066a <= j16) {
                this.f5068c = 1;
            } else {
                this.f5068c = 0;
            }
        }
    }
}
