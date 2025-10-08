package com.tencent.mm.plugin.appbrand.widget.recent;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewPropertyAnimator;
import com.tencent.mm.plugin.appbrand.page.m7;

/* loaded from: classes8.dex */
public class t0 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ ViewPropertyAnimator f86780d;

    /* renamed from: e */
    public final /* synthetic */ AppBrandTaskContainer f86781e;

    public t0(AppBrandTaskContainer appBrandTaskContainer, ViewPropertyAnimator viewPropertyAnimator) {
        this.f86781e = appBrandTaskContainer;
        this.f86780d = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        AppBrandTaskContainer appBrandTaskContainer = this.f86781e;
        appBrandTaskContainer.setScaleX(1.0f);
        appBrandTaskContainer.setScaleY(1.0f);
        appBrandTaskContainer.setAlpha(1.0f);
        if (appBrandTaskContainer.getTaskViewListener() != null) {
            ((m7) appBrandTaskContainer.getTaskViewListener()).f81778c.I1.dismiss();
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f86780d.setListener(null);
        AppBrandTaskContainer appBrandTaskContainer = this.f86781e;
        if (appBrandTaskContainer.getTaskViewListener() != null) {
            ((m7) appBrandTaskContainer.getTaskViewListener()).f81778c.I1.dismiss();
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
