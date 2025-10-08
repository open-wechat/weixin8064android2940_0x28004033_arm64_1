package com.tencent.mm.plugin.appbrand.jsapi.channels.mbjsapi;

import b32.a1;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import com.tencent.mm.plugin.appbrand.ipc.v;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import pp2.f5;
import pp2.m9;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/channels/mbjsapi/d;", "Lcom/tencent/mm/plugin/appbrand/ipc/v;", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessRequest;", "request", "Loh5/f0;", "handleRequest", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
final class d extends v {
    @Override // com.tencent.mm.plugin.appbrand.ipc.v
    public void handleRequest(AppBrandProxyUIProcessTask$ProcessRequest appBrandProxyUIProcessTask$ProcessRequest) {
        if (!(appBrandProxyUIProcessTask$ProcessRequest instanceof JsApiOpenChannelsActivityMB$EnterChannelActivityRequest)) {
            m2.j("JsApiOpenChannelsActivityMB", "handleRequest#EnterChannelActivityTask, request is not EnterChannelActivityRequest", null);
        } else if (((f5) n0.c(f5.class)) != null) {
            a1 a1Var = a1.f11528a;
            MMActivity activityContext = getActivityContext();
            o.f(activityContext, "getActivityContext(...)");
            m9.d(a1Var, activityContext, ((JsApiOpenChannelsActivityMB$EnterChannelActivityRequest) appBrandProxyUIProcessTask$ProcessRequest).getExtInfoWrapper(), new c(this), null, 8, null);
        }
    }
}
