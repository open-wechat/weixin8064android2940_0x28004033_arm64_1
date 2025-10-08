package ky3;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes3.dex */
public class r extends j {

    /* renamed from: c, reason: collision with root package name */
    public final ry3.d0 f294621c;

    /* renamed from: d, reason: collision with root package name */
    public final AnimatorSet f294622d;

    public r(MMActivity mMActivity, ry3.v vVar) {
        this.f294611a = this.f294611a;
        this.f294621c = (ry3.d0) vVar;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new o(this));
        valueAnimatorOfFloat.setDuration(400L);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat2.addUpdateListener(new p(this));
        valueAnimatorOfFloat2.setDuration(100L);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f294622d = animatorSet;
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        animatorSet.addListener(new q(this));
    }

    public static /* synthetic */ ry3.d0 b(r rVar) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.animation.detail.CardAdDetailClickAnimation");
        ry3.d0 d0Var = rVar.f294621c;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.animation.detail.CardAdDetailClickAnimation");
        return d0Var;
    }

    @Override // ky3.j
    public void a(long j16) {
        SnsMethodCalculate.markStartTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.animation.detail.CardAdDetailClickAnimation");
        AnimatorSet animatorSet = this.f294622d;
        if (!animatorSet.isStarted()) {
            animatorSet.setStartDelay(j16);
            animatorSet.start();
        }
        SnsMethodCalculate.markEndTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.animation.detail.CardAdDetailClickAnimation");
    }
}
