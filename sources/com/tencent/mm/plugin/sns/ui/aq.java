package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.autogen.events.SnsOldItemContactEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.vending.base.Vending;

/* loaded from: classes4.dex */
public class aq implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ bq f158033d;

    public aq(bq bqVar) {
        this.f158033d = bqVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$TimelineGetContactCallBack$1");
        SnsMethodCalculate.markStartTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$TimelineGetContactCallBack");
        bq bqVar = this.f158033d;
        w4 w4Var = bqVar.f158237a;
        SnsMethodCalculate.markEndTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$TimelineGetContactCallBack");
        Vending vendingS1 = w4Var.s1();
        w4 w4Var2 = bqVar.f158237a;
        if (vendingS1 != null) {
            SnsMethodCalculate.markStartTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$TimelineGetContactCallBack");
            SnsMethodCalculate.markEndTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$TimelineGetContactCallBack");
            Vending vendingS12 = w4Var2.s1();
            SnsMethodCalculate.markStartTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$TimelineGetContactCallBack");
            SnsMethodCalculate.markEndTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$TimelineGetContactCallBack");
            vendingS12.request(Integer.valueOf(bqVar.f158238b));
        }
        SnsMethodCalculate.markStartTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$TimelineGetContactCallBack");
        SnsMethodCalculate.markEndTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$TimelineGetContactCallBack");
        w4Var2.notifyDataSetChanged();
        new SnsOldItemContactEvent().e();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter$TimelineGetContactCallBack$1");
    }
}
