package com.tencent.mm.plugin.appbrand.jsapi.webrtc;

import bv4.n0;
import com.tencent.mm.plugin.downloader.model.r0;
import com.tencent.mm.plugin.downloader.model.t0;
import com.tencent.mm.sdk.platformtools.m2;
import gx.v1;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/webrtc/r;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/plugin/appbrand/jsapi/webrtc/JsApiRequestSRFile$GetDownloadInfo;", "Lcom/tencent/mm/plugin/appbrand/jsapi/webrtc/JsApiRequestSRFile$GetDownloadStatus;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes8.dex */
final class r implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        JsApiRequestSRFile$GetDownloadInfo data = (JsApiRequestSRFile$GetDownloadInfo) obj;
        kotlin.jvm.internal.o.g(data, "data");
        h0 h0Var = h0.INSTANCE;
        q qVar = new q(rVar);
        h0Var.getClass();
        t0 t0Var = new t0(null);
        String str = data.f78864d;
        t0Var.f91787a = str;
        String str2 = data.f78865e;
        t0Var.f91790d = str2;
        t0Var.f91792f = 2;
        t0Var.f91796j = false;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) h0Var.f78905e;
        if (concurrentHashMap.containsKey(str)) {
            m2.j("MicroMsg.SRDownloadFile", str + " is downloading", null);
            qVar.a(5);
            return;
        }
        ((v1) ((hx.v1) n0.c(hx.v1.class))).getClass();
        long jB = r0.i().b(t0Var);
        g0 g0Var = new g0(h0Var, str, str2, qVar);
        ((ConcurrentHashMap) h0Var.f78904d).put(Long.valueOf(jB), g0Var);
        concurrentHashMap.put(str, g0Var);
    }
}
