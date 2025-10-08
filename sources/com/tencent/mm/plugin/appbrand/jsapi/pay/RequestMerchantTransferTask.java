package com.tencent.mm.plugin.appbrand.jsapi.pay;

import android.os.Bundle;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.liteapp.storage.LiteAppOpenScene;
import com.tencent.liteapp.storage.LiteAppReferrerInfo;
import com.tencent.mm.autogen.events.LiteAppLifeCycleEvent;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import dl.si;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u0000 \f2\u00020\u0001:\u0001\rB\u0007\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014R\u0018\u0010\t\u001a\u0006\u0012\u0002\b\u00030\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0007\u0010\b\u00a8\u0006\u000e"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/pay/RequestMerchantTransferTask;", "Lcom/tencent/mm/plugin/appbrand/ipc/v;", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessRequest;", "request", "Loh5/f0;", "handleRequest", "Lcom/tencent/mm/sdk/event/IListener;", "d", "Lcom/tencent/mm/sdk/event/IListener;", "liteAppCloseWindowEvent", "<init>", "()V", "e", "com/tencent/mm/plugin/appbrand/jsapi/pay/u2", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final class RequestMerchantTransferTask extends com.tencent.mm.plugin.appbrand.ipc.v {

    /* renamed from: e */
    public static final u2 f77697e = new u2(null);

    /* renamed from: f */
    private static final String f77698f = "MicroMsg.RequestMerchantTransferTask";

    /* renamed from: g */
    private static final String f77699g = "wxalite735b0917c7aabe235747cbfbe75cb71b@pay";

    /* renamed from: h */
    private static final String f77700h = "reportMerchantTransferResult";

    /* renamed from: i */
    private static final String f77701i = "success";

    /* renamed from: m */
    private static final String f77702m = "cancel";

    /* renamed from: d, reason: from kotlin metadata */
    private final IListener<?> liteAppCloseWindowEvent;

    public RequestMerchantTransferTask() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.liteAppCloseWindowEvent = new IListener<LiteAppLifeCycleEvent>(b0Var) { // from class: com.tencent.mm.plugin.appbrand.jsapi.pay.RequestMerchantTransferTask$liteAppCloseWindowEvent$1
            {
                this.__eventId = 1907495603;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                LiteAppLifeCycleEvent event = (LiteAppLifeCycleEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                si siVar = event.f51815g;
                if (siVar.f214096a != 3 || !x8.D0(siVar.f214098c, "wxalite735b0917c7aabe235747cbfbe75cb71b@pay")) {
                    return false;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RequestMerchantTransferTask", "close liteapp appId %s, %s", siVar.f214098c, "wxalite735b0917c7aabe235747cbfbe75cb71b@pay");
                RequestMerchantTransferResult requestMerchantTransferResult = new RequestMerchantTransferResult();
                requestMerchantTransferResult.f77695d = "close";
                this.f77704d.finishProcess(requestMerchantTransferResult);
                dead();
                return false;
            }
        };
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.v
    public void handleRequest(AppBrandProxyUIProcessTask$ProcessRequest request) {
        kotlin.jvm.internal.o.g(request, "request");
        RequestMerchantTransferResult requestMerchantTransferResult = new RequestMerchantTransferResult();
        if (!(request instanceof RequestMerchantTransferRequest)) {
            com.tencent.mm.sdk.platformtools.m2.e(f77698f, "handleRequest, request not instance of RequestMerchantTransferRequest", null);
            requestMerchantTransferResult.f77695d = "fail";
            finishProcess(requestMerchantTransferResult);
            return;
        }
        RequestMerchantTransferRequest requestMerchantTransferRequest = (RequestMerchantTransferRequest) request;
        String queryString = requestMerchantTransferRequest.getQueryString();
        Bundle bundle = new Bundle();
        bundle.putString("appId", f77699g);
        bundle.putString(ConstantsKinda.INTENT_LITEAPP_PATH, "");
        bundle.putString("query", queryString);
        bundle.putLong("timeout", 30000L);
        bundle.putBoolean(ConstantsKinda.INTENT_LITEAPP_TRANSPARENT, true);
        bundle.putBoolean("withDownloadLoading", true);
        LiteAppReferrerInfo liteAppReferrerInfo = new LiteAppReferrerInfo();
        liteAppReferrerInfo.scene = LiteAppOpenScene.WAAPP;
        liteAppReferrerInfo.sceneId = requestMerchantTransferRequest.getAppId();
        bundle.putParcelable("liteappReferrerInfo", liteAppReferrerInfo);
        com.tencent.mm.plugin.lite.s sVar = new com.tencent.mm.plugin.lite.s();
        sVar.f135536d = new v2(requestMerchantTransferResult, this);
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Zd(getActivityContext(), bundle, true, false, sVar, new w2(requestMerchantTransferResult, this));
        this.liteAppCloseWindowEvent.alive();
    }
}
