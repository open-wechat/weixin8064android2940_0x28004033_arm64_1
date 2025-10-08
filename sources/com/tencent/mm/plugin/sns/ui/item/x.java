package com.tencent.mm.plugin.sns.ui.item;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class x implements Runnable {
    public x(FullCardAdTimeLineItemNew fullCardAdTimeLineItemNew) {
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew$2");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1697, 2);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew$2");
    }
}
