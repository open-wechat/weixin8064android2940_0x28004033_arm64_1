package com.tencent.mm.plugin.mv.ui.shake;

import android.view.animation.Animation;

/* loaded from: classes9.dex */
public class g implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MusicMainUINew f142129a;

    public g(MusicMainUINew musicMainUINew) {
        this.f142129a = musicMainUINew;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        MusicMainUINew musicMainUINew = this.f142129a;
        musicMainUINew.H.dead();
        musicMainUINew.finish();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
