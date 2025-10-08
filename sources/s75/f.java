package s75;

import java.util.Arrays;
import kotlin.jvm.internal.o;

/* loaded from: classes11.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final long f353705a;

    /* renamed from: b, reason: collision with root package name */
    public final long f353706b;

    /* renamed from: c, reason: collision with root package name */
    public final long f353707c;

    /* renamed from: d, reason: collision with root package name */
    public final int f353708d;

    /* renamed from: e, reason: collision with root package name */
    public final int f353709e;

    /* renamed from: f, reason: collision with root package name */
    public final int f353710f;

    /* renamed from: g, reason: collision with root package name */
    public final float f353711g;

    /* renamed from: h, reason: collision with root package name */
    public final float f353712h;

    public f(long j16, long j17, long j18, int i16, int i17, int i18, float f16, float f17) {
        this.f353705a = j16;
        this.f353706b = j17;
        this.f353707c = j18;
        this.f353708d = i16;
        this.f353709e = i17;
        this.f353710f = i18;
        this.f353711g = f16;
        this.f353712h = f17;
    }

    public String toString() {
        float f16 = 100;
        String str = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(this.f353711g * f16)}, 1));
        o.f(str, "format(...)");
        String str2 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(this.f353712h * f16)}, 1));
        o.f(str2, "format(...)");
        return "totalInflateCost:" + this.f353705a + "  asyncInflateCost:" + this.f353706b + " mainThreadInflateCost:" + this.f353707c + " asyncCostRatio:" + str + "% \n totalInflateCount:" + this.f353708d + " asyncInflateCount:" + this.f353709e + " mainThreadInflateCount:" + this.f353710f + " asyncCountRatio:" + str2 + '%';
    }
}
