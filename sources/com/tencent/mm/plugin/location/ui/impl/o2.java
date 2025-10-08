package com.tencent.mm.plugin.location.ui.impl;

import android.view.animation.Animation;

/* loaded from: classes13.dex */
public class o2 implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TrackPointAnimAvatar f136195a;

    public o2(TrackPointAnimAvatar trackPointAnimAvatar) {
        this.f136195a = trackPointAnimAvatar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        TrackPointAnimAvatar trackPointAnimAvatar = this.f136195a;
        trackPointAnimAvatar.bringToFront();
        trackPointAnimAvatar.f136053e.startAnimation(trackPointAnimAvatar.f136056h);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
