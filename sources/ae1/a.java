package ae1;

import android.graphics.Color;

/* loaded from: classes9.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f2572a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2573b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2574c;

    /* renamed from: d, reason: collision with root package name */
    public final int f2575d;

    /* renamed from: e, reason: collision with root package name */
    public final int f2576e;

    /* renamed from: f, reason: collision with root package name */
    public final int f2577f;

    /* renamed from: g, reason: collision with root package name */
    public final int f2578g;

    /* renamed from: h, reason: collision with root package name */
    public final int f2579h;

    public a(int i16, int i17) {
        this.f2572a = Color.red(i16);
        this.f2573b = Color.green(i16);
        this.f2574c = Color.blue(i16);
        this.f2575d = Color.alpha(i16);
        this.f2576e = Color.red(i17);
        this.f2577f = Color.green(i17);
        this.f2578g = Color.blue(i17);
        this.f2579h = Color.alpha(i17);
    }

    public int a(float f16) {
        return Color.argb((int) (this.f2575d + ((this.f2579h - r3) * f16) + 0.5d), (int) (this.f2572a + ((this.f2576e - r0) * f16) + 0.5d), (int) (this.f2573b + ((this.f2577f - r1) * f16) + 0.5d), (int) (this.f2574c + ((this.f2578g - r2) * f16) + 0.5d));
    }
}
