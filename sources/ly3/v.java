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
public class v extends y {

    /* renamed from: c, reason: collision with root package name */
    public final uu3.p0 f301400c;

    /* renamed from: d, reason: collision with root package name */
    public final m2 f301401d;

    /* renamed from: e, reason: collision with root package name */
    public final AnimatorSet f301402e;

    public v(MMActivity mMActivity, BaseTimeLineItem.BaseViewHolder baseViewHolder) {
        this.f301409a = mMActivity;
        uu3.p0 p0Var = (uu3.p0) baseViewHolder;
        this.f301400c = p0Var;
        m2 m2VarI = ((uu3.z0) p0Var.f159379m0).I();
        this.f301401d = m2VarI;
        if (m2VarI == null) {
            return;
        }
        View viewH = m2VarI.H();
        List listI = m2VarI.I();
        if (viewH == null || listI == null) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new r(this, viewH));
        valueAnimatorOfFloat.setDuration(400L);
        valueAnimatorOfFloat.addListener(new s(this));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat2.addUpdateListener(new t(this, listI));
        valueAnimatorOfFloat2.setDuration(100L);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f301402e = animatorSet;
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        animatorSet.addListener(new u(this, viewH, listI));
    }

    public static /* synthetic */ m2 b(v vVar) {
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdDynamicCardClickAnimation");
        m2 m2Var = vVar.f301401d;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdDynamicCardClickAnimation");
        return m2Var;
    }

    @Override // ly3.y
    public void a(long j16) {
        SnsMethodCalculate.markStartTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdDynamicCardClickAnimation");
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdDynamicCardClickAnimation", "error ! do not use this class!", null);
        pw3.p.a("MicroMsg.AdDynamicCardClickAnimation", "useOldAnimation", 8);
        AnimatorSet animatorSet = this.f301402e;
        if (!animatorSet.isStarted()) {
            animatorSet.setStartDelay(j16);
            animatorSet.start();
        }
        SnsMethodCalculate.markEndTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdDynamicCardClickAnimation");
    }
}
