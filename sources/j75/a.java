package j75;

import android.view.animation.Interpolator;

/* loaded from: classes11.dex */
public final class a implements Interpolator {

    /* renamed from: a, reason: collision with root package name */
    public static float f278461a;

    /* renamed from: b, reason: collision with root package name */
    public static float f278462b;

    public a(int i16) {
        float fA = 1.0f / a(1.0f);
        f278461a = fA;
        f278462b = 1.0f - (fA * a(1.0f));
    }

    public final float a(float f16) {
        float f17 = f16 * 8.0f;
        return f17 < 1.0f ? f17 - (1.0f - ((float) Math.exp(-f17))) : 0.36787945f + ((1.0f - ((float) Math.exp(1.0f - f17))) * 0.63212055f);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f16) {
        float fA = f278461a * a(f16);
        return fA > 0.0f ? fA + f278462b : fA;
    }
}
