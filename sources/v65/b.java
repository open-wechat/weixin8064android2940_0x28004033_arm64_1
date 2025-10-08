package v65;

import android.animation.ValueAnimator;
import android.graphics.Matrix;

/* loaded from: classes13.dex */
public class b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final float f379521d;

    /* renamed from: e, reason: collision with root package name */
    public int f379522e = 0;

    /* renamed from: f, reason: collision with root package name */
    public float f379523f = 0.0f;

    /* renamed from: g, reason: collision with root package name */
    public float f379524g = 0.0f;

    /* renamed from: h, reason: collision with root package name */
    public float f379525h = 0.0f;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ d f379526i;

    public b(d dVar) {
        this.f379526i = dVar;
        this.f379521d = (float) Math.pow(dVar.f379529d, 0.10000000149011612d);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue("deltaY")).floatValue();
        float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue("deltaX")).floatValue();
        float fFloatValue3 = ((Float) valueAnimator.getAnimatedValue("rotation")).floatValue();
        int i16 = this.f379522e;
        d dVar = this.f379526i;
        if (i16 < 10) {
            f fVar = dVar.f379535j;
            Matrix matrix = fVar.f379537e;
            float fCenterX = fVar.getBoardRect().centerX();
            float fCenterY = dVar.f379535j.getBoardRect().centerY();
            float f16 = this.f379521d;
            matrix.postScale(f16, f16, fCenterX, fCenterY);
            this.f379522e++;
        }
        float f17 = dVar.f379530e + (fFloatValue2 - this.f379524g);
        dVar.f379530e = f17;
        dVar.f379531f += fFloatValue - this.f379523f;
        f fVar2 = dVar.f379535j;
        fVar2.f379537e.postTranslate(f17 - fVar2.getCurImageRect().centerX(), dVar.f379531f - dVar.f379535j.getCurImageRect().centerY());
        if (dVar.f379532g != 0.0f) {
            dVar.f379535j.f379537e.postRotate(fFloatValue3 - this.f379525h, dVar.f379530e, dVar.f379531f);
        }
        dVar.f379535j.postInvalidate();
        this.f379523f = fFloatValue;
        this.f379524g = fFloatValue2;
        this.f379525h = fFloatValue3;
    }
}
