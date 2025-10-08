package ki1;

import android.animation.ValueAnimator;
import android.graphics.RectF;

/* loaded from: classes13.dex */
public class l2 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n2 f289807d;

    public l2(n2 n2Var) {
        this.f289807d = n2Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue("canvasTranslationX")).intValue();
        n2 n2Var = this.f289807d;
        n2Var.f289827m = iIntValue;
        n2Var.f289826i.left = ((Integer) valueAnimator.getAnimatedValue("translationX")).intValue();
        n2Var.f289826i.top = ((Integer) valueAnimator.getAnimatedValue("translationY")).intValue();
        RectF rectF = n2Var.f289826i;
        rectF.right = rectF.left + (n2Var.f289833s * ((Float) valueAnimator.getAnimatedValue("scaleX")).floatValue());
        RectF rectF2 = n2Var.f289826i;
        rectF2.bottom = rectF2.top + (n2Var.f289834t * ((Float) valueAnimator.getAnimatedValue("scaleY")).floatValue());
        n2Var.f289837w = ((Integer) valueAnimator.getAnimatedValue("bgAlpha")).intValue();
        n2Var.setAlpha(Math.min((n2Var.f289837w / 255.0f) + 0.3f, 1.0f));
        n2Var.postInvalidate();
    }
}
