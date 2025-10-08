package com.tencent.mm.plugin.appbrand.jsapi.channels;

import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import kotlin.Metadata;
import pp2.f5;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/channels/e1;", "Lcom/tencent/mm/plugin/appbrand/ipc/v;", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessRequest;", "request", "Loh5/f0;", "handleRequest", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final class e1 extends com.tencent.mm.plugin.appbrand.ipc.v {
    @Override // com.tencent.mm.plugin.appbrand.ipc.v
    public void handleRequest(AppBrandProxyUIProcessTask$ProcessRequest appBrandProxyUIProcessTask$ProcessRequest) {
        if (!(appBrandProxyUIProcessTask$ProcessRequest instanceof OpenFinderFeedRequest)) {
            m2.s("MicroMsg.AppBrand.JsApiOpenChannelsActivity", "handleRequest#OpenFinderFeedTask, request is not EnterFinderRequest", null);
            return;
        }
        OpenFinderFeedRequest openFinderFeedRequest = (OpenFinderFeedRequest) appBrandProxyUIProcessTask$ProcessRequest;
        boolean zOptBoolean = openFinderFeedRequest.getExtInfoWrapper().optBoolean("notifyOnBack", false);
        m2.j("MicroMsg.AppBrand.JsApiOpenChannelsActivity", "needNavigateBackEvent: " + zOptBoolean, null);
        if (((f5) bv4.n0.c(f5.class)) != null) {
            b32.a1 a1Var = b32.a1.f11528a;
            MMActivity activityContext = getActivityContext();
            kotlin.jvm.internal.o.f(activityContext, "getActivityContext(...)");
            a1Var.C(activityContext, false, openFinderFeedRequest.getExtInfoWrapper().toString(), new b1(zOptBoolean, this), new c1(this), new d1(this));
        }
    }
}
