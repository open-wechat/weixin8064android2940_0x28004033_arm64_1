package ky3;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes3.dex */
public class n extends i {

    /* renamed from: c, reason: collision with root package name */
    public final ry3.d0 f294616c;

    /* renamed from: d, reason: collision with root package name */
    public final AnimatorSet f294617d;

    public n(MMActivity mMActivity, ry3.v vVar) {
        this.f294609a = mMActivity;
        this.f294616c = (ry3.d0) vVar;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new k(this));
        valueAnimatorOfFloat.setDuration(400L);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.addUpdateListener(new l(this));
        valueAnimatorOfFloat2.setDuration(100L);
        valueAnimatorOfFloat2.setStartDelay(300L);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f294617d = animatorSet;
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        animatorSet.addListener(new m(this));
    }

    public static /* synthetic */ ry3.d0 b(n nVar) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.animation.detail.CardAdDetailBackAnimation");
        ry3.d0 d0Var = nVar.f294616c;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.animation.detail.CardAdDetailBackAnimation");
        return d0Var;
    }

    @Override // ky3.i
    public void a(long j16) {
        SnsMethodCalculate.markStartTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.animation.detail.CardAdDetailBackAnimation");
        AnimatorSet animatorSet = this.f294617d;
        if (!animatorSet.isStarted()) {
            animatorSet.setStartDelay(j16);
            animatorSet.start();
        }
        SnsMethodCalculate.markEndTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.animation.detail.CardAdDetailBackAnimation");
    }
}
