package wd1;

import android.animation.ValueAnimator;
import android.widget.ImageView;

/* loaded from: classes7.dex */
public class r0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f390732d;

    public r0(c1 c1Var, ImageView imageView) {
        this.f390732d = imageView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ImageView imageView = this.f390732d;
        imageView.setScaleX(fFloatValue);
        imageView.setScaleY(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
