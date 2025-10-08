package fu3;

import android.view.View;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import fr3.i;
import uq3.g0;
import zt3.d;

/* loaded from: classes4.dex */
public class a extends eu3.a {
    @Override // eu3.a
    public boolean c(View view, int i16, SnsInfo snsInfo, ADXml aDXml, d dVar) {
        SnsMethodCalculate.markStartTimeMs("doClick", "com.tencent.mm.plugin.sns.ad.timeline.clicker.material.impl.AdFinderTopicMaterialClick");
        g0 g0Var = aDXml.adFinderTopicInfo;
        if (g0Var == null || view == null) {
            m2.s("SnsAd.FinderTopicMaterialClick", "the finder topic info is null!!", null);
            SnsMethodCalculate.markEndTimeMs("doClick", "com.tencent.mm.plugin.sns.ad.timeline.clicker.material.impl.AdFinderTopicMaterialClick");
            return false;
        }
        boolean zA = i.a(view.getContext(), g0Var.f374908a, g0Var.f374909b, snsInfo, 6);
        SnsMethodCalculate.markEndTimeMs("doClick", "com.tencent.mm.plugin.sns.ad.timeline.clicker.material.impl.AdFinderTopicMaterialClick");
        return zA;
    }

    @Override // eu3.a
    public int d() {
        SnsMethodCalculate.markStartTimeMs("getActionType", "com.tencent.mm.plugin.sns.ad.timeline.clicker.material.impl.AdFinderTopicMaterialClick");
        SnsMethodCalculate.markEndTimeMs("getActionType", "com.tencent.mm.plugin.sns.ad.timeline.clicker.material.impl.AdFinderTopicMaterialClick");
        return 46;
    }
}
