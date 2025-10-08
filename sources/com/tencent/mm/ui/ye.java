package com.tencent.mm.ui;

import android.view.animation.Animation;
import android.widget.LinearLayout;

/* loaded from: classes7.dex */
public class ye implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f199295a;

    public ye(MultiTalkRoomPopupNav multiTalkRoomPopupNav, LinearLayout linearLayout) {
        this.f199295a = linearLayout;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        this.f199295a.setVisibility(8);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
