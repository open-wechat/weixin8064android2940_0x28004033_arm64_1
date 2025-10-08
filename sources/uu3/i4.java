package uu3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class i4 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f375845d;

    public i4(a1 a1Var) {
        this.f375845d = a1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils$processCustomRepeatAnimation$1$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        a1 a1Var = this.f375845d;
        if (a1Var.c().getAlpha() == 1.0f) {
            a1Var.getClass();
            SnsMethodCalculate.markStartTimeMs("getDynamicViewContext", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AnimationInfo");
            SnsMethodCalculate.markEndTimeMs("getDynamicViewContext", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AnimationInfo");
            int iOptInt = a1Var.d().optInt("click-index");
            d3 d3Var = a1Var.f375687d;
            d3Var.getClass();
            SnsMethodCalculate.markStartTimeMs("setCurrentClickIndex", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
            d3Var.W = iOptInt;
            SnsMethodCalculate.markEndTimeMs("setCurrentClickIndex", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext");
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewUtils$processCustomRepeatAnimation$1$1");
    }
}
