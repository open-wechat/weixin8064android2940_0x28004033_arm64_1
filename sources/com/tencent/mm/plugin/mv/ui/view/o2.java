package com.tencent.mm.plugin.mv.ui.view;

import android.animation.ValueAnimator;

/* loaded from: classes10.dex */
public final class o2 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ long f143096d;

    /* renamed from: e */
    public final /* synthetic */ MusicMvLyricPreludeView f143097e;

    public o2(long j16, MusicMvLyricPreludeView musicMvLyricPreludeView) {
        this.f143096d = j16;
        this.f143097e = musicMvLyricPreludeView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        if (animation.getCurrentPlayTime() > this.f143096d - 3000) {
            animation.cancel();
            animation.removeAllUpdateListeners();
            return;
        }
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = MusicMvLyricPreludeView.f142851u * ((Float) animatedValue).floatValue();
        MusicMvLyricPreludeView musicMvLyricPreludeView = this.f143097e;
        musicMvLyricPreludeView.f142859i = fFloatValue;
        musicMvLyricPreludeView.f142857g = 2 - (((int) (animation.getCurrentPlayTime() / 400.0f)) % 3);
        musicMvLyricPreludeView.invalidate();
    }
}
