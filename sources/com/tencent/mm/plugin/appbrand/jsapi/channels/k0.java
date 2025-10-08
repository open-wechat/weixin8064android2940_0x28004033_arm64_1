package com.tencent.mm.plugin.appbrand.jsapi.channels;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import com.tencent.mm.plugin.appbrand.jsapi.EmptyResult;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import kotlin.Metadata;
import pp2.f5;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/channels/k0;", "Lcom/tencent/mm/plugin/appbrand/ipc/v;", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessRequest;", "request", "Loh5/f0;", "handleRequest", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
final class k0 extends com.tencent.mm.plugin.appbrand.ipc.v {
    @Override // com.tencent.mm.plugin.appbrand.ipc.v
    public void handleRequest(AppBrandProxyUIProcessTask$ProcessRequest appBrandProxyUIProcessTask$ProcessRequest) {
        if (!(appBrandProxyUIProcessTask$ProcessRequest instanceof OpenChannelsCreateContactRequest)) {
            m2.s("MicroMsg.AppBrand.JsApiOpenChannelsCreateContact", "handleRequest#OpenChannelsCreateContactTask, request is not OpenChannelsCreateContactRequest", null);
            return;
        }
        try {
            f5 f5Var = (f5) bv4.n0.c(f5.class);
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            ((w6) f5Var).cb(context, null, ((OpenChannelsCreateContactRequest) appBrandProxyUIProcessTask$ProcessRequest).getParams(), false, new j0(this));
        } catch (Exception e16) {
            m2.n("MicroMsg.AppBrand.JsApiOpenChannelsCreateContact", e16, "OpenFinderCreateAccountTask exception", new Object[0]);
            finishProcess(new EmptyResult());
        }
    }
}
