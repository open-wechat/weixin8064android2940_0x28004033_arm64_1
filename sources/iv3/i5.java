package iv3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes4.dex */
public final class i5 implements s65.u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c6 f272834a;

    public i5(c6 c6Var) {
        this.f272834a = c6Var;
    }

    @Override // s65.u1
    public void onFlush() {
        SnsMethodCalculate.markStartTimeMs("onFlush", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$mPAGFlushListener$1");
        c6 c6Var = this.f272834a;
        if (c6.B(c6Var) != null) {
            WeImageView weImageViewB = c6.B(c6Var);
            boolean z16 = false;
            if (weImageViewB != null && weImageViewB.getVisibility() == 0) {
                z16 = true;
            }
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.j(c6Var.j(), "mCheerNormalIcon need to be gone", null);
                MMPAGView mMPAGViewC = c6.C(c6Var);
                if (mMPAGViewC != null) {
                    mMPAGViewC.j(this);
                }
                WeImageView weImageViewB2 = c6.B(c6Var);
                if (weImageViewB2 != null) {
                    weImageViewB2.clearAnimation();
                }
                WeImageView weImageViewB3 = c6.B(c6Var);
                if (weImageViewB3 != null) {
                    weImageViewB3.setVisibility(8);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onFlush", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent$mPAGFlushListener$1");
    }
}
