package ly3;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes4.dex */
public class s0 extends y {

    /* renamed from: c, reason: collision with root package name */
    public final AnimatorSet f301392c;

    public s0(MMActivity mMActivity, vu3.d dVar) {
        try {
            int i16 = dVar.T.f386201a;
            this.f301409a = mMActivity;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat.addUpdateListener(new o0(this, dVar));
            valueAnimatorOfFloat.setDuration(400L);
            valueAnimatorOfFloat.addListener(new p0(this, dVar));
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat2.addUpdateListener(new q0(this, dVar));
            valueAnimatorOfFloat2.setDuration(100L);
            AnimatorSet animatorSet = new AnimatorSet();
            this.f301392c = animatorSet;
            animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
            animatorSet.addListener(new r0(this, dVar));
        } catch (Throwable th6) {
            m2.e("MicroMsg.FullCardAnim.click", "init exp=" + th6.toString(), null);
        }
    }

    @Override // ly3.y
    public void a(long j16) {
        SnsMethodCalculate.markStartTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.animation.timeline.FullCardAdClickAnimationNew");
        AnimatorSet animatorSet = this.f301392c;
        if (animatorSet != null && !animatorSet.isStarted()) {
            animatorSet.setStartDelay(j16);
            animatorSet.start();
        }
        SnsMethodCalculate.markEndTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.animation.timeline.FullCardAdClickAnimationNew");
    }
}
