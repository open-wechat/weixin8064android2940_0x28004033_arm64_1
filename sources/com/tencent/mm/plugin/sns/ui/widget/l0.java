package com.tencent.mm.plugin.sns.ui.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.autogen.events.SnsAdFloatPageLifecycleEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import dl.yu;

/* loaded from: classes4.dex */
public class l0 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsAdLandingPageFloatView f161334d;

    public l0(SnsAdLandingPageFloatView snsAdLandingPageFloatView) {
        this.f161334d = snsAdLandingPageFloatView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView$3");
        SnsAdLandingPageFloatView snsAdLandingPageFloatView = this.f161334d;
        SnsAdLandingPageFloatView.b(snsAdLandingPageFloatView, false);
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView");
        if (snsAdLandingPageFloatView.f160965g != null) {
            snsAdLandingPageFloatView.f160966h.H();
            snsAdLandingPageFloatView.post(new p0(snsAdLandingPageFloatView));
        }
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView");
        SnsAdFloatPageLifecycleEvent snsAdFloatPageLifecycleEvent = new SnsAdFloatPageLifecycleEvent();
        String strC = SnsAdLandingPageFloatView.c(snsAdLandingPageFloatView);
        yu yuVar = snsAdFloatPageLifecycleEvent.f52132g;
        yuVar.f214681a = strC;
        yuVar.f214682b = 121;
        snsAdFloatPageLifecycleEvent.e();
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView$3");
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView$3");
        SnsAdLandingPageFloatView snsAdLandingPageFloatView = this.f161334d;
        SnsAdLandingPageFloatView.b(snsAdLandingPageFloatView, true);
        SnsAdFloatPageLifecycleEvent snsAdFloatPageLifecycleEvent = new SnsAdFloatPageLifecycleEvent();
        String strC = SnsAdLandingPageFloatView.c(snsAdLandingPageFloatView);
        yu yuVar = snsAdFloatPageLifecycleEvent.f52132g;
        yuVar.f214681a = strC;
        yuVar.f214682b = 120;
        snsAdFloatPageLifecycleEvent.e();
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView$3");
    }
}
