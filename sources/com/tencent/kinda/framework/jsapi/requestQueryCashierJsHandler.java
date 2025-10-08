package com.tencent.kinda.framework.jsapi;

import android.os.Bundle;
import bv4.n0;
import com.tencent.kinda.framework.jsapi.KindaJSInvokeListener;
import com.tencent.kinda.framework.module.impl.KindaJSEvent;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.KindaJSEventType;
import com.tencent.kinda.gen.VoidCallback;
import com.tencent.mm.autogen.events.KindaJSInvokeEvent;
import com.tencent.mm.feature.lite.i;
import com.tencent.mm.plugin.appbrand.jsapi.v6;
import com.tencent.mm.sdk.platformtools.m2;
import dl.hi;
import dl.ii;
import i40.g0;
import java.util.ArrayList;
import java.util.HashMap;
import mq4.p;

/* loaded from: classes15.dex */
public class requestQueryCashierJsHandler implements KindaJSInvokeListener.JSHandler {
    private static final String TAG = "MicroMsg.requestQueryCashierJsHandler";
    public int type;

    @Override // com.tencent.kinda.framework.jsapi.KindaJSInvokeListener.JSHandler
    public void handle(final KindaJSInvokeEvent kindaJSInvokeEvent) {
        KindaJSEvent kindaJSEvent = new KindaJSEvent();
        kindaJSEvent.setDelegate(new KindaJSEvent.KindaJsEventDelegate() { // from class: com.tencent.kinda.framework.jsapi.requestQueryCashierJsHandler.1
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
                m2.j(requestQueryCashierJsHandler.TAG, "callback: %s", str);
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
        boolean zIsUseCaseAlive = ((p) n0.c(p.class)).isUseCaseAlive("floatPay");
        if (!((ArrayList) ((i) ((g0) n0.c(g0.class))).sb("wxalite2264f3d3bd4efb9d089e6893879d404f@pay")).isEmpty()) {
            m2.j(TAG, "current LiteApp is exist: wxalite2264f3d3bd4efb9d089e6893879d404f", null);
            zIsUseCaseAlive = true;
        }
        if (!zIsUseCaseAlive) {
            m2.e(TAG, "floatpay usecase not alive, ignore notify and return fail", null);
            ii iiVar = kindaJSInvokeEvent.f51805h;
            if (iiVar.f213153a == null) {
                iiVar.f213153a = new Bundle();
            }
            kindaJSInvokeEvent.f51805h.f213153a.putString("ret", "fail");
            kindaJSInvokeEvent.f51804g.f213039d.run();
            return;
        }
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putJSEvent("jsEvent", kindaJSEvent);
        iTransmitKvDataCreate.putString("notifyType", kindaJSInvokeEvent.f51804g.f213037b.getString("notifyType"));
        hi hiVar = kindaJSInvokeEvent.f51804g;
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
        m2.j(TAG, "data: %s", hiVar.f213037b.toString());
        ((p) n0.c(p.class)).notifyAllUseCase(iTransmitKvDataCreate);
    }

    @Override // com.tencent.kinda.framework.jsapi.KindaJSInvokeListener.JSHandler
    public String handleJsApi() {
        return v6.NAME;
    }

    @Override // com.tencent.kinda.framework.jsapi.KindaJSInvokeListener.JSHandler
    public int handleType() {
        return this.type;
    }
}
