package com.tencent.mm.plugin.mv.ui.view;

import android.animation.ValueAnimator;

/* loaded from: classes10.dex */
public final class p2 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ long f143103d;

    /* renamed from: e */
    public final /* synthetic */ MusicMvLyricPreludeView f143104e;

    public p2(long j16, MusicMvLyricPreludeView musicMvLyricPreludeView) {
        this.f143103d = j16;
        this.f143104e = musicMvLyricPreludeView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        long currentPlayTime = animation.getCurrentPlayTime();
        long j16 = this.f143103d;
        long j17 = j16 - 3000;
        MusicMvLyricPreludeView musicMvLyricPreludeView = this.f143104e;
        if (currentPlayTime > j17) {
            animation.cancel();
            animation.removeAllUpdateListeners();
            float f16 = MusicMvLyricPreludeView.f142851u;
            musicMvLyricPreludeView.e(j16);
            return;
        }
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        musicMvLyricPreludeView.f142860m = MusicMvLyricPreludeView.f142851u * ((Float) animatedValue).floatValue();
        int currentPlayTime2 = 1 - (((int) (animation.getCurrentPlayTime() / 400.0f)) % 3);
        musicMvLyricPreludeView.f142858h = currentPlayTime2;
        if (currentPlayTime2 < 0) {
            musicMvLyricPreludeView.f142858h = currentPlayTime2 + 3;
        }
        musicMvLyricPreludeView.invalidate();
    }
}
