package ly3;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes4.dex */
public class i0 extends y {

    /* renamed from: c, reason: collision with root package name */
    public final com.tencent.mm.plugin.sns.ui.item.m f301352c;

    /* renamed from: d, reason: collision with root package name */
    public final AnimatorSet f301353d;

    public i0(MMActivity mMActivity, BaseTimeLineItem.BaseViewHolder baseViewHolder) {
        this.f301409a = mMActivity;
        this.f301352c = (com.tencent.mm.plugin.sns.ui.item.m) baseViewHolder;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new e0(this));
        valueAnimatorOfFloat.setDuration(400L);
        valueAnimatorOfFloat.addListener(new f0(this));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat2.addUpdateListener(new g0(this));
        valueAnimatorOfFloat2.setDuration(100L);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f301353d = animatorSet;
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        animatorSet.addListener(new h0(this));
    }

    public static /* synthetic */ com.tencent.mm.plugin.sns.ui.item.m b(i0 i0Var) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.animation.timeline.CardAdClickAnimation");
        com.tencent.mm.plugin.sns.ui.item.m mVar = i0Var.f301352c;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.animation.timeline.CardAdClickAnimation");
        return mVar;
    }

    @Override // ly3.y
    public void a(long j16) {
        SnsMethodCalculate.markStartTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.animation.timeline.CardAdClickAnimation");
        AnimatorSet animatorSet = this.f301353d;
        if (!animatorSet.isStarted()) {
            animatorSet.setStartDelay(j16);
            animatorSet.start();
        }
        SnsMethodCalculate.markEndTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.animation.timeline.CardAdClickAnimation");
    }
}
