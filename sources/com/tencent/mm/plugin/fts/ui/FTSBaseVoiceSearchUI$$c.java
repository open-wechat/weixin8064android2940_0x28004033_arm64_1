package com.tencent.mm.plugin.fts.ui;

import android.animation.ValueAnimator;

/* loaded from: classes3.dex */
public final /* synthetic */ class FTSBaseVoiceSearchUI$$c implements ValueAnimator.AnimatorUpdateListener {
    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i16 = FTSBaseVoiceSearchUI.f129599q1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSBaseVoiceSearchUI", "onAnimationUpdate %s", Float.valueOf(((Float) valueAnimator.getAnimatedValue("translationY")).floatValue()));
    }
}
