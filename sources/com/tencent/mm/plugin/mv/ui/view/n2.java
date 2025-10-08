package com.tencent.mm.plugin.mv.ui.view;

import android.animation.ValueAnimator;

/* loaded from: classes10.dex */
public final class n2 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMvLyricPreludeView f143091d;

    public n2(MusicMvLyricPreludeView musicMvLyricPreludeView) {
        this.f143091d = musicMvLyricPreludeView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        MusicMvLyricPreludeView musicMvLyricPreludeView = this.f143091d;
        int i16 = musicMvLyricPreludeView.f142861n;
        if (i16 == 1) {
            musicMvLyricPreludeView.f142855e.setAlpha((int) (fFloatValue * 255));
        } else if (i16 != 2) {
            musicMvLyricPreludeView.f142856f.setAlpha((int) (fFloatValue * 255));
        } else {
            musicMvLyricPreludeView.f142854d.setAlpha((int) (fFloatValue * 255));
        }
        musicMvLyricPreludeView.invalidate();
    }
}
