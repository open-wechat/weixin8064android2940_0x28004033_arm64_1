package nd0;

import android.view.animation.Interpolator;

/* loaded from: classes12.dex */
public final class h implements Interpolator {

    /* renamed from: a, reason: collision with root package name */
    public static final h f310028a = new h();

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f16) {
        float f17 = f16 - 1.0f;
        return (f17 * f17 * f17 * f17 * f17) + 1.0f;
    }
}
