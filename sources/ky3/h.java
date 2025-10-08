package ky3;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import java.util.List;

/* loaded from: classes4.dex */
public class h extends j {

    /* renamed from: c, reason: collision with root package name */
    public final ry3.p f294605c;

    /* renamed from: d, reason: collision with root package name */
    public final AnimatorSet f294606d;

    public h(MMActivity mMActivity, ry3.v vVar) {
        this.f294611a = this.f294611a;
        ry3.p pVar = (ry3.p) vVar;
        this.f294605c = pVar;
        if (pVar.l() == null) {
            return;
        }
        View viewH = pVar.l().H();
        List listI = pVar.l().I();
        if (viewH == null || listI == null) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new e(this, viewH));
        valueAnimatorOfFloat.setDuration(400L);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat2.addUpdateListener(new f(this, listI));
        valueAnimatorOfFloat2.setDuration(100L);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f294606d = animatorSet;
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        animatorSet.addListener(new g(this, viewH, listI));
    }

    @Override // ky3.j
    public void a(long j16) {
        SnsMethodCalculate.markStartTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.animation.detail.AdDetailDynamicCardClickAnimation");
        m2.e("MicroMsg.CardAdDetailClickAnimation", "error ! do not use this class!", null);
        pw3.p.a("MicroMsg.CardAdDetailClickAnimation", "useOldAnimation", 8);
        AnimatorSet animatorSet = this.f294606d;
        if (!animatorSet.isStarted()) {
            animatorSet.setStartDelay(j16);
            animatorSet.start();
        }
        SnsMethodCalculate.markEndTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.animation.detail.AdDetailDynamicCardClickAnimation");
    }
}
