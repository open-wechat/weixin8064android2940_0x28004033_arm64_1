package com.tencent.mm.plugin.sns.ui;

import android.animation.Animator;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class sb extends cv3.f {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsAdNativeLandingPagesUI f160544e;

    public sb(SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI) {
        this.f160544e = snsAdNativeLandingPagesUI;
    }

    @Override // cv3.f, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$23");
        SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = this.f160544e;
        snsAdNativeLandingPagesUI.finish();
        snsAdNativeLandingPagesUI.overridePendingTransition(R.anim.f34573p, R.anim.f34573p);
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$23");
    }
}
