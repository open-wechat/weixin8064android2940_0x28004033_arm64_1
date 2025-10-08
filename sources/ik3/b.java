package ik3;

import android.animation.ValueAnimator;
import android.graphics.Matrix;
import android.graphics.RectF;
import di5.p;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public RectF f270578a = new RectF(0.0f, 0.0f, 0.0f, 0.0f);

    /* renamed from: b, reason: collision with root package name */
    public float[] f270579b = new float[2];

    /* renamed from: c, reason: collision with root package name */
    public float f270580c = 1.0f;

    /* renamed from: d, reason: collision with root package name */
    public float f270581d = 1.0f;

    public final void a(Matrix matrix, p pVar) {
        o.g(matrix, "matrix");
        float[] fArr = new float[2];
        matrix.mapPoints(fArr, this.f270579b);
        float f16 = fArr[0];
        RectF rectF = this.f270578a;
        float f17 = fArr[1];
        RectF rectF2 = this.f270578a;
        float[] fArr2 = {Math.max(rectF.left, Math.min(f16, rectF.right)), Math.max(rectF2.top, Math.min(f17, rectF2.bottom))};
        float[] fArr3 = new float[9];
        matrix.getValues(fArr3);
        double d16 = fArr3[0];
        double d17 = fArr3[3];
        double d18 = fArr3[4];
        float fSqrt = (float) Math.sqrt((d16 * d16) + (d17 * d17));
        float fRound = Math.round(Math.atan2(d17, d18) * 57.29577951308232d);
        float fMax = Math.max(this.f270580c, Math.min(fSqrt, this.f270581d));
        if (fSqrt == fMax) {
            if (fArr[0] == fArr2[0]) {
                if (fArr[1] == fArr2[1]) {
                    if (pVar != null) {
                        pVar.invoke(matrix, Boolean.TRUE);
                        return;
                    }
                    return;
                }
            }
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(100L);
        valueAnimatorOfFloat.addUpdateListener(new a(this, fSqrt, fMax, fRound, fArr, fArr2, pVar));
        valueAnimatorOfFloat.start();
    }
}
