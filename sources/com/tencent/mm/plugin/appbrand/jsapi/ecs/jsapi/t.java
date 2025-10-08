package com.tencent.mm.plugin.appbrand.jsapi.ecs.jsapi;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import java.util.Map;
import kotlin.Metadata;
import ox.q1;
import ox.r1;
import ph5.c1;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/ecs/jsapi/t;", "Lcom/tencent/mm/plugin/appbrand/ipc/v;", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessRequest;", "request", "Loh5/f0;", "handleRequest", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
final class t extends com.tencent.mm.plugin.appbrand.ipc.v {
    @Override // com.tencent.mm.plugin.appbrand.ipc.v
    public void handleRequest(AppBrandProxyUIProcessTask$ProcessRequest appBrandProxyUIProcessTask$ProcessRequest) {
        kotlin.jvm.internal.o.e(appBrandProxyUIProcessTask$ProcessRequest, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.jsapi.ecs.jsapi.JsApiOpenEcsGiftReceivePage.OpenEcsGiftReceivePageRequest");
        String orderId = ((JsApiOpenEcsGiftReceivePage$OpenEcsGiftReceivePageRequest) appBrandProxyUIProcessTask$ProcessRequest).getOrderId();
        if (orderId == null || orderId.length() == 0) {
            int i16 = uk.b.f373543a;
            m2.s("MicroMsg.OpenEcsGiftReceivePage", "OpenEcsGiftReceivePageTask, order id is empty", null);
            finishProcess(new JsApiOpenEcsGiftReceivePage$OpenEcsGiftReceivePageResult(-1, "invalid orderId"));
            return;
        }
        String strAa = ((ux.d) ((q1) n0.c(q1.class))).aa(new s(this));
        int i17 = uk.b.f373543a;
        m2.j("MicroMsg.OpenEcsGiftReceivePage", "set open event callback, eventId:" + strAa, null);
        Map mapK = c1.k(new oh5.l("ecsOpenEventId", strAa));
        bv4.m mVarC = n0.c(r1.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        MMActivity activityContext = getActivityContext();
        mapK.put("orderId", orderId);
        r1.xe((r1) mVarC, activityContext, mapK, null, 4, null);
    }
}
