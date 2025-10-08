package com.tencent.mm.plugin.fts.ui;

import android.animation.ValueAnimator;
import android.widget.FrameLayout;
import com.tencent.mm.ui.lk;

/* loaded from: classes9.dex */
public class d1 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FTSBaseVoiceSearchUI f129731d;

    public d1(FTSBaseVoiceSearchUI fTSBaseVoiceSearchUI) {
        this.f129731d = fTSBaseVoiceSearchUI;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        FTSBaseVoiceSearchUI fTSBaseVoiceSearchUI = this.f129731d;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) fTSBaseVoiceSearchUI.f129624z.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) fTSBaseVoiceSearchUI.A.getLayoutParams();
        if (fTSBaseVoiceSearchUI.I == valueAnimator) {
            layoutParams.width = lk.a(fTSBaseVoiceSearchUI.getContext(), ((Integer) valueAnimator.getAnimatedValue()).intValue());
            layoutParams2.width = lk.a(fTSBaseVoiceSearchUI.getContext(), ((Integer) valueAnimator.getAnimatedValue()).intValue());
        } else if (fTSBaseVoiceSearchUI.f129600J == valueAnimator) {
            layoutParams.height = lk.a(fTSBaseVoiceSearchUI.getContext(), ((Integer) valueAnimator.getAnimatedValue()).intValue());
            layoutParams2.height = lk.a(fTSBaseVoiceSearchUI.getContext(), ((Integer) valueAnimator.getAnimatedValue()).intValue());
        } else if (fTSBaseVoiceSearchUI.K == valueAnimator) {
            layoutParams.topMargin = lk.a(fTSBaseVoiceSearchUI.getContext(), ((Integer) valueAnimator.getAnimatedValue()).intValue());
            layoutParams2.topMargin = lk.a(fTSBaseVoiceSearchUI.getContext(), ((Integer) valueAnimator.getAnimatedValue()).intValue());
        } else if (fTSBaseVoiceSearchUI.L == valueAnimator) {
            layoutParams.rightMargin = lk.a(fTSBaseVoiceSearchUI.getContext(), ((Integer) valueAnimator.getAnimatedValue()).intValue());
            layoutParams2.rightMargin = lk.a(fTSBaseVoiceSearchUI.getContext(), ((Integer) valueAnimator.getAnimatedValue()).intValue());
        } else if (fTSBaseVoiceSearchUI.M == valueAnimator) {
            layoutParams.bottomMargin = lk.a(fTSBaseVoiceSearchUI.getContext(), ((Integer) valueAnimator.getAnimatedValue()).intValue());
            layoutParams2.bottomMargin = lk.a(fTSBaseVoiceSearchUI.getContext(), ((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
        fTSBaseVoiceSearchUI.f129624z.setLayoutParams(layoutParams);
        fTSBaseVoiceSearchUI.A.setLayoutParams(layoutParams2);
    }
}
