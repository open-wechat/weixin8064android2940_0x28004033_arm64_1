package dh3;

import android.view.animation.Interpolator;

/* loaded from: classes3.dex */
public final class w implements Interpolator {
    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f16) {
        float f17 = f16 - 1.0f;
        return (f17 * f17 * (((1 + 1.3f) * f17) + 1.3f)) + 1.0f;
    }
}
