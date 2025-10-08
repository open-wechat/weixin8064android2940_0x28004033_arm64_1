package ly3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class c0 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f301327d;

    public c0(d0 d0Var) {
        this.f301327d = d0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.animation.timeline.CardAdBackAnimation$4");
        m2.j("MicroMsg.CardAdBackAnimation", "onAnimation end", null);
        d0.b(this.f301327d).I0.setScaleX(1.0f);
        d0.b(this.f301327d).I0.setScaleY(1.0f);
        d0.b(this.f301327d).I0.setAlpha(1.0f);
        d0.b(this.f301327d).J0.setAlpha(1.0f);
        x xVar = this.f301327d.f301406b;
        if (xVar != null) {
            xVar.onAnimationEnd();
        }
        d0.b(this.f301327d).f159399w0 = false;
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.animation.timeline.CardAdBackAnimation$4");
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.animation.timeline.CardAdBackAnimation$4");
        m2.j("MicroMsg.CardAdBackAnimation", "onAnimation start", null);
        d0 d0Var = this.f301327d;
        d0.b(d0Var).J0.setAlpha(0.0f);
        x xVar = d0Var.f301406b;
        if (xVar != null) {
            xVar.onAnimationStart();
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.animation.timeline.CardAdBackAnimation$4");
    }
}
