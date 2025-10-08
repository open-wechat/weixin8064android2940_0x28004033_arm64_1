package r4;

import android.view.animation.Interpolator;

/* loaded from: classes12.dex */
public abstract class d implements Interpolator {

    /* renamed from: a, reason: collision with root package name */
    public final float[] f341870a;

    /* renamed from: b, reason: collision with root package name */
    public final float f341871b;

    public d(float[] fArr) {
        this.f341870a = fArr;
        this.f341871b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f16) {
        if (f16 >= 1.0f) {
            return 1.0f;
        }
        if (f16 <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f341870a;
        int iMin = Math.min((int) ((fArr.length - 1) * f16), fArr.length - 2);
        float f17 = this.f341871b;
        float f18 = (f16 - (iMin * f17)) / f17;
        float f19 = fArr[iMin];
        return f19 + (f18 * (fArr[iMin + 1] - f19));
    }
}
