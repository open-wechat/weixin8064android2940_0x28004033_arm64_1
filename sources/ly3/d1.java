package ly3;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes4.dex */
public class d1 extends y {

    /* renamed from: c, reason: collision with root package name */
    public final su3.d f301335c;

    /* renamed from: d, reason: collision with root package name */
    public final AnimatorSet f301336d;

    public d1(MMActivity mMActivity, BaseTimeLineItem.BaseViewHolder baseViewHolder) {
        try {
            this.f301409a = mMActivity;
            this.f301335c = (su3.d) baseViewHolder;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat.addUpdateListener(new a1(this));
            valueAnimatorOfFloat.setDuration(400L);
            valueAnimatorOfFloat.addListener(new b1(this));
            AnimatorSet animatorSet = new AnimatorSet();
            this.f301336d = animatorSet;
            animatorSet.playTogether(valueAnimatorOfFloat);
            animatorSet.addListener(new c1(this));
        } catch (Throwable th6) {
            m2.e("MicroMsg.SlideFullCardItemAdClickAnimation", "init exp=" + th6.toString(), null);
        }
    }

    public static /* synthetic */ su3.d b(d1 d1Var) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.animation.timeline.SlideFullCardItemAdClickAnimation");
        su3.d dVar = d1Var.f301335c;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.animation.timeline.SlideFullCardItemAdClickAnimation");
        return dVar;
    }

    @Override // ly3.y
    public void a(long j16) {
        SnsMethodCalculate.markStartTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.animation.timeline.SlideFullCardItemAdClickAnimation");
        AnimatorSet animatorSet = this.f301336d;
        if (animatorSet != null && !animatorSet.isStarted()) {
            animatorSet.setStartDelay(j16);
            animatorSet.start();
        }
        SnsMethodCalculate.markEndTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.animation.timeline.SlideFullCardItemAdClickAnimation");
    }
}
