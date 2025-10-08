package ly3;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes4.dex */
public class z0 extends w {

    /* renamed from: c, reason: collision with root package name */
    public final su3.d f301413c;

    /* renamed from: d, reason: collision with root package name */
    public final AnimatorSet f301414d;

    public z0(MMActivity mMActivity, BaseTimeLineItem.BaseViewHolder baseViewHolder) {
        try {
            this.f301405a = mMActivity;
            this.f301413c = (su3.d) baseViewHolder;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new w0(this));
            valueAnimatorOfFloat.setDuration(400L);
            valueAnimatorOfFloat.addListener(new x0(this));
            AnimatorSet animatorSet = new AnimatorSet();
            this.f301414d = animatorSet;
            animatorSet.playTogether(valueAnimatorOfFloat);
            animatorSet.addListener(new y0(this));
        } catch (Throwable th6) {
            m2.e("MicroMsg.SlideFullCardItemAdBackAnimation", "init exp=" + th6.toString(), null);
        }
    }

    public static /* synthetic */ su3.d b(z0 z0Var) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.animation.timeline.SlideFullCardItemAdBackAnimation");
        su3.d dVar = z0Var.f301413c;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.animation.timeline.SlideFullCardItemAdBackAnimation");
        return dVar;
    }

    @Override // ly3.w
    public void a(long j16) {
        SnsMethodCalculate.markStartTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.animation.timeline.SlideFullCardItemAdBackAnimation");
        AnimatorSet animatorSet = this.f301414d;
        if (animatorSet != null && !animatorSet.isStarted()) {
            animatorSet.setStartDelay(j16);
            animatorSet.start();
        }
        SnsMethodCalculate.markEndTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.animation.timeline.SlideFullCardItemAdBackAnimation");
    }
}
