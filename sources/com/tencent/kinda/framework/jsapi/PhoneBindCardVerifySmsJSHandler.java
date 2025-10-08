package com.tencent.kinda.framework.jsapi;

import android.os.Bundle;
import bv4.n0;
import com.tencent.kinda.framework.jsapi.KindaJSInvokeListener;
import com.tencent.kinda.framework.module.impl.KindaJSEvent;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.KindaJSEventType;
import com.tencent.kinda.gen.VoidCallback;
import com.tencent.mm.autogen.events.KindaJSInvokeEvent;
import com.tencent.mm.plugin.appbrand.jsapi.ra;
import com.tencent.mm.sdk.platformtools.m2;
import dl.hi;
import dl.ii;
import java.util.HashMap;
import mq4.p;

/* loaded from: classes15.dex */
public class PhoneBindCardVerifySmsJSHandler implements KindaJSInvokeListener.JSHandler {
    public static final String LiteAppNotifyName = "JSAPIPhoneBindCardVerifySmsLiteAppNotifyEvent";
    private static final String TAG = "MicroMsg.PhoneBindCardVerifySmsJSHandler";
    public int type;

    @Override // com.tencent.kinda.framework.jsapi.KindaJSInvokeListener.JSHandler
    public void handle(final KindaJSInvokeEvent kindaJSInvokeEvent) {
        KindaJSEvent kindaJSEvent = new KindaJSEvent();
        kindaJSEvent.setDelegate(new KindaJSEvent.KindaJsEventDelegate() { // from class: com.tencent.kinda.framework.jsapi.PhoneBindCardVerifySmsJSHandler.1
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
                m2.j("PhoneBindCardVerifySmsJSHandler", "callback: %s", str);
                ii iiVar = kindaJSInvokeEvent.f51805h;
                if (iiVar.f213153a == null) {
                    iiVar.f213153a = new Bundle();
                }
                kindaJSInvokeEvent.f51805h.f213153a.putString("ret", str);
                kindaJSInvokeEvent.f51804g.f213039d.run();
            }

            @Override // com.tencent.kinda.gen.KJSEvent
            public KindaJSEventType kindaGetType() {
                return kindaJSInvokeEvent.f51804g.f213036a == 1 ? KindaJSEventType.TINYAPP : KindaJSEventType.WEB;
            }
        });
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putJSEvent("jsEvent", kindaJSEvent);
        iTransmitKvDataCreate.putString("notifyType", "fastBindCard");
        iTransmitKvDataCreate.putString(ConstantsKinda.INTENT_LITEAPP_APPID, kindaJSInvokeEvent.f51804g.f213037b.getString(ConstantsKinda.INTENT_LITEAPP_APPID));
        hi hiVar = kindaJSInvokeEvent.f51804g;
        iTransmitKvDataCreate.putString("nonce_str", hiVar.f213037b.getString("nonce_str"));
        iTransmitKvDataCreate.putString("timeStamp", hiVar.f213037b.getString("timeStamp"));
        iTransmitKvDataCreate.putString("package", hiVar.f213037b.getString("package"));
        iTransmitKvDataCreate.putString("paySign", hiVar.f213037b.getString("paySign"));
        iTransmitKvDataCreate.putString("signType", hiVar.f213037b.getString("signType"));
        iTransmitKvDataCreate.putString("sessionid", hiVar.f213037b.getString("sessionid"));
        iTransmitKvDataCreate.putString("jsApiName", hiVar.f213038c);
        int i16 = hiVar.f213036a;
        if (i16 == 1) {
            iTransmitKvDataCreate.putInt("jsApiScene", 1);
        } else if (i16 == 0) {
            iTransmitKvDataCreate.putInt("jsApiScene", 2);
        }
        m2.j(TAG, "data: %s", hiVar.f213037b.toString());
        ((p) n0.c(p.class)).notifyAllUseCase(iTransmitKvDataCreate);
        HashMap map = new HashMap();
        map.put("jsApiName", hiVar.f213038c);
        map.put("notifyType", "fastBindCard");
        map.put(ConstantsKinda.INTENT_LITEAPP_APPID, hiVar.f213037b.getString(ConstantsKinda.INTENT_LITEAPP_APPID));
        map.put("sessionid", hiVar.f213037b.getString("sessionid"));
        map.put("nonce_str", hiVar.f213037b.getString("nonce_str"));
        map.put("timeStamp", hiVar.f213037b.getString("timeStamp"));
        map.put("package", hiVar.f213037b.getString("package"));
        map.put("paySign", hiVar.f213037b.getString("paySign"));
        map.put("signType", hiVar.f213037b.getString("signType"));
        int i17 = hiVar.f213036a;
        if (i17 == 1) {
            map.put("jsApiScene", "1");
        } else if (i17 == 0) {
            map.put("jsApiScene", "2");
        }
        WalletJsapiUtil.INSTANCE.doNotifyLiteApp(kindaJSInvokeEvent, LiteAppNotifyName, map);
    }

    @Override // com.tencent.kinda.framework.jsapi.KindaJSInvokeListener.JSHandler
    public String handleJsApi() {
        return ra.NAME;
    }

    @Override // com.tencent.kinda.framework.jsapi.KindaJSInvokeListener.JSHandler
    public int handleType() {
        return this.type;
    }
}
