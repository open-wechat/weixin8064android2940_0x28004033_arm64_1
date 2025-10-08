package com.tencent.mm.plugin.fav.ui;

import android.animation.ValueAnimator;
import android.widget.RelativeLayout;
import com.tencent.mm.ui.base.MultiTouchImageView;

/* loaded from: classes13.dex */
public class e1 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f95228d;

    public e1(h1 h1Var) {
        this.f95228d = h1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        h1 h1Var = this.f95228d;
        if (h1Var.f95476b == null) {
            return;
        }
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) h1Var.f95476b.getLayoutParams();
        layoutParams.leftMargin = (int) (h1Var.f95482h * fFloatValue);
        layoutParams.topMargin = (int) (h1Var.f95483i * fFloatValue);
        layoutParams.rightMargin = (int) (((h1Var.f95477c.getWidth() * fFloatValue) - (h1Var.f95480f * fFloatValue)) - layoutParams.leftMargin);
        layoutParams.bottomMargin = (int) (((h1Var.f95477c.getHeight() * fFloatValue) - (h1Var.f95481g * fFloatValue)) - layoutParams.topMargin);
        h1Var.f95476b.setLayoutParams(layoutParams);
        g1 g1Var = h1Var.f95479e;
        if (g1Var == null || g1Var.W() == null) {
            return;
        }
        MultiTouchImageView multiTouchImageViewW = h1Var.f95479e.W();
        float f16 = 1.0f - fFloatValue;
        multiTouchImageViewW.setTranslationX(h1Var.f95486l * f16);
        multiTouchImageViewW.setTranslationY(h1Var.f95487m * f16);
        multiTouchImageViewW.setScaleX((h1Var.f95484j * f16) + fFloatValue);
        multiTouchImageViewW.setScaleY((h1Var.f95485k * f16) + fFloatValue);
        h1Var.f95478d.setAlpha(f16);
        float f17 = h1Var.f95486l;
        float f18 = h1Var.f95487m;
        float f19 = h1Var.f95484j;
        float f26 = h1Var.f95485k;
    }
}
