package ki1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.plugin.ball.view.FloatBallView;

/* loaded from: classes13.dex */
public class g1 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FloatBallView f289737d;

    public g1(FloatBallView floatBallView) {
        this.f289737d = floatBallView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        super.onAnimationCancel(animator);
        FloatBallView floatBallView = this.f289737d;
        floatBallView.f88158z1 = false;
        floatBallView.s0();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        FloatBallView floatBallView = this.f289737d;
        floatBallView.f88158z1 = false;
        floatBallView.s0();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        super.onAnimationStart(animator);
        this.f289737d.f88158z1 = true;
    }
}
