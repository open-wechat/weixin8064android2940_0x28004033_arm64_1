package com.tencent.mm.plugin.fav.ui;

import android.view.animation.Animation;

/* loaded from: classes13.dex */
public class f4 implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ FavPostVoiceUI f95249a;

    public f4(FavPostVoiceUI favPostVoiceUI) {
        this.f95249a = favPostVoiceUI;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        this.f95249a.f94839s.post(new e4(this));
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
