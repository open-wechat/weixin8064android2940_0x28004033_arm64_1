package ly3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class p0 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ vu3.d f301383d;

    /* renamed from: e */
    public final /* synthetic */ s0 f301384e;

    public p0(s0 s0Var, vu3.d dVar) {
        this.f301384e = s0Var;
        this.f301383d = dVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.animation.timeline.FullCardAdClickAnimationNew$2");
        if (!this.f301383d.T.f386204d) {
            this.f301383d.T.f386204d = true;
            SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.animation.timeline.FullCardAdClickAnimationNew$2");
            return;
        }
        m2.j("MicroMsg.FullCardAnim.click", "holder is busy", null);
        s0 s0Var = this.f301384e;
        s0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("endAnimation", "com.tencent.mm.plugin.sns.ui.animation.timeline.FullCardAdClickAnimationNew");
        AnimatorSet animatorSet = s0Var.f301392c;
        if (animatorSet != null) {
            animatorSet.end();
        }
        SnsMethodCalculate.markEndTimeMs("endAnimation", "com.tencent.mm.plugin.sns.ui.animation.timeline.FullCardAdClickAnimationNew");
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.animation.timeline.FullCardAdClickAnimationNew$2");
    }
}
