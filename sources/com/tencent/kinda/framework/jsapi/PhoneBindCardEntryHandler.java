package com.tencent.kinda.framework.jsapi;

import android.os.Bundle;
import com.tencent.kinda.framework.boot.KindaApp;
import com.tencent.kinda.framework.jsapi.KindaJSInvokeListener;
import com.tencent.kinda.framework.module.impl.KindaJSEvent;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.KindaJSEventType;
import com.tencent.kinda.gen.UseCaseCallback;
import com.tencent.kinda.gen.VoidCallback;
import com.tencent.mm.autogen.events.KindaJSInvokeEvent;
import com.tencent.mm.plugin.appbrand.jsapi.pa;
import com.tencent.mm.sdk.platformtools.m2;
import dl.hi;
import dl.ii;
import java.util.HashMap;

/* loaded from: classes15.dex */
public class PhoneBindCardEntryHandler implements KindaJSInvokeListener.JSHandler {
    private static final String TAG = "MicroMsg.PhoneBindCardEntryHandler";
    public int type;

    @Override // com.tencent.kinda.framework.jsapi.KindaJSInvokeListener.JSHandler
    public void handle(final KindaJSInvokeEvent kindaJSInvokeEvent) {
        KindaJSEvent kindaJSEvent = new KindaJSEvent();
        kindaJSEvent.setDelegate(new KindaJSEvent.KindaJsEventDelegate() { // from class: com.tencent.kinda.framework.jsapi.PhoneBindCardEntryHandler.1
            @Override // com.tencent.kinda.gen.KJSEvent
            public void kindaCloseWebViewImpl(boolean z16, VoidCallback voidCallback) {
                ii iiVar = kindaJSInvokeEvent.f51805h;
                if (iiVar.f213153a == null) {
                    iiVar.f213153a = new Bundle();
                }
                kindaJSInvokeEvent.f51805h.f213153a.putInt("closeWindow", 1);
            }

            @Override // com.tencent.kinda.gen.KJSEvent
            public void kindaEndWithResult(String str, HashMap<String, String> map) {
                m2.j(PhoneBindCardEntryHandler.TAG, "callback: %s", str);
                ii iiVar = kindaJSInvokeEvent.f51805h;
                if (iiVar.f213153a == null) {
                    iiVar.f213153a = new Bundle();
                }
                kindaJSInvokeEvent.f51805h.f213153a.putString("ret", str);
                kindaJSInvokeEvent.f51804g.f213039d.run();
            }

            @Override // com.tencent.kinda.gen.KJSEvent
            public KindaJSEventType kindaGetType() {
                return kindaJSInvokeEvent.f51804g.f213036a == 1 ? KindaJSEventType.WEB : KindaJSEventType.TINYAPP;
            }
        });
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putJSEvent("jsEvent", kindaJSEvent);
        iTransmitKvDataCreate.putString("notifyType", pa.NAME);
        iTransmitKvDataCreate.putString(ConstantsKinda.INTENT_LITEAPP_APPID, kindaJSInvokeEvent.f51804g.f213037b.getString(ConstantsKinda.INTENT_LITEAPP_APPID));
        hi hiVar = kindaJSInvokeEvent.f51804g;
        iTransmitKvDataCreate.putString("nonce_str", hiVar.f213037b.getString("nonce_str"));
        iTransmitKvDataCreate.putString("timeStamp", hiVar.f213037b.getString("timeStamp"));
        iTransmitKvDataCreate.putString("package", hiVar.f213037b.getString("package"));
        iTransmitKvDataCreate.putString("paySign", hiVar.f213037b.getString("paySign"));
        iTransmitKvDataCreate.putString("signType", hiVar.f213037b.getString("signType"));
        iTransmitKvDataCreate.putString("jsApiName", hiVar.f213038c);
        iTransmitKvDataCreate.putInt("bind_card_entrance_scene", 3);
        int i16 = hiVar.f213036a;
        if (i16 == 1) {
            iTransmitKvDataCreate.putInt("jsApiScene", 1);
        } else if (i16 == 0) {
            iTransmitKvDataCreate.putInt("jsApiScene", 2);
        }
        hiVar.f213037b.toString();
        KindaApp.appKinda().startUseCase("fastbindcard", iTransmitKvDataCreate, new UseCaseCallback() { // from class: com.tencent.kinda.framework.jsapi.PhoneBindCardEntryHandler.2
            @Override // com.tencent.kinda.gen.UseCaseCallback
            public void call(ITransmitKvData iTransmitKvData) {
            }
        });
    }

    @Override // com.tencent.kinda.framework.jsapi.KindaJSInvokeListener.JSHandler
    public String handleJsApi() {
        return pa.NAME;
    }

    @Override // com.tencent.kinda.framework.jsapi.KindaJSInvokeListener.JSHandler
    public int handleType() {
        return this.type;
    }
}
