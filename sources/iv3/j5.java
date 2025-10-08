package iv3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.repairer.config.global.RepairerConfigRfxSnsSwitch;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes4.dex */
public final class j5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c6 f272847d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j5(c6 c6Var) {
        super(0);
        this.f272847d = c6Var;
    }

    @Override // di5.a
    public Object invoke() {
        MMPAGView mMPAGView;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$mPAGView$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$mPAGView$2");
        AdSocialAttitudeView adSocialAttitudeViewD = c6.D(this.f272847d);
        if (adSocialAttitudeViewD == null || (mMPAGView = (MMPAGView) adSocialAttitudeViewD.findViewById(R.id.r4v)) == null) {
            mMPAGView = null;
        } else {
            mMPAGView.o(qy1.d.g().c(new RepairerConfigRfxSnsSwitch()) == 1);
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$mPAGView$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$mPAGView$2");
        return mMPAGView;
    }
}
