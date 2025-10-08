package gu3;

import android.view.View;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import fr3.i;
import mt3.a1;
import pw3.l0;
import pw3.x0;
import uq3.g0;
import zt3.c;
import zt3.d;

/* loaded from: classes4.dex */
public abstract class a implements c {
    @Override // zt3.c
    public boolean a(View view, int i16, SnsInfo snsInfo, d dVar) {
        a1 a1Var;
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.topic.AbsFinderTopicCardClickAction");
        if (view == null || snsInfo == null || snsInfo.getAdXml() == null) {
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.topic.AbsFinderTopicCardClickAction");
            return false;
        }
        g0 g0Var = snsInfo.getAdXml().adFinderTopicInfo;
        if (g0Var == null) {
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.topic.AbsFinderTopicCardClickAction");
            return false;
        }
        SnsMethodCalculate.markStartTimeMs("doClick", "com.tencent.mm.plugin.sns.ad.timeline.clicker.topic.impl.FinderTopicCardAction");
        boolean zA = i.a(view.getContext(), g0Var.f374908a, g0Var.f374909b, snsInfo, 6);
        SnsMethodCalculate.markEndTimeMs("doClick", "com.tencent.mm.plugin.sns.ad.timeline.clicker.topic.impl.FinderTopicCardAction");
        if (zA) {
            SnsMethodCalculate.markStartTimeMs("afterClick", "com.tencent.mm.plugin.sns.ad.timeline.clicker.topic.AbsFinderTopicCardClickAction");
            SnsAdClick snsAdClick = new SnsAdClick(i16, i16 == 0 ? 1 : 2, snsInfo.field_snsId, 32, 46);
            if (dVar != null && (a1Var = (a1) dVar.a("sns_ad_statistic", null)) != null) {
                l0.e(snsAdClick, a1Var, snsInfo, 32);
            }
            x0.x0(snsAdClick);
            SnsMethodCalculate.markEndTimeMs("afterClick", "com.tencent.mm.plugin.sns.ad.timeline.clicker.topic.AbsFinderTopicCardClickAction");
        }
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.topic.AbsFinderTopicCardClickAction");
        return zA;
    }
}
