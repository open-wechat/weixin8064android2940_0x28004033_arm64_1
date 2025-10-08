package com.tencent.mm.ui.widget.dialog;

import android.view.animation.Animation;

/* loaded from: classes12.dex */
public class j2 implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MMFilterDialog f198497a;

    public j2(MMFilterDialog mMFilterDialog) {
        this.f198497a = mMFilterDialog;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        this.f198497a.f198298e.setVisibility(8);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
