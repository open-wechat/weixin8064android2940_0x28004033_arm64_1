package mv3;

import android.animation.Animator;
import com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class f extends cv3.f {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AnimLabelView f307337e;

    public f(AnimLabelView animLabelView) {
        this.f307337e = animLabelView;
    }

    @Override // cv3.f, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelView$startArrowAnim$1$1");
        o.g(animation, "animation");
        int i16 = AnimLabelView.f153724r;
        SnsMethodCalculate.markStartTimeMs("access$getTAG$p", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelView");
        String str = this.f307337e.f153725d;
        SnsMethodCalculate.markEndTimeMs("access$getTAG$p", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelView");
        if (!this.f206450d) {
            animation.start();
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelView$startArrowAnim$1$1");
    }
}
