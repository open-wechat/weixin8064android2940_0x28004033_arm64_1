package rr3;

import android.animation.Animator;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class m0 extends cv3.f {

    /* renamed from: e */
    public final /* synthetic */ o0 f348796e;

    public m0(o0 o0Var) {
        this.f348796e = o0Var;
    }

    @Override // cv3.f, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.TimelineRandomPickLayoutCtrl$startDescChangeAnim$1$1$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        SnsMethodCalculate.markStartTimeMs("access$getMDescInitText$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.TimelineRandomPickLayoutCtrl");
        o0 o0Var = this.f348796e;
        TextView textView = o0Var.f348810l;
        SnsMethodCalculate.markEndTimeMs("access$getMDescInitText$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.TimelineRandomPickLayoutCtrl");
        if (textView != null) {
            textView.setAlpha(1.0f);
        }
        SnsMethodCalculate.markStartTimeMs("access$getMDescInitText$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.TimelineRandomPickLayoutCtrl");
        TextView textView2 = o0Var.f348810l;
        SnsMethodCalculate.markEndTimeMs("access$getMDescInitText$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.TimelineRandomPickLayoutCtrl");
        if (textView2 != null) {
            textView2.setVisibility(4);
        }
        SnsMethodCalculate.markStartTimeMs("access$getMDescText$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.TimelineRandomPickLayoutCtrl");
        TextView textView3 = o0Var.f348811m;
        SnsMethodCalculate.markEndTimeMs("access$getMDescText$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.TimelineRandomPickLayoutCtrl");
        if (textView3 != null) {
            textView3.setAlpha(1.0f);
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.TimelineRandomPickLayoutCtrl$startDescChangeAnim$1$1$1");
    }
}
