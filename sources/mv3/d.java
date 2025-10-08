package mv3;

import android.animation.Animator;
import com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class d extends cv3.f {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f307322e;

    public d(e eVar) {
        this.f307322e = eVar;
    }

    @Override // cv3.f, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelCtrl$startOutViewDisappearAnim$1$1");
        o.g(animation, "animation");
        if (!this.f206450d) {
            SnsMethodCalculate.markStartTimeMs("access$getMLabelView$p", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelCtrl");
            AnimLabelView animLabelView = this.f307322e.f307329f;
            SnsMethodCalculate.markEndTimeMs("access$getMLabelView$p", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelCtrl");
            animLabelView.a();
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.animlabel.AnimLabelCtrl$startOutViewDisappearAnim$1$1");
    }
}
