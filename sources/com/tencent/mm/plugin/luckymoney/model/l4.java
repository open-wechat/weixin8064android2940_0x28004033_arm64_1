package com.tencent.mm.plugin.luckymoney.model;

import android.view.animation.Animation;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes3.dex */
public class l4 implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MMPAGView f136779a;

    public l4(MMPAGView mMPAGView) {
        this.f136779a = mMPAGView;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        MMPAGView mMPAGView = this.f136779a;
        mMPAGView.setVisibility(8);
        mMPAGView.n();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
