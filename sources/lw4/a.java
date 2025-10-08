package lw4;

import android.view.animation.BounceInterpolator;

/* loaded from: classes4.dex */
public class a extends BounceInterpolator {
    @Override // android.view.animation.BounceInterpolator, android.animation.TimeInterpolator
    public float getInterpolation(float f16) {
        double d16;
        double d17;
        double d18;
        double d19 = f16;
        if (d19 < 0.36363636363636365d) {
            d18 = 7.5625d * d19 * d19;
        } else {
            if (d19 < 0.7272727272727273d) {
                double d26 = (float) (d19 - 0.5454545454545454d);
                d16 = 7.5625d * d26 * d26;
                d17 = 0.75d;
            } else {
                double d27 = (float) (d19 - 0.8181818181818182d);
                d16 = 7.5625d * d27 * d27;
                d17 = 0.9375d;
            }
            d18 = d16 + d17;
        }
        return (float) d18;
    }
}
