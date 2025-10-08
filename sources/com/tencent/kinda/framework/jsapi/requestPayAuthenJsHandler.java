package com.tencent.kinda.framework.jsapi;

import android.os.Bundle;
import bv4.n0;
import com.tencent.kinda.framework.jsapi.KindaJSInvokeListener;
import com.tencent.kinda.framework.module.impl.KindaJSEvent;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.KindaJSEventType;
import com.tencent.kinda.gen.VoidCallback;
import com.tencent.mm.autogen.events.KindaJSInvokeEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.hi;
import dl.ii;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import mq4.p;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0012\u0010\u0013J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\b\n\u0010\u000bR\"\u0010\f\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011\u00a8\u0006\u0014"}, d2 = {"Lcom/tencent/kinda/framework/jsapi/requestPayAuthenJsHandler;", "Lcom/tencent/kinda/framework/jsapi/KindaJSInvokeListener$JSHandler;", "", "handleType", "", "handleJsApi", "Lcom/tencent/mm/autogen/events/KindaJSInvokeEvent;", "event", "Loh5/f0;", "handle", "TAG", "Ljava/lang/String;", "type", "I", "getType", "()I", "setType", "(I)V", "<init>", "()V", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes15.dex */
public final class requestPayAuthenJsHandler implements KindaJSInvokeListener.JSHandler {
    private final String TAG = "MicroMsg.requestPayAuthenJsHandler";
    private int type;

    public final int getType() {
        return this.type;
    }

    @Override // com.tencent.kinda.framework.jsapi.KindaJSInvokeListener.JSHandler
    public void handle(final KindaJSInvokeEvent event) {
        o.g(event, "event");
        KindaJSEvent kindaJSEvent = new KindaJSEvent();
        kindaJSEvent.setDelegate(new KindaJSEvent.KindaJsEventDelegate() { // from class: com.tencent.kinda.framework.jsapi.requestPayAuthenJsHandler.handle.1
            @Override // com.tencent.kinda.gen.KJSEvent
            public void kindaCloseWebViewImpl(boolean z16, VoidCallback completion) {
                o.g(completion, "completion");
                ii iiVar = event.f51805h;
                if (iiVar.f213153a == null) {
                    iiVar.f213153a = new Bundle();
                }
                event.f51805h.f213153a.putInt("closeWindow", 1);
            }

            @Override // com.tencent.kinda.gen.KJSEvent
            public void kindaEndWithResult(String result, HashMap<String, String> extraInfo) {
                o.g(result, "result");
                o.g(extraInfo, "extraInfo");
                m2.j(this.TAG, "callback: %s", result);
                ii iiVar = event.f51805h;
                if (iiVar.f213153a == null) {
                    iiVar.f213153a = new Bundle();
                }
                event.f51805h.f213153a.putString("ret", result);
                event.f51804g.f213039d.run();
            }

            @Override // com.tencent.kinda.gen.KJSEvent
            public KindaJSEventType kindaGetType() {
                return event.f51804g.f213036a == 1 ? KindaJSEventType.TINYAPP : KindaJSEventType.WEB;
            }
        });
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putJSEvent("jsEvent", kindaJSEvent);
        hi hiVar = event.f51804g;
        iTransmitKvDataCreate.putString("notifyType", hiVar.f213037b.getString("notifyType"));
        iTransmitKvDataCreate.putString("appId", hiVar.f213037b.getString("appId"));
        iTransmitKvDataCreate.putString("nonceStr", hiVar.f213037b.getString("nonceStr"));
        iTransmitKvDataCreate.putString("timeStamp", hiVar.f213037b.getString("timeStamp"));
        iTransmitKvDataCreate.putString("package", hiVar.f213037b.getString("package"));
        iTransmitKvDataCreate.putString("paySign", hiVar.f213037b.getString("paySign"));
        iTransmitKvDataCreate.putString("signType", hiVar.f213037b.getString("signType"));
        int i16 = hiVar.f213036a;
        if (i16 == 1) {
            iTransmitKvDataCreate.putInt("jsApiScene", 1);
        } else if (i16 == 0) {
            iTransmitKvDataCreate.putInt("jsApiScene", 2);
        }
        m2.j(this.TAG, "data: %s", hiVar.f213037b.toString());
        ((p) n0.c(p.class)).notifyAllUseCase(iTransmitKvDataCreate);
        ii iiVar = event.f51805h;
        if (iiVar.f213153a == null) {
            iiVar.f213153a = new Bundle();
        }
        iiVar.f213153a.putString("ret", "fail");
        hiVar.f213039d.run();
    }

    @Override // com.tencent.kinda.framework.jsapi.KindaJSInvokeListener.JSHandler
    public String handleJsApi() {
        return "requestPayAuthen";
    }

    @Override // com.tencent.kinda.framework.jsapi.KindaJSInvokeListener.JSHandler
    public int handleType() {
        return this.type;
    }

    public final void setType(int i16) {
        this.type = i16;
    }
}
