package com.tencent.mm.plugin.aa.ui;

import android.animation.Animator;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class g implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AAImagPreviewUI f68456d;

    public g(AAImagPreviewUI aAImagPreviewUI) {
        this.f68456d = aAImagPreviewUI;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        AAImagPreviewUI aAImagPreviewUI = this.f68456d;
        aAImagPreviewUI.finish();
        aAImagPreviewUI.overridePendingTransition(R.anim.f34749eq, R.anim.f34750er);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
