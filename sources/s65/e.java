package s65;

import android.animation.ValueAnimator;
import android.graphics.Matrix;
import android.graphics.RectF;

/* loaded from: classes3.dex */
public class e implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final Matrix f352392d = new Matrix();

    /* renamed from: e */
    public final /* synthetic */ float f352393e;

    /* renamed from: f */
    public final /* synthetic */ float f352394f;

    /* renamed from: g */
    public final /* synthetic */ float f352395g;

    /* renamed from: h */
    public final /* synthetic */ float f352396h;

    /* renamed from: i */
    public final /* synthetic */ f f352397i;

    public e(f fVar, float f16, float f17, float f18, float f19) {
        this.f352397i = fVar;
        this.f352393e = f16;
        this.f352394f = f17;
        this.f352395g = f18;
        this.f352396h = f19;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f16 = this.f352393e;
        float f17 = this.f352395g;
        float f18 = this.f352394f;
        Matrix matrix = this.f352392d;
        f fVar = this.f352397i;
        if (f16 > 1.0f) {
            matrix.setScale(fFloatValue + ((f18 / f17) * (1.0f - fFloatValue)), 1.0f, fVar.f352412i.f199982e.centerX(), fVar.f352412i.f199982e.centerY());
        } else if (this.f352396h > 1.0f) {
            matrix.setScale(1.0f, fFloatValue + ((f17 / f18) * (1.0f - fFloatValue)), fVar.f352412i.f199982e.centerX(), fVar.f352412i.f199982e.centerY());
        }
        matrix.mapRect(fVar.f352412i.f199981d, new RectF(fVar.f352412i.f199982e));
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = fVar.f352411h;
        if (animatorUpdateListener != null) {
            animatorUpdateListener.onAnimationUpdate(valueAnimator);
        }
        fVar.f352412i.invalidate();
    }
}
