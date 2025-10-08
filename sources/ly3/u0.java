package ly3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class u0 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ vu3.d f301398d;

    /* renamed from: e */
    public final /* synthetic */ v0 f301399e;

    public u0(v0 v0Var, vu3.d dVar) {
        this.f301399e = v0Var;
        this.f301398d = dVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.animation.timeline.FullCardAdSimpleTwistClickAnimationNew$2");
        this.f301399e.b();
        x xVar = this.f301399e.f301410b;
        if (xVar != null) {
            xVar.onAnimationEnd();
        }
        this.f301398d.T.f386204d = false;
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.animation.timeline.FullCardAdSimpleTwistClickAnimationNew$2");
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.animation.timeline.FullCardAdSimpleTwistClickAnimationNew$2");
        x xVar = this.f301399e.f301410b;
        if (xVar != null) {
            xVar.onAnimationStart();
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.animation.timeline.FullCardAdSimpleTwistClickAnimationNew$2");
    }
}
