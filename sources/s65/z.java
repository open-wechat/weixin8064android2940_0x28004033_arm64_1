package s65;

import android.view.animation.Interpolator;

/* loaded from: classes10.dex */
public final class z implements Interpolator {

    /* renamed from: a, reason: collision with root package name */
    public static final z f352727a = new z();

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f16) {
        float f17 = f16 - 1.0f;
        return (f17 * f17 * f17 * f17 * f17) + 1.0f;
    }
}
