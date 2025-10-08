package com.tencent.kinda.framework.jsapi;

import android.os.Bundle;
import bv4.n0;
import com.tencent.kinda.framework.jsapi.KindaJSInvokeListener;
import com.tencent.kinda.framework.module.impl.KindaJSEvent;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.mm.autogen.events.KindaJSInvokeEvent;
import dl.hi;
import java.util.Objects;
import kotlin.Metadata;
import mq4.p;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007\u00a2\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\u0012\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016\u00a8\u0006\r"}, d2 = {"Lcom/tencent/kinda/framework/jsapi/NotifyWCPayResultHandler;", "Lcom/tencent/kinda/framework/jsapi/KindaJSInvokeListener$JSHandler;", "", "handleType", "", "handleJsApi", "Lcom/tencent/mm/autogen/events/KindaJSInvokeEvent;", "event", "Loh5/f0;", "handle", "<init>", "()V", "Companion", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes15.dex */
public final class NotifyWCPayResultHandler implements KindaJSInvokeListener.JSHandler {
    private static final String TAG = "MicroMsg.NotifyWCPayResultHandler";

    @Override // com.tencent.kinda.framework.jsapi.KindaJSInvokeListener.JSHandler
    public void handle(KindaJSInvokeEvent kindaJSInvokeEvent) {
        Bundle bundle;
        if (kindaJSInvokeEvent == null) {
            return;
        }
        KindaJSEvent kindaJSEvent = new KindaJSEvent();
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putJSEvent("JSEvent", kindaJSEvent);
        hi hiVar = kindaJSInvokeEvent.f51804g;
        if (hiVar != null && (bundle = hiVar.f213037b) != null) {
            iTransmitKvDataCreate.putString("appId", bundle.getString("appId"));
            iTransmitKvDataCreate.putString("timeStamp", bundle.getString("timeStamp"));
            iTransmitKvDataCreate.putString("bizEventKey", bundle.getString("bizEventKey"));
            iTransmitKvDataCreate.putString("JSAPIFunc", bundle.getString("jsapiName"));
        }
        Objects.toString(hiVar != null ? hiVar.f213037b : null);
        ((p) n0.c(p.class)).notifyAllUseCase(iTransmitKvDataCreate);
    }

    @Override // com.tencent.kinda.framework.jsapi.KindaJSInvokeListener.JSHandler
    public String handleJsApi() {
        return "notifyWCPayResult";
    }

    @Override // com.tencent.kinda.framework.jsapi.KindaJSInvokeListener.JSHandler
    public int handleType() {
        return 0;
    }
}
