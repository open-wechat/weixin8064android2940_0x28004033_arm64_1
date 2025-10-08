package com.tencent.mm.plugin.sns.ui.item;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public class l implements n04.w {

    /* renamed from: a */
    public final /* synthetic */ n f159454a;

    public l(n nVar) {
        this.f159454a = nVar;
    }

    @Override // n04.w
    public void l(String str) {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem$5");
        StringBuilder sb6 = new StringBuilder("timelineVideoView setUICallback onDestroy, the tlId is ");
        sb6.append(str);
        sb6.append(", the timelineId is ");
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
        n nVar = this.f159454a;
        String str2 = nVar.A;
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
        sb6.append(str2);
        m2.s("MiroMsg.CardAdTimeLineItem", sb6.toString(), null);
        if (!x8.K0(str)) {
            SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
            String str3 = nVar.A;
            SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
            if (str.equals(str3)) {
                SnsMethodCalculate.markStartTimeMs("access$402", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
                nVar.f159479y = false;
                SnsMethodCalculate.markEndTimeMs("access$402", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
                SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
                nVar.S();
                SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem");
            }
        }
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.item.CardAdTimeLineItem$5");
    }
}
