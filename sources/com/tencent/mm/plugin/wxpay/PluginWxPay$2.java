package com.tencent.mm.plugin.wxpay;

import androidx.lifecycle.y;
import com.tencent.mm.autogen.events.BypPayMsgReportEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import rd5.t0;

/* loaded from: classes7.dex */
class PluginWxPay$2 extends IListener<BypPayMsgReportEvent> {

    /* renamed from: d */
    public final /* synthetic */ g f178346d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PluginWxPay$2(g gVar, y yVar) {
        super(yVar);
        this.f178346d = gVar;
        this.__eventId = -2015894908;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        ((t0) t0.f344539d).h(new f(this, (BypPayMsgReportEvent) iEvent), "MicroMsg.PluginWxPay");
        return false;
    }
}
