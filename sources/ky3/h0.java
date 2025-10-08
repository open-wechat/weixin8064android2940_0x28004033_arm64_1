package ky3;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import ry3.v0;

/* loaded from: classes4.dex */
public class h0 extends j {

    /* renamed from: c, reason: collision with root package name */
    public final v0 f294607c;

    /* renamed from: d, reason: collision with root package name */
    public final AnimatorSet f294608d;

    public h0(MMActivity mMActivity, ry3.v vVar) {
        try {
            this.f294611a = mMActivity;
            this.f294607c = (v0) vVar;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat.addUpdateListener(new d0(this));
            valueAnimatorOfFloat.setDuration(400L);
            valueAnimatorOfFloat.addListener(new e0(this));
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat2.addUpdateListener(new f0(this));
            valueAnimatorOfFloat2.setDuration(100L);
            AnimatorSet animatorSet = new AnimatorSet();
            this.f294608d = animatorSet;
            animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
            animatorSet.addListener(new g0(this));
        } catch (Throwable th6) {
            m2.e("MicroMsg.SphereCardAdDetailClickAnimation", "init exp=" + th6.toString(), null);
        }
    }

    public static /* synthetic */ v0 b(h0 h0Var) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.animation.detail.SphereCardAdDetailClickAnimation");
        v0 v0Var = h0Var.f294607c;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.animation.detail.SphereCardAdDetailClickAnimation");
        return v0Var;
    }

    @Override // ky3.j
    public void a(long j16) {
        SnsMethodCalculate.markStartTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.animation.detail.SphereCardAdDetailClickAnimation");
        AnimatorSet animatorSet = this.f294608d;
        if (animatorSet != null && !animatorSet.isStarted()) {
            animatorSet.setStartDelay(j16);
            animatorSet.start();
        }
        SnsMethodCalculate.markEndTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.animation.detail.SphereCardAdDetailClickAnimation");
    }
}
