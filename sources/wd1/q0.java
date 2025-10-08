package wd1;

import android.animation.ValueAnimator;
import android.widget.ImageView;
import android.widget.TextView;

/* loaded from: classes4.dex */
public class q0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f390728d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f390729e;

    public q0(c1 c1Var, ImageView imageView, TextView textView) {
        this.f390728d = imageView;
        this.f390729e = textView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f390728d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        this.f390729e.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
