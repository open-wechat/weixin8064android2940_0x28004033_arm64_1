package com.tencent.mm.ui.contact;

import android.view.animation.Animation;

/* loaded from: classes7.dex */
public class ja implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ ka f194045a;

    public ja(ka kaVar) {
        this.f194045a = kaVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        this.f194045a.f194059a.setVisibility(8);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
