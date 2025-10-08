package com.tencent.mm.ui.tools;

import android.animation.Animator;
import android.view.View;

/* loaded from: classes3.dex */
public class x2 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f197503d;

    public x2(n3 n3Var, View view) {
        this.f197503d = view;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        View view = this.f197503d;
        view.setLayerType(0, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImagePreviewAnimation", "pennqin, bg animation result, alpha %s. 2000", Float.valueOf(view.getAlpha()));
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f197503d.setLayerType(2, null);
    }
}
