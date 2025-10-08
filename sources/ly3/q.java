package ly3;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;
import java.util.List;
import uu3.m2;

/* loaded from: classes4.dex */
public class q extends w {

    /* renamed from: c, reason: collision with root package name */
    public final uu3.p0 f301385c;

    /* renamed from: d, reason: collision with root package name */
    public final AnimatorSet f301386d;

    public q(MMActivity mMActivity, BaseTimeLineItem.BaseViewHolder baseViewHolder) {
        this.f301405a = mMActivity;
        uu3.p0 p0Var = (uu3.p0) baseViewHolder;
        this.f301385c = p0Var;
        m2 m2VarI = ((uu3.z0) p0Var.f159379m0).I();
        if (m2VarI == null) {
            return;
        }
        View viewH = m2VarI.H();
        List listI = m2VarI.I();
        if (viewH == null || listI == null) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new m(this, viewH));
        valueAnimatorOfFloat.setDuration(400L);
        valueAnimatorOfFloat.addListener(new n(this));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.addUpdateListener(new o(this, listI));
        valueAnimatorOfFloat2.setDuration(100L);
        valueAnimatorOfFloat2.setStartDelay(300L);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f301386d = animatorSet;
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        animatorSet.addListener(new p(this, listI, viewH));
    }

    @Override // ly3.w
    public void a(long j16) {
        SnsMethodCalculate.markStartTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdDynamicCardBackAnimation");
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdDynamicCardBackAnimation", "error ! do not use this class!", null);
        pw3.p.a("MicroMsg.AdDynamicCardBackAnimation", "useOldAnimation", 8);
        AnimatorSet animatorSet = this.f301386d;
        if (!animatorSet.isStarted()) {
            animatorSet.setStartDelay(j16);
            animatorSet.start();
        }
        SnsMethodCalculate.markEndTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdDynamicCardBackAnimation");
    }
}
