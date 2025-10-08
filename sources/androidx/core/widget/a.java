package androidx.core.widget;

/* loaded from: classes12.dex */
public class a {

    /* renamed from: a */
    public int f6749a;

    /* renamed from: b */
    public int f6750b;

    /* renamed from: c */
    public float f6751c;

    /* renamed from: d */
    public float f6752d;

    /* renamed from: h */
    public float f6756h;

    /* renamed from: i */
    public int f6757i;

    /* renamed from: e */
    public long f6753e = Long.MIN_VALUE;

    /* renamed from: g */
    public long f6755g = -1;

    /* renamed from: f */
    public long f6754f = 0;

    public final float a(long j16) {
        if (j16 < this.f6753e) {
            return 0.0f;
        }
        long j17 = this.f6755g;
        if (j17 < 0 || j16 < j17) {
            return c.b((j16 - r0) / this.f6749a, 0.0f, 1.0f) * 0.5f;
        }
        float f16 = this.f6756h;
        return (1.0f - f16) + (f16 * c.b((j16 - j17) / this.f6757i, 0.0f, 1.0f));
    }
}
