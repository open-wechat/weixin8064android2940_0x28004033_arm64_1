package bu3;

import android.view.View;
import bv3.u0;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class m extends au3.a {
    public m(AdClickActionInfo adClickActionInfo) {
        this.f9308a = adClickActionInfo;
    }

    @Override // au3.a
    public boolean c(View view, int i16, SnsInfo snsInfo, AdClickActionInfo adClickActionInfo, zt3.d dVar) {
        SnsMethodCalculate.markStartTimeMs("doClick", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderTopicActionButtonClick");
        if (snsInfo == null || adClickActionInfo == null || view == null) {
            m2.s("SnsAd.FinderTopicActionButton", "the input param is invalid!!!", null);
            SnsMethodCalculate.markEndTimeMs("doClick", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderTopicActionButtonClick");
            return false;
        }
        boolean zA = fr3.i.a(view.getContext(), adClickActionInfo.f152828e0, adClickActionInfo.f152830f0, snsInfo, 6);
        if (zA && dVar != null) {
            u0.a((SnsAdClick) dVar.a("snsAdClick", null), 46);
        }
        SnsMethodCalculate.markEndTimeMs("doClick", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdFinderTopicActionButtonClick");
        return zA;
    }
}
