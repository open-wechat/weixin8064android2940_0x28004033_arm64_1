package ly3;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes4.dex */
public class n0 extends w {

    /* renamed from: c, reason: collision with root package name */
    public final AnimatorSet f301375c;

    public n0(MMActivity mMActivity, vu3.d dVar) {
        try {
            int i16 = dVar.T.f386201a;
            this.f301405a = mMActivity;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new j0(this, dVar));
            valueAnimatorOfFloat.setDuration(400L);
            valueAnimatorOfFloat.addListener(new k0(this, dVar));
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat2.addUpdateListener(new l0(this, dVar));
            valueAnimatorOfFloat2.setDuration(100L);
            valueAnimatorOfFloat2.setStartDelay(300L);
            AnimatorSet animatorSet = new AnimatorSet();
            this.f301375c = animatorSet;
            animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
            animatorSet.addListener(new m0(this, dVar));
        } catch (Throwable th6) {
            m2.e("MicroMsg.FullCardAnim.back", "init exp=" + th6.toString(), null);
        }
    }

    @Override // ly3.w
    public void a(long j16) {
        SnsMethodCalculate.markStartTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.animation.timeline.FullCardAdBackAnimationNew");
        AnimatorSet animatorSet = this.f301375c;
        if (animatorSet != null && !animatorSet.isStarted()) {
            animatorSet.setStartDelay(j16);
            animatorSet.start();
        }
        SnsMethodCalculate.markEndTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.animation.timeline.FullCardAdBackAnimationNew");
    }
}
