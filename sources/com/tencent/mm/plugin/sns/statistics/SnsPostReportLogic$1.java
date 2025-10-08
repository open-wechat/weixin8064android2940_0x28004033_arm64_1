package com.tencent.mm.plugin.sns.statistics;

import com.tencent.mm.autogen.events.SnsPostInfoEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import rd5.t0;

/* loaded from: classes4.dex */
class SnsPostReportLogic$1 extends IListener<SnsPostInfoEvent> {

    /* renamed from: d */
    public final /* synthetic */ v f155073d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnsPostReportLogic$1(v vVar, androidx.lifecycle.y yVar) {
        super(yVar);
        this.f155073d = vVar;
        this.__eventId = 1901115748;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.statistics.SnsPostReportLogic$1");
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.statistics.SnsPostReportLogic$1");
        ((t0) t0.f344539d).g(new t(this, (SnsPostInfoEvent) iEvent));
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.statistics.SnsPostReportLogic$1");
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.statistics.SnsPostReportLogic$1");
        return false;
    }
}
