package com.tencent.kinda.framework.jsapi;

import bv4.n0;
import com.tencent.kinda.framework.jsapi.KindaJSInvokeListener;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.mm.autogen.events.KindaJSInvokeEvent;
import com.tencent.mm.plugin.appbrand.jsapi.pay.z;
import dl.hi;
import kotlin.Metadata;
import mq4.p;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\u0012\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016\u00a8\u0006\f"}, d2 = {"Lcom/tencent/kinda/framework/jsapi/NotifyDcpPaymentCallbackHandler;", "Lcom/tencent/kinda/framework/jsapi/KindaJSInvokeListener$JSHandler;", "", "handleType", "", "handleJsApi", "Lcom/tencent/mm/autogen/events/KindaJSInvokeEvent;", "event", "Loh5/f0;", "handle", "<init>", "()V", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes15.dex */
public final class NotifyDcpPaymentCallbackHandler implements KindaJSInvokeListener.JSHandler {
    @Override // com.tencent.kinda.framework.jsapi.KindaJSInvokeListener.JSHandler
    public void handle(KindaJSInvokeEvent kindaJSInvokeEvent) {
        if (kindaJSInvokeEvent == null) {
            return;
        }
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putString("notifyType", z.NAME);
        iTransmitKvDataCreate.putString("jsApiName", z.NAME);
        hi hiVar = kindaJSInvokeEvent.f51804g;
        iTransmitKvDataCreate.putString("dcp_token", hiVar.f213037b.getString("dcp_token", ""));
        iTransmitKvDataCreate.putString("ret_status", hiVar.f213037b.getString("ret_status"));
        ((p) n0.c(p.class)).notifyAllUseCase(iTransmitKvDataCreate);
    }

    @Override // com.tencent.kinda.framework.jsapi.KindaJSInvokeListener.JSHandler
    public String handleJsApi() {
        return z.NAME;
    }

    @Override // com.tencent.kinda.framework.jsapi.KindaJSInvokeListener.JSHandler
    public int handleType() {
        return 0;
    }
}
