package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.animation.ValueAnimator;

/* loaded from: classes3.dex */
public class n1 implements ValueAnimator.AnimatorUpdateListener {
    public n1(FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI) {
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSSOSHomeWebViewUI", "onAnimationUpdate %s", Float.valueOf(((Float) valueAnimator.getAnimatedValue("translationY")).floatValue()));
    }
}
