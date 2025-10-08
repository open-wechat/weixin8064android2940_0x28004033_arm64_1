package com.tencent.mm.plugin.mv.ui.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes10.dex */
public final class l2 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ MusicMvLyricPreludeView f143072d;

    public l2(MusicMvLyricPreludeView musicMvLyricPreludeView) {
        this.f143072d = musicMvLyricPreludeView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationEnd(animation);
        MusicMvLyricPreludeView musicMvLyricPreludeView = this.f143072d;
        musicMvLyricPreludeView.setEnableAnim(false);
        musicMvLyricPreludeView.invalidate();
    }
}
