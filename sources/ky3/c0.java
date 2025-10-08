package ky3;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import ry3.v0;

/* loaded from: classes4.dex */
public class c0 extends i {

    /* renamed from: c, reason: collision with root package name */
    public final v0 f294593c;

    /* renamed from: d, reason: collision with root package name */
    public final AnimatorSet f294594d;

    public c0(MMActivity mMActivity, ry3.v vVar) {
        try {
            this.f294609a = mMActivity;
            this.f294593c = (v0) vVar;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new y(this));
            valueAnimatorOfFloat.setDuration(400L);
            valueAnimatorOfFloat.addListener(new z(this));
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat2.addUpdateListener(new a0(this));
            valueAnimatorOfFloat2.setDuration(100L);
            valueAnimatorOfFloat2.setStartDelay(300L);
            AnimatorSet animatorSet = new AnimatorSet();
            this.f294594d = animatorSet;
            animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
            animatorSet.addListener(new b0(this));
        } catch (Throwable th6) {
            m2.e("MicroMsg.SphereCardAdDetailBackAnimation", "init exp=" + th6.toString(), null);
        }
    }

    public static /* synthetic */ v0 b(c0 c0Var) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.animation.detail.SphereCardAdDetailBackAnimation");
        v0 v0Var = c0Var.f294593c;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.animation.detail.SphereCardAdDetailBackAnimation");
        return v0Var;
    }

    @Override // ky3.i
    public void a(long j16) {
        SnsMethodCalculate.markStartTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.animation.detail.SphereCardAdDetailBackAnimation");
        AnimatorSet animatorSet = this.f294594d;
        if (animatorSet != null && !animatorSet.isStarted()) {
            animatorSet.setStartDelay(j16);
            animatorSet.start();
        }
        SnsMethodCalculate.markEndTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.animation.detail.SphereCardAdDetailBackAnimation");
    }
}
