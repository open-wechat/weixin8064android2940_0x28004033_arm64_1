package ly3;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes4.dex */
public class d0 extends w {

    /* renamed from: c, reason: collision with root package name */
    public final com.tencent.mm.plugin.sns.ui.item.m f301333c;

    /* renamed from: d, reason: collision with root package name */
    public final AnimatorSet f301334d;

    public d0(MMActivity mMActivity, BaseTimeLineItem.BaseViewHolder baseViewHolder) {
        this.f301405a = mMActivity;
        this.f301333c = (com.tencent.mm.plugin.sns.ui.item.m) baseViewHolder;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new z(this));
        valueAnimatorOfFloat.setDuration(400L);
        valueAnimatorOfFloat.addListener(new a0(this));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.addUpdateListener(new b0(this));
        valueAnimatorOfFloat2.setDuration(100L);
        valueAnimatorOfFloat2.setStartDelay(300L);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f301334d = animatorSet;
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        animatorSet.addListener(new c0(this));
    }

    public static /* synthetic */ com.tencent.mm.plugin.sns.ui.item.m b(d0 d0Var) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.animation.timeline.CardAdBackAnimation");
        com.tencent.mm.plugin.sns.ui.item.m mVar = d0Var.f301333c;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.animation.timeline.CardAdBackAnimation");
        return mVar;
    }

    @Override // ly3.w
    public void a(long j16) {
        SnsMethodCalculate.markStartTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.animation.timeline.CardAdBackAnimation");
        AnimatorSet animatorSet = this.f301334d;
        if (!animatorSet.isStarted()) {
            animatorSet.setStartDelay(j16);
            animatorSet.start();
        }
        SnsMethodCalculate.markEndTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.animation.timeline.CardAdBackAnimation");
    }
}
