package com.tencent.kinda.framework.jsapi;

import android.os.Bundle;
import com.tencent.kinda.framework.boot.KindaApp;
import com.tencent.kinda.framework.jsapi.KindaJSInvokeListener;
import com.tencent.kinda.framework.module.impl.KindaJSEvent;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.KindaJSEventType;
import com.tencent.kinda.gen.UseCaseCallback;
import com.tencent.kinda.gen.VoidCallback;
import com.tencent.mm.autogen.events.KindaJSInvokeEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.hi;
import dl.ii;
import java.util.HashMap;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007\u00a2\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\u0012\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016\u00a8\u0006\r"}, d2 = {"Lcom/tencent/kinda/framework/jsapi/RequestKidsPayRechargePaymentHandler;", "Lcom/tencent/kinda/framework/jsapi/KindaJSInvokeListener$JSHandler;", "", "handleType", "", "handleJsApi", "Lcom/tencent/mm/autogen/events/KindaJSInvokeEvent;", "event", "Loh5/f0;", "handle", "<init>", "()V", "Companion", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes15.dex */
public final class RequestKidsPayRechargePaymentHandler implements KindaJSInvokeListener.JSHandler {
    private static final String TAG = "MicroMsg.RequestKidsPayRechargePaymentHandler";

    @Override // com.tencent.kinda.framework.jsapi.KindaJSInvokeListener.JSHandler
    public void handle(final KindaJSInvokeEvent kindaJSInvokeEvent) {
        hi hiVar;
        hi hiVar2;
        Bundle bundle;
        KindaJSEvent kindaJSEvent = new KindaJSEvent();
        kindaJSEvent.setDelegate(new KindaJSEvent.KindaJsEventDelegate() { // from class: com.tencent.kinda.framework.jsapi.RequestKidsPayRechargePaymentHandler.handle.1
            @Override // com.tencent.kinda.gen.KJSEvent
            public void kindaCloseWebViewImpl(boolean z16, VoidCallback completion) {
                ii iiVar;
                Bundle bundle2;
                ii iiVar2;
                o.g(completion, "completion");
                KindaJSInvokeEvent kindaJSInvokeEvent2 = kindaJSInvokeEvent;
                if (((kindaJSInvokeEvent2 == null || (iiVar2 = kindaJSInvokeEvent2.f51805h) == null) ? null : iiVar2.f213153a) == null) {
                    ii iiVar3 = kindaJSInvokeEvent2 != null ? kindaJSInvokeEvent2.f51805h : null;
                    if (iiVar3 != null) {
                        iiVar3.f213153a = new Bundle();
                    }
                }
                KindaJSInvokeEvent kindaJSInvokeEvent3 = kindaJSInvokeEvent;
                if (kindaJSInvokeEvent3 == null || (iiVar = kindaJSInvokeEvent3.f51805h) == null || (bundle2 = iiVar.f213153a) == null) {
                    return;
                }
                bundle2.putInt("closeWindow", 1);
            }

            @Override // com.tencent.kinda.gen.KJSEvent
            public void kindaEndWithResult(String result, HashMap<String, String> extraInfo) {
                hi hiVar3;
                Runnable runnable;
                ii iiVar;
                Bundle bundle2;
                ii iiVar2;
                o.g(result, "result");
                o.g(extraInfo, "extraInfo");
                m2.j(RequestKidsPayRechargePaymentHandler.TAG, "callback: %s", result);
                KindaJSInvokeEvent kindaJSInvokeEvent2 = kindaJSInvokeEvent;
                if (((kindaJSInvokeEvent2 == null || (iiVar2 = kindaJSInvokeEvent2.f51805h) == null) ? null : iiVar2.f213153a) == null) {
                    ii iiVar3 = kindaJSInvokeEvent2 != null ? kindaJSInvokeEvent2.f51805h : null;
                    if (iiVar3 != null) {
                        iiVar3.f213153a = new Bundle();
                    }
                }
                KindaJSInvokeEvent kindaJSInvokeEvent3 = kindaJSInvokeEvent;
                if (kindaJSInvokeEvent3 != null && (iiVar = kindaJSInvokeEvent3.f51805h) != null && (bundle2 = iiVar.f213153a) != null) {
                    bundle2.putString("ret", result);
                }
                KindaJSInvokeEvent kindaJSInvokeEvent4 = kindaJSInvokeEvent;
                if (kindaJSInvokeEvent4 == null || (hiVar3 = kindaJSInvokeEvent4.f51804g) == null || (runnable = hiVar3.f213039d) == null) {
                    return;
                }
                runnable.run();
            }

            @Override // com.tencent.kinda.gen.KJSEvent
            public KindaJSEventType kindaGetType() {
                hi hiVar3;
                KindaJSInvokeEvent kindaJSInvokeEvent2 = kindaJSInvokeEvent;
                boolean z16 = false;
                if (kindaJSInvokeEvent2 != null && (hiVar3 = kindaJSInvokeEvent2.f51804g) != null && hiVar3.f213036a == 2) {
                    z16 = true;
                }
                return z16 ? KindaJSEventType.TINYAPP : KindaJSEventType.WEB;
            }
        });
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        iTransmitKvDataCreate.putJSEvent("JSEvent", kindaJSEvent);
        iTransmitKvDataCreate.putInt("payScene", 70);
        if (kindaJSInvokeEvent != null && (hiVar2 = kindaJSInvokeEvent.f51804g) != null && (bundle = hiVar2.f213037b) != null) {
            iTransmitKvDataCreate.putString("appId", bundle.getString("appId"));
            iTransmitKvDataCreate.putString("timeStamp", bundle.getString("timeStamp"));
            iTransmitKvDataCreate.putString("nonceStr", bundle.getString("nonceStr"));
            iTransmitKvDataCreate.putString("package", bundle.getString("package"));
            iTransmitKvDataCreate.putString("signType", bundle.getString("signType"));
            iTransmitKvDataCreate.putString("paySign", bundle.getString("paySign"));
            iTransmitKvDataCreate.putString("webViewUrl", bundle.getString("webViewUrl"));
        }
        Objects.toString((kindaJSInvokeEvent == null || (hiVar = kindaJSInvokeEvent.f51804g) == null) ? null : hiVar.f213037b);
        KindaApp.appKinda().startUseCase("kidsPayRecharge", iTransmitKvDataCreate, new UseCaseCallback() { // from class: com.tencent.kinda.framework.jsapi.RequestKidsPayRechargePaymentHandler.handle.2
            @Override // com.tencent.kinda.gen.UseCaseCallback
            public final void call(ITransmitKvData iTransmitKvData) {
            }
        });
    }

    @Override // com.tencent.kinda.framework.jsapi.KindaJSInvokeListener.JSHandler
    public String handleJsApi() {
        return "requestKidsPayRechargePayment";
    }

    @Override // com.tencent.kinda.framework.jsapi.KindaJSInvokeListener.JSHandler
    public int handleType() {
        return 0;
    }
}
