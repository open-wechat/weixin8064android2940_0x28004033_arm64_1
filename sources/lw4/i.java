package lw4;

import android.view.animation.DecelerateInterpolator;

/* loaded from: classes13.dex */
public class i extends DecelerateInterpolator {
    @Override // android.view.animation.DecelerateInterpolator, android.animation.TimeInterpolator
    public float getInterpolation(float f16) {
        if (f16 <= 0.5d) {
            return super.getInterpolation(f16 * 2.0f);
        }
        return 1.0f;
    }
}
