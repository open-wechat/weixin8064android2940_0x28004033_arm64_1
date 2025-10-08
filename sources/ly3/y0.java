package ly3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class y0 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f301411d;

    public y0(z0 z0Var) {
        this.f301411d = z0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.animation.timeline.SlideFullCardItemAdBackAnimation$3");
        m2.j("MicroMsg.SlideFullCardItemAdBackAnimation", "onAnimation end", null);
        z0.b(this.f301411d).J0.setScaleX(1.0f);
        z0.b(this.f301411d).J0.setScaleY(1.0f);
        z0.b(this.f301411d).J0.setAlpha(1.0f);
        x xVar = this.f301411d.f301406b;
        if (xVar != null) {
            xVar.onAnimationEnd();
        }
        z0.b(this.f301411d).f159399w0 = false;
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.animation.timeline.SlideFullCardItemAdBackAnimation$3");
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.animation.timeline.SlideFullCardItemAdBackAnimation$3");
        m2.j("MicroMsg.SlideFullCardItemAdBackAnimation", "onAnimation start", null);
        x xVar = this.f301411d.f301406b;
        if (xVar != null) {
            xVar.onAnimationStart();
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.animation.timeline.SlideFullCardItemAdBackAnimation$3");
    }
}
