package com.tencent.mm.plugin.location.ui.impl;

import android.view.animation.Animation;

/* loaded from: classes13.dex */
public class n2 implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ TrackPointAnimAvatar f136181a;

    public n2(TrackPointAnimAvatar trackPointAnimAvatar) {
        this.f136181a = trackPointAnimAvatar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        TrackPointAnimAvatar trackPointAnimAvatar = this.f136181a;
        trackPointAnimAvatar.bringToFront();
        trackPointAnimAvatar.f136053e.startAnimation(trackPointAnimAvatar.f136057i);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
