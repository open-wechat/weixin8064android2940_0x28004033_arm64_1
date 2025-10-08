package ky3;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import ry3.o0;

/* loaded from: classes4.dex */
public class u extends i {

    /* renamed from: c, reason: collision with root package name */
    public final o0 f294625c;

    /* renamed from: d, reason: collision with root package name */
    public final AnimatorSet f294626d;

    public u(MMActivity mMActivity, ry3.v vVar) {
        try {
            this.f294609a = mMActivity;
            this.f294625c = (o0) vVar;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new s(this));
            valueAnimatorOfFloat.setDuration(400L);
            AnimatorSet animatorSet = new AnimatorSet();
            this.f294626d = animatorSet;
            animatorSet.playTogether(valueAnimatorOfFloat);
            animatorSet.addListener(new t(this));
        } catch (Throwable th6) {
            m2.e("MicroMsg.SlideFullCardItemAdBackAnimation", "init exp=" + th6.toString(), null);
        }
    }

    public static /* synthetic */ o0 b(u uVar) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.animation.detail.SlideFullCardItemAdDetailBackAnimation");
        o0 o0Var = uVar.f294625c;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.animation.detail.SlideFullCardItemAdDetailBackAnimation");
        return o0Var;
    }

    @Override // ky3.i
    public void a(long j16) {
        SnsMethodCalculate.markStartTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.animation.detail.SlideFullCardItemAdDetailBackAnimation");
        AnimatorSet animatorSet = this.f294626d;
        if (animatorSet != null && !animatorSet.isStarted()) {
            animatorSet.setStartDelay(j16);
            animatorSet.start();
        }
        SnsMethodCalculate.markEndTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.animation.detail.SlideFullCardItemAdDetailBackAnimation");
    }
}
