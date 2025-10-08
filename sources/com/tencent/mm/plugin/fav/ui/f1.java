package com.tencent.mm.plugin.fav.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.MultiTouchImageView;

/* loaded from: classes13.dex */
public class f1 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f95245d;

    public f1(h1 h1Var) {
        this.f95245d = h1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        h1 h1Var = this.f95245d;
        MMActivity mMActivity = h1Var.f95475a;
        if (mMActivity == null) {
            return;
        }
        mMActivity.finish();
        h1Var.f95475a.overridePendingTransition(R.anim.f34573p, R.anim.f34573p);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        MultiTouchImageView multiTouchImageViewW;
        super.onAnimationStart(animator);
        h1 h1Var = this.f95245d;
        g1 g1Var = h1Var.f95479e;
        if (g1Var == null || (multiTouchImageViewW = g1Var.W()) == null) {
            return;
        }
        if (multiTouchImageViewW.getScale() > 1.0f) {
            multiTouchImageViewW.i();
        }
        h1Var.f95486l = multiTouchImageViewW.getTranslationX();
        h1Var.f95487m = multiTouchImageViewW.getTranslationY();
        h1Var.f95484j = multiTouchImageViewW.getScaleX();
        h1Var.f95485k = multiTouchImageViewW.getScaleY();
        multiTouchImageViewW.getScale();
        float f16 = h1Var.f95486l;
        float f17 = h1Var.f95487m;
        float f18 = h1Var.f95484j;
        float f19 = h1Var.f95485k;
    }
}
