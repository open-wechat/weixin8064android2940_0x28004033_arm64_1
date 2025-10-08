package ky3;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import ry3.o0;

/* loaded from: classes4.dex */
public class x extends j {

    /* renamed from: c, reason: collision with root package name */
    public final o0 f294629c;

    /* renamed from: d, reason: collision with root package name */
    public final AnimatorSet f294630d;

    public x(MMActivity mMActivity, ry3.v vVar) {
        try {
            this.f294611a = mMActivity;
            this.f294629c = (o0) vVar;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat.addUpdateListener(new v(this));
            valueAnimatorOfFloat.setDuration(400L);
            AnimatorSet animatorSet = new AnimatorSet();
            this.f294630d = animatorSet;
            animatorSet.playTogether(valueAnimatorOfFloat);
            animatorSet.addListener(new w(this));
        } catch (Throwable th6) {
            m2.e("MicroMsg.SlideFullCardItemAdClickAnimation", "init exp=" + th6.toString(), null);
        }
    }

    public static /* synthetic */ o0 b(x xVar) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.animation.detail.SlideFullCardItemAdDetailClickAnimation");
        o0 o0Var = xVar.f294629c;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.animation.detail.SlideFullCardItemAdDetailClickAnimation");
        return o0Var;
    }

    @Override // ky3.j
    public void a(long j16) {
        SnsMethodCalculate.markStartTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.animation.detail.SlideFullCardItemAdDetailClickAnimation");
        AnimatorSet animatorSet = this.f294630d;
        if (animatorSet != null && !animatorSet.isStarted()) {
            animatorSet.setStartDelay(j16);
            animatorSet.start();
        }
        SnsMethodCalculate.markEndTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.animation.detail.SlideFullCardItemAdDetailClickAnimation");
    }
}
