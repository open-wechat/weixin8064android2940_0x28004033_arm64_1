package ly3;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes4.dex */
public class n1 extends y {

    /* renamed from: c, reason: collision with root package name */
    public final com.tencent.mm.plugin.sns.ui.item.r0 f301376c;

    /* renamed from: d, reason: collision with root package name */
    public final AnimatorSet f301377d;

    public n1(MMActivity mMActivity, BaseTimeLineItem.BaseViewHolder baseViewHolder) {
        try {
            this.f301409a = mMActivity;
            this.f301376c = (com.tencent.mm.plugin.sns.ui.item.r0) baseViewHolder;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat.addUpdateListener(new j1(this));
            valueAnimatorOfFloat.setDuration(400L);
            valueAnimatorOfFloat.addListener(new k1(this));
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat2.addUpdateListener(new l1(this));
            valueAnimatorOfFloat2.setDuration(100L);
            AnimatorSet animatorSet = new AnimatorSet();
            this.f301377d = animatorSet;
            animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
            animatorSet.addListener(new m1(this));
        } catch (Throwable th6) {
            m2.e("MicroMsg.SphereCardAdClickAnimation", "init exp=" + th6.toString(), null);
        }
    }

    public static /* synthetic */ com.tencent.mm.plugin.sns.ui.item.r0 b(n1 n1Var) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.animation.timeline.SphereCardAdClickAnimation");
        com.tencent.mm.plugin.sns.ui.item.r0 r0Var = n1Var.f301376c;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.animation.timeline.SphereCardAdClickAnimation");
        return r0Var;
    }

    @Override // ly3.y
    public void a(long j16) {
        SnsMethodCalculate.markStartTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.animation.timeline.SphereCardAdClickAnimation");
        AnimatorSet animatorSet = this.f301377d;
        if (animatorSet != null && !animatorSet.isStarted()) {
            animatorSet.setStartDelay(j16);
            animatorSet.start();
        }
        SnsMethodCalculate.markEndTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.animation.timeline.SphereCardAdClickAnimation");
    }
}
