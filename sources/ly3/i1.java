package ly3;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes4.dex */
public class i1 extends w {

    /* renamed from: c, reason: collision with root package name */
    public final com.tencent.mm.plugin.sns.ui.item.r0 f301354c;

    /* renamed from: d, reason: collision with root package name */
    public final AnimatorSet f301355d;

    public i1(MMActivity mMActivity, BaseTimeLineItem.BaseViewHolder baseViewHolder) {
        try {
            this.f301405a = mMActivity;
            this.f301354c = (com.tencent.mm.plugin.sns.ui.item.r0) baseViewHolder;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new e1(this));
            valueAnimatorOfFloat.setDuration(400L);
            valueAnimatorOfFloat.addListener(new f1(this));
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat2.addUpdateListener(new g1(this));
            valueAnimatorOfFloat2.setDuration(100L);
            valueAnimatorOfFloat2.setStartDelay(300L);
            AnimatorSet animatorSet = new AnimatorSet();
            this.f301355d = animatorSet;
            animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
            animatorSet.addListener(new h1(this));
        } catch (Throwable th6) {
            m2.e("MicroMsg.SphereCardAdBackAnimation", "init exp=" + th6.toString(), null);
        }
    }

    public static /* synthetic */ com.tencent.mm.plugin.sns.ui.item.r0 b(i1 i1Var) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.animation.timeline.SphereCardAdBackAnimation");
        com.tencent.mm.plugin.sns.ui.item.r0 r0Var = i1Var.f301354c;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.animation.timeline.SphereCardAdBackAnimation");
        return r0Var;
    }

    @Override // ly3.w
    public void a(long j16) {
        SnsMethodCalculate.markStartTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.animation.timeline.SphereCardAdBackAnimation");
        AnimatorSet animatorSet = this.f301355d;
        if (animatorSet != null && !animatorSet.isStarted()) {
            animatorSet.setStartDelay(j16);
            animatorSet.start();
        }
        SnsMethodCalculate.markEndTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.animation.timeline.SphereCardAdBackAnimation");
    }
}
