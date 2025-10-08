package iv3;

import android.animation.ValueAnimator;
import android.content.res.Resources;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class n3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d4 f272912d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3(d4 d4Var) {
        super(1);
        this.f272912d = d4Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$startAnim$2");
        Throwable th6 = (Throwable) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$startAnim$2");
        SnsMethodCalculate.markStartTimeMs("access$setHoldingAnimState$p", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        d4 d4Var = this.f272912d;
        d4Var.f272761J = false;
        SnsMethodCalculate.markEndTimeMs("access$setHoldingAnimState$p", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        ValueAnimator valueAnimatorR = d4Var.R();
        if (valueAnimatorR != null) {
            valueAnimatorR.cancel();
        }
        ValueAnimator valueAnimatorK = d4Var.K();
        if (valueAnimatorK != null) {
            valueAnimatorK.cancel();
        }
        ValueAnimator valueAnimatorJ = d4Var.J();
        if (valueAnimatorJ != null) {
            valueAnimatorJ.cancel();
        }
        d4.a0(d4Var, null, 1, null);
        com.tencent.mm.sdk.platformtools.m2.j(d4Var.j(), "startAnim end " + th6, null);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$startAnim$2");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$startAnim$2");
        return f0Var;
    }
}
