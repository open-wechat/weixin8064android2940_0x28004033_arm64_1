package com.tencent.mm.plugin.sns.ui.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.tencent.mm.autogen.events.SnsAdFloatPageLifecycleEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import dl.yu;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class n0 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsAdLandingPageFloatView f161363d;

    public n0(SnsAdLandingPageFloatView snsAdLandingPageFloatView) {
        this.f161363d = snsAdLandingPageFloatView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView$5");
        SnsAdLandingPageFloatView snsAdLandingPageFloatView = this.f161363d;
        View viewA = SnsAdLandingPageFloatView.a(snsAdLandingPageFloatView);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewA, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/widget/SnsAdLandingPageFloatView$5", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewA.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewA, "com/tencent/mm/plugin/sns/ui/widget/SnsAdLandingPageFloatView$5", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        SnsAdLandingPageFloatView.b(snsAdLandingPageFloatView, false);
        SnsAdFloatPageLifecycleEvent snsAdFloatPageLifecycleEvent = new SnsAdFloatPageLifecycleEvent();
        String strC = SnsAdLandingPageFloatView.c(snsAdLandingPageFloatView);
        yu yuVar = snsAdFloatPageLifecycleEvent.f52132g;
        yuVar.f214681a = strC;
        yuVar.f214682b = 123;
        snsAdFloatPageLifecycleEvent.e();
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView$5");
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView$5");
        SnsAdLandingPageFloatView snsAdLandingPageFloatView = this.f161363d;
        SnsAdLandingPageFloatView.b(snsAdLandingPageFloatView, true);
        SnsMethodCalculate.markStartTimeMs("access$302", "com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView");
        SnsMethodCalculate.markEndTimeMs("access$302", "com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView");
        snsAdLandingPageFloatView.g();
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView");
        if (snsAdLandingPageFloatView.f160964f != null && !snsAdLandingPageFloatView.f160970o) {
            snsAdLandingPageFloatView.f160970o = true;
            snsAdLandingPageFloatView.f160966h.I();
        }
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView");
        SnsAdFloatPageLifecycleEvent snsAdFloatPageLifecycleEvent = new SnsAdFloatPageLifecycleEvent();
        String strC = SnsAdLandingPageFloatView.c(snsAdLandingPageFloatView);
        yu yuVar = snsAdFloatPageLifecycleEvent.f52132g;
        yuVar.f214681a = strC;
        yuVar.f214682b = 122;
        snsAdFloatPageLifecycleEvent.e();
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.widget.SnsAdLandingPageFloatView$5");
    }
}
