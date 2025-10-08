package com.google.android.material.bottomappbar;

/* loaded from: classes12.dex */
public class i extends ba.b {

    /* renamed from: a, reason: collision with root package name */
    public float f26015a;

    /* renamed from: b, reason: collision with root package name */
    public float f26016b;

    /* renamed from: c, reason: collision with root package name */
    public float f26017c;

    /* renamed from: d, reason: collision with root package name */
    public float f26018d;

    /* renamed from: e, reason: collision with root package name */
    public float f26019e;

    public i(float f16, float f17, float f18) {
        this.f26016b = f16;
        this.f26015a = f17;
        this.f26018d = f18;
        if (f18 < 0.0f) {
            throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
        }
        this.f26019e = 0.0f;
    }

    @Override // ba.b
    public void a(float f16, float f17, ba.g gVar) {
        float f18 = this.f26017c;
        if (f18 == 0.0f) {
            gVar.b(f16, 0.0f);
            return;
        }
        float f19 = ((this.f26016b * 2.0f) + f18) / 2.0f;
        float f26 = f17 * this.f26015a;
        float f27 = (f16 / 2.0f) + this.f26019e;
        float f28 = (this.f26018d * f17) + ((1.0f - f17) * f19);
        if (f28 / f19 >= 1.0f) {
            gVar.b(f16, 0.0f);
            return;
        }
        float f29 = f19 + f26;
        float f36 = f28 + f26;
        float fSqrt = (float) Math.sqrt((f29 * f29) - (f36 * f36));
        float f37 = f27 - fSqrt;
        float f38 = f27 + fSqrt;
        float degrees = (float) Math.toDegrees(Math.atan(fSqrt / f36));
        float f39 = 90.0f - degrees;
        float f46 = f37 - f26;
        gVar.b(f46, 0.0f);
        float f47 = f26 * 2.0f;
        gVar.a(f46, 0.0f, f37 + f26, f47, 270.0f, degrees);
        gVar.a(f27 - f19, (-f19) - f28, f27 + f19, f19 - f28, 180.0f - f39, (f39 * 2.0f) - 180.0f);
        gVar.a(f38 - f26, 0.0f, f38 + f26, f47, 270.0f - degrees, degrees);
        gVar.b(f16, 0.0f);
    }
}
