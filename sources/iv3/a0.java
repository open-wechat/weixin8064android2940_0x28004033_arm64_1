package iv3;

import android.content.res.Resources;
import android.view.ViewGroup;
import com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class a0 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q1 f272692d;

    public a0(q1 q1Var) {
        this.f272692d = q1Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) throws Resources.NotFoundException {
        Boolean boolValueOf;
        SnsMethodCalculate.markStartTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$bindComponentModel$3$1");
        m mVar = (m) obj;
        SnsMethodCalculate.markStartTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$bindComponentModel$3$1");
        q1 q1Var = this.f272692d;
        String strJ = q1Var.j();
        StringBuilder sb6 = new StringBuilder("continuousLikeStateFlow collect = ");
        if (mVar != null) {
            SnsMethodCalculate.markStartTimeMs("isLike", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$LikeState");
            SnsMethodCalculate.markEndTimeMs("isLike", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$LikeState");
            boolValueOf = Boolean.valueOf(mVar.f272874a);
        } else {
            boolValueOf = null;
        }
        sb6.append(boolValueOf);
        sb6.append(' ');
        sb6.append(mVar != null ? Boolean.valueOf(mVar.b()) : null);
        sb6.append(' ');
        sb6.append(mVar != null ? Boolean.valueOf(mVar.a()) : null);
        com.tencent.mm.sdk.platformtools.m2.j(strJ, sb6.toString(), null);
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (mVar == null) {
            ViewGroup viewGroupO = q1Var.O();
            if (viewGroupO != null) {
                viewGroupO.setVisibility(0);
            }
            ViewGroup viewGroupQ = q1Var.Q();
            if (viewGroupQ != null) {
                viewGroupQ.setVisibility(4);
            }
            ViewGroup viewGroupM = q1Var.M();
            if (viewGroupM != null) {
                viewGroupM.setVisibility(4);
            }
            SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$bindComponentModel$3$1");
        } else {
            if (mVar.b()) {
                ViewGroup viewGroupO2 = q1Var.O();
                if (viewGroupO2 != null) {
                    viewGroupO2.setVisibility(0);
                }
                ViewGroup viewGroupQ2 = q1Var.Q();
                if (viewGroupQ2 != null) {
                    viewGroupQ2.setVisibility(4);
                }
                ViewGroup viewGroupM2 = q1Var.M();
                if (viewGroupM2 != null) {
                    viewGroupM2.setVisibility(4);
                }
            } else if (mVar.a()) {
                ViewGroup viewGroupO3 = q1Var.O();
                if (viewGroupO3 != null) {
                    viewGroupO3.setVisibility(4);
                }
                ViewGroup viewGroupQ3 = q1Var.Q();
                if (viewGroupQ3 != null) {
                    viewGroupQ3.setVisibility(0);
                }
                ViewGroup viewGroupM3 = q1Var.M();
                if (viewGroupM3 != null) {
                    viewGroupM3.setVisibility(4);
                }
            } else {
                q1.X(q1Var, null, 1, null);
                AdSocialAttitudeView adSocialAttitudeViewK = q1Var.K();
                if (adSocialAttitudeViewK != null) {
                    adSocialAttitudeViewK.setPendingFillItem(false);
                }
                AdSocialAttitudeView adSocialAttitudeViewK2 = q1Var.K();
                if (adSocialAttitudeViewK2 != null) {
                    adSocialAttitudeViewK2.p();
                }
            }
            SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$bindComponentModel$3$1");
        }
        SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$bindComponentModel$3$1");
        return f0Var;
    }
}
