package com.tencent.kinda.framework.jsapi;

import com.tencent.mm.autogen.events.KindaJSInvokeEvent;
import com.tencent.mm.plugin.appbrand.jsapi.pa;
import com.tencent.mm.plugin.appbrand.jsapi.pay.z;
import com.tencent.mm.plugin.appbrand.jsapi.ra;
import com.tencent.mm.plugin.appbrand.jsapi.v6;
import com.tencent.mm.sdk.event.n;
import com.tencent.mm.sdk.platformtools.m2;
import dl.hi;

/* loaded from: classes15.dex */
public class KindaJSInvokeListener extends n {
    private static final String TAG = "MicroMsg.KindaJSInvokeListener";

    public interface JSHandler {
        void handle(KindaJSInvokeEvent kindaJSInvokeEvent);

        String handleJsApi();

        int handleType();
    }

    public KindaJSInvokeListener() {
        super(0);
    }

    private JSHandler createHandler(KindaJSInvokeEvent kindaJSInvokeEvent) {
        if (kindaJSInvokeEvent.f51804g.f213038c.equals(ra.NAME)) {
            return new PhoneBindCardVerifySmsJSHandler();
        }
        hi hiVar = kindaJSInvokeEvent.f51804g;
        if (hiVar.f213038c.equals(v6.NAME)) {
            return new requestQueryCashierJsHandler();
        }
        if (hiVar.f213038c.equals("requestPayAuthen")) {
            return new requestPayAuthenJsHandler();
        }
        if (hiVar.f213038c.equals("fastBindCardGetResult")) {
            return new FastBindCardGetResultHandler();
        }
        if (hiVar.f213038c.equals(pa.NAME)) {
            return new PhoneBindCardEntryHandler();
        }
        if (hiVar.f213038c.equals("requestKidsPayRechargePayment")) {
            return new RequestKidsPayRechargePaymentHandler();
        }
        if (hiVar.f213038c.equals("requestSnsPayment")) {
            return new RequestSnsPaymentHandler();
        }
        if (hiVar.f213038c.equals(z.NAME)) {
            return new NotifyDcpPaymentCallbackHandler();
        }
        if (hiVar.f213038c.equals("notifyWCPayResult")) {
            return new NotifyWCPayResultHandler();
        }
        return null;
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(KindaJSInvokeEvent kindaJSInvokeEvent) {
        hi hiVar = kindaJSInvokeEvent.f51804g;
        m2.j(TAG, "handle jsapi callback: %s, %s", hiVar.f213038c, Integer.valueOf(hiVar.f213036a));
        JSHandler jSHandlerCreateHandler = createHandler(kindaJSInvokeEvent);
        if (jSHandlerCreateHandler == null) {
            return false;
        }
        jSHandlerCreateHandler.handle(kindaJSInvokeEvent);
        return false;
    }
}
