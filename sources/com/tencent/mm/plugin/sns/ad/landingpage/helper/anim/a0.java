package com.tencent.mm.plugin.sns.ad.landingpage.helper.anim;

import android.animation.Animator;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class a0 extends cv3.f {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b0 f153355e;

    public a0(b0 b0Var) {
        this.f153355e = b0Var;
    }

    @Override // cv3.f, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        b0 b0Var = this.f153355e;
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$4$1");
        try {
            i0 i0Var = b0Var.f153357d;
            i0 i0Var2 = b0Var.f153357d;
            i0Var.f153388l.setVisibility(4);
            SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUIA = i0.a(i0Var2);
            snsAdNativeLandingPagesUIA.getClass();
            SnsMethodCalculate.markStartTimeMs("getRootView", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            FrameLayout frameLayout = snsAdNativeLandingPagesUIA.F1;
            SnsMethodCalculate.markEndTimeMs("getRootView", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            if (frameLayout != null) {
                m2.j("AdLandingPageEggCardHelper", "removeView LongPressAnimView", null);
                frameLayout.removeView(i0Var2.f153388l);
            }
        } catch (Throwable th6) {
            m2.e("AdLandingPageEggCardHelper", "remove LongPressAnimView, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$4$1");
    }
}
