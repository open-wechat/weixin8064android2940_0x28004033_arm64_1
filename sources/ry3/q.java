package ry3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class q implements n04.w {
    public q(u uVar) {
    }

    @Override // n04.w
    public void l(String str) {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.detail.item.AdNormalSightDetailItem$1");
        m2.s("MicroMsg.AdNormalSightDetailItem", "timelineVideoView setUICallback onDestroy", null);
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.detail.item.AdNormalSightDetailItem$1");
    }
}
