package com.tencent.mm.plugin.scanner.ui;

import android.animation.Animator;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.MultiTouchImageView;

/* loaded from: classes3.dex */
public class c4 implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ TranslationResultUI f150189d;

    public c4(TranslationResultUI translationResultUI) {
        this.f150189d = translationResultUI;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        TranslationResultUI translationResultUI = this.f150189d;
        translationResultUI.finish();
        translationResultUI.overridePendingTransition(R.anim.p, R.anim.p);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        TranslationResultUI translationResultUI = this.f150189d;
        MultiTouchImageView multiTouchImageView = translationResultUI.f150148r;
        if (multiTouchImageView != null) {
            if (multiTouchImageView.getScale() > 1.0f) {
                translationResultUI.f150148r.i();
            }
            translationResultUI.f150156z = translationResultUI.f150148r.getTranslationX();
            translationResultUI.A = translationResultUI.f150148r.getTranslationY();
            translationResultUI.f150154x = translationResultUI.f150148r.getScaleX();
            translationResultUI.f150155y = translationResultUI.f150148r.getScaleY();
        }
    }
}
