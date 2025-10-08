package com.tencent.mm.plugin.sns.ui.item.fullcard;

import com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import vz3.k;
import vz3.l;

/* loaded from: classes4.dex */
public class GestureAdTimeLineItem extends FullCardAdTimeLineItemNew {
    @Override // com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew
    public void H() {
        SnsMethodCalculate.markStartTimeMs("onEndViewShow", "com.tencent.mm.plugin.sns.ui.item.fullcard.GestureAdTimeLineItem");
        super.H();
        l lVar = this.H;
        if (lVar != null && (lVar instanceof k)) {
            ((k) lVar).t(this.f159407u.H0, false);
        }
        SnsMethodCalculate.markEndTimeMs("onEndViewShow", "com.tencent.mm.plugin.sns.ui.item.fullcard.GestureAdTimeLineItem");
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew
    public l I() {
        SnsMethodCalculate.markStartTimeMs("onNewFullCardBusiness", "com.tencent.mm.plugin.sns.ui.item.fullcard.GestureAdTimeLineItem");
        k kVar = new k();
        SnsMethodCalculate.markEndTimeMs("onNewFullCardBusiness", "com.tencent.mm.plugin.sns.ui.item.fullcard.GestureAdTimeLineItem");
        return kVar;
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew, com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public String w() {
        SnsMethodCalculate.markStartTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.item.fullcard.GestureAdTimeLineItem");
        SnsMethodCalculate.markEndTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.item.fullcard.GestureAdTimeLineItem");
        return "GestureAdTimeLineItem";
    }
}
