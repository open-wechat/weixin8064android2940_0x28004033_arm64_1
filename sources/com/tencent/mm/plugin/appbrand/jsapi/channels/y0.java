package com.tencent.mm.plugin.appbrand.jsapi.channels;

import com.tencent.mm.feature.finder.live.o1;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import com.tencent.mm.plugin.appbrand.jsapi.EmptyResult;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import kotlin.Metadata;
import pp2.f5;
import pp2.m9;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/channels/y0;", "Lcom/tencent/mm/plugin/appbrand/ipc/v;", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessRequest;", "request", "Loh5/f0;", "handleRequest", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
final class y0 extends com.tencent.mm.plugin.appbrand.ipc.v {
    @Override // com.tencent.mm.plugin.appbrand.ipc.v
    public void handleRequest(AppBrandProxyUIProcessTask$ProcessRequest appBrandProxyUIProcessTask$ProcessRequest) {
        s00.s0 s0Var;
        if (!(appBrandProxyUIProcessTask$ProcessRequest instanceof OpenChannelsTopicRequest)) {
            m2.s("MicroMsg.AppBrand.JsApiOpenChannelsTopic", "handleRequest#OpenChannelsTopicTask, request is not OpenChannelsTopicRequest", null);
            return;
        }
        if (getActivityContext().getResources().getConfiguration().orientation != 1 && (s0Var = (s00.s0) bv4.n0.c(s00.s0.class)) != null) {
            ((o1) s0Var).aa();
        }
        if (((f5) bv4.n0.c(f5.class)) != null) {
            b32.a1 a1Var = b32.a1.f11528a;
            MMActivity activityContext = getActivityContext();
            kotlin.jvm.internal.o.f(activityContext, "getActivityContext(...)");
            m9.f(a1Var, activityContext, ((OpenChannelsTopicRequest) appBrandProxyUIProcessTask$ProcessRequest).getOpenChannelsParams(), null, 4, null);
        }
        finishProcess(new EmptyResult());
    }
}
