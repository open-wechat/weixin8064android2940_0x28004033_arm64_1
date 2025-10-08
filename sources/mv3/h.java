package mv3;

import android.animation.Animator;
import com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class h extends cv3.f {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AnimLabelView f307339e;

    public h(AnimLabelView animLabelView) {
        this.f307339e = animLabelView;
    }

    @Override // cv3.f, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelView$startContentDisappearAnim$1$1");
        o.g(animation, "animation");
        int i16 = AnimLabelView.f153724r;
        SnsMethodCalculate.markStartTimeMs("access$getTAG$p", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelView");
        AnimLabelView animLabelView = this.f307339e;
        String str = animLabelView.f153725d;
        SnsMethodCalculate.markEndTimeMs("access$getTAG$p", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelView");
        if (!this.f206450d) {
            SnsMethodCalculate.markStartTimeMs("access$getMContentDisappearListener$p", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelView");
            cv3.f fVar = animLabelView.f153735q;
            SnsMethodCalculate.markEndTimeMs("access$getMContentDisappearListener$p", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelView");
            if (fVar != null) {
                fVar.onAnimationEnd(animation);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelView$startContentDisappearAnim$1$1");
    }
}
