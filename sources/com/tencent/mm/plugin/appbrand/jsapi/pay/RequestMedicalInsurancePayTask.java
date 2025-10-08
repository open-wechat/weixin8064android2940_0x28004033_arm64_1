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

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u0000 \f2\u00020\u0001:\u0001\rB\u0007\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014R\u0018\u0010\t\u001a\u0006\u0012\u0002\b\u00030\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0007\u0010\b\u00a8\u0006\u000e"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/pay/RequestMedicalInsurancePayTask;", "Lcom/tencent/mm/plugin/appbrand/ipc/v;", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessRequest;", "request", "Loh5/f0;", "handleRequest", "Lcom/tencent/mm/sdk/event/IListener;", "d", "Lcom/tencent/mm/sdk/event/IListener;", "liteAppCloseWindowEvent", "<init>", "()V", "e", "com/tencent/mm/plugin/appbrand/jsapi/pay/p2", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final class RequestMedicalInsurancePayTask extends com.tencent.mm.plugin.appbrand.ipc.v {

    /* renamed from: e */
    public static final p2 f77686e = new p2(null);

    /* renamed from: f */
    private static final String f77687f = "MicroMsg.RequestMedicalInsurancePayTask";

    /* renamed from: g */
    private static final String f77688g = "wxalitebd687f90a5690a0e4fe5b08bfb273e90@pay";

    /* renamed from: h */
    private static final String f77689h = "reportPayResult";

    /* renamed from: i */
    private static final String f77690i = "success";

    /* renamed from: d, reason: from kotlin metadata */
    private final IListener<?> liteAppCloseWindowEvent;

    public RequestMedicalInsurancePayTask() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.liteAppCloseWindowEvent = new IListener<LiteAppLifeCycleEvent>(b0Var) { // from class: com.tencent.mm.plugin.appbrand.jsapi.pay.RequestMedicalInsurancePayTask$liteAppCloseWindowEvent$1
            {
                this.__eventId = 1907495603;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                LiteAppLifeCycleEvent event = (LiteAppLifeCycleEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                si siVar = event.f51815g;
                if (siVar.f214096a != 3 || !x8.D0(siVar.f214098c, "wxalitebd687f90a5690a0e4fe5b08bfb273e90@pay")) {
                    return false;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RequestMedicalInsurancePayTask", "close liteapp appId %s, %s", siVar.f214098c, "wxalitebd687f90a5690a0e4fe5b08bfb273e90@pay");
                RequestMedicalInsurancePayResult requestMedicalInsurancePayResult = new RequestMedicalInsurancePayResult();
                requestMedicalInsurancePayResult.f77684d = "fail close";
                this.f77692d.finishProcess(requestMedicalInsurancePayResult);
                dead();
                return false;
            }
        };
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.v
    public void handleRequest(AppBrandProxyUIProcessTask$ProcessRequest request) {
        kotlin.jvm.internal.o.g(request, "request");
        RequestMedicalInsurancePayResult requestMedicalInsurancePayResult = new RequestMedicalInsurancePayResult();
        if (!(request instanceof RequestMedicalInsurancePayRequest)) {
            com.tencent.mm.sdk.platformtools.m2.e(f77687f, "handleRequest, request not instance of RequestMedicalInsurancePayRequest", null);
            requestMedicalInsurancePayResult.f77684d = "fail";
            finishProcess(requestMedicalInsurancePayResult);
            return;
        }
        RequestMedicalInsurancePayRequest requestMedicalInsurancePayRequest = (RequestMedicalInsurancePayRequest) request;
        String queryString = requestMedicalInsurancePayRequest.getQueryString();
        Bundle bundle = new Bundle();
        bundle.putString("appId", f77688g);
        bundle.putString(ConstantsKinda.INTENT_LITEAPP_PATH, "");
        bundle.putString("query", queryString);
        bundle.putLong("timeout", 30000L);
        bundle.putBoolean("withDownloadLoading", true);
        LiteAppReferrerInfo liteAppReferrerInfo = new LiteAppReferrerInfo();
        liteAppReferrerInfo.scene = LiteAppOpenScene.WAAPP;
        liteAppReferrerInfo.sceneId = requestMedicalInsurancePayRequest.getAppId();
        bundle.putParcelable("liteappReferrerInfo", liteAppReferrerInfo);
        com.tencent.mm.plugin.lite.s sVar = new com.tencent.mm.plugin.lite.s();
        sVar.f135536d = new q2(requestMedicalInsurancePayResult, this);
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Zd(getActivityContext(), bundle, true, false, sVar, new r2(requestMedicalInsurancePayResult, this));
        this.liteAppCloseWindowEvent.alive();
    }
}
