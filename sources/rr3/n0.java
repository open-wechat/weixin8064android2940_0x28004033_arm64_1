package rr3;

import android.animation.Animator;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class n0 extends cv3.f {

    /* renamed from: e */
    public final /* synthetic */ o0 f348797e;

    public n0(o0 o0Var) {
        this.f348797e = o0Var;
    }

    @Override // cv3.f, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        String strB;
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.TimelineRandomPickLayoutCtrl$startTitleChangeAnim$1$a1$1$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        SnsMethodCalculate.markStartTimeMs("access$getMTitleText$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.TimelineRandomPickLayoutCtrl");
        o0 o0Var = this.f348797e;
        TextView textView = o0Var.f348805g;
        SnsMethodCalculate.markEndTimeMs("access$getMTitleText$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.TimelineRandomPickLayoutCtrl");
        if (textView != null) {
            SnsMethodCalculate.markStartTimeMs("access$getMRandomPickCardAdInfo$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.TimelineRandomPickLayoutCtrl");
            r rVar = o0Var.f348813o;
            SnsMethodCalculate.markEndTimeMs("access$getMRandomPickCardAdInfo$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.TimelineRandomPickLayoutCtrl");
            if (rVar == null || (strB = rVar.b()) == null) {
                strB = "";
            }
            textView.setText(strB);
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.TimelineRandomPickLayoutCtrl$startTitleChangeAnim$1$a1$1$1");
    }
}
