package com.tencent.mm.plugin.finder.ui;

import android.animation.Animator;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.MultiTouchImageView;

/* loaded from: classes3.dex */
public final class d7 implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ MultiTouchImageView f121379d;

    /* renamed from: e */
    public final /* synthetic */ FinderImagePreviewUI f121380e;

    public d7(MultiTouchImageView multiTouchImageView, FinderImagePreviewUI finderImagePreviewUI) {
        this.f121379d = multiTouchImageView;
        this.f121380e = finderImagePreviewUI;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        FinderImagePreviewUI finderImagePreviewUI = this.f121380e;
        finderImagePreviewUI.finish();
        finderImagePreviewUI.overridePendingTransition(R.anim.p, R.anim.p);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        MultiTouchImageView multiTouchImageView = this.f121379d;
        if (multiTouchImageView.getScale() > 1.0f) {
            multiTouchImageView.i();
        }
        float translationX = multiTouchImageView.getTranslationX();
        FinderImagePreviewUI finderImagePreviewUI = this.f121380e;
        finderImagePreviewUI.B = translationX;
        finderImagePreviewUI.C = multiTouchImageView.getTranslationY();
        finderImagePreviewUI.f120916z = multiTouchImageView.getScaleX();
        finderImagePreviewUI.A = multiTouchImageView.getScaleY();
    }
}
