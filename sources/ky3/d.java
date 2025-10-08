package ky3;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import java.util.List;

/* loaded from: classes4.dex */
public class d extends i {

    /* renamed from: c, reason: collision with root package name */
    public final ry3.p f294595c;

    /* renamed from: d, reason: collision with root package name */
    public final AnimatorSet f294596d;

    public d(MMActivity mMActivity, ry3.v vVar) {
        this.f294609a = mMActivity;
        ry3.p pVar = (ry3.p) vVar;
        this.f294595c = pVar;
        if (pVar.l() == null) {
            return;
        }
        View viewH = pVar.l().H();
        List listI = pVar.l().I();
        if (viewH == null || listI == null) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new a(this, viewH));
        valueAnimatorOfFloat.setDuration(400L);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.addUpdateListener(new b(this, listI));
        valueAnimatorOfFloat2.setDuration(100L);
        valueAnimatorOfFloat2.setStartDelay(300L);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f294596d = animatorSet;
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        animatorSet.addListener(new c(this, listI, viewH));
    }

    @Override // ky3.i
    public void a(long j16) {
        SnsMethodCalculate.markStartTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.animation.detail.AdDetailDynamicCardBackAnimation");
        m2.e("MicroMsg.CardAdDetailBackAnimation", "error ! do not use this class!", null);
        pw3.p.a("MicroMsg.CardAdDetailBackAnimation", "useOldAnimation", 8);
        AnimatorSet animatorSet = this.f294596d;
        if (!animatorSet.isStarted()) {
            animatorSet.setStartDelay(j16);
            animatorSet.start();
        }
        SnsMethodCalculate.markEndTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.animation.detail.AdDetailDynamicCardBackAnimation");
    }
}
