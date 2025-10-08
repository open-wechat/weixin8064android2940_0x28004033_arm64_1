package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.animation.ValueAnimator;

/* loaded from: classes3.dex */
public final /* synthetic */ class FTSSearchTabWebViewUI$$a implements ValueAnimator.AnimatorUpdateListener {
    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i16 = FTSSearchTabWebViewUI.K4;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSSearchTabWebViewUI", "onAnimationUpdate %s", Float.valueOf(((Float) valueAnimator.getAnimatedValue("translationY")).floatValue()));
    }
}
