package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.HashMap;

/* loaded from: classes.dex */
public class h1 extends r5 {
    @Override // zc.c
    public String b() {
        return x61.z.NAME;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, q5 q5Var) {
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetNetworkType", "invoke", null);
        if (!com.tencent.mm.sdk.platformtools.w4.s(((zc.u0) bVar.f443391a).f443406d)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetNetworkType", "getNetworkType, not connected", null);
            bVar.c("network_type:fail", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetNetworkType", "getNetworkType, type = " + com.tencent.mm.sdk.platformtools.w4.i(((zc.u0) bVar.f443391a).f443406d), null);
        HashMap map = new HashMap();
        map.put("simtype", (IPCInteger) com.tencent.mm.ipcinvoker.d0.f(z9.f182649a, null, g1.class));
        if (com.tencent.mm.sdk.platformtools.w4.y(((zc.u0) bVar.f443391a).f443406d)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetNetworkType", "getNetworkType, wifi", null);
            bVar.b("network_type:wifi", map);
            return;
        }
        if (com.tencent.mm.sdk.platformtools.w4.o(((zc.u0) bVar.f443391a).f443406d)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetNetworkType", "getNetworkType, 2g", null);
            map.put("subtype", "2g");
        } else if (com.tencent.mm.sdk.platformtools.w4.p(((zc.u0) bVar.f443391a).f443406d)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetNetworkType", "getNetworkType, 3g", null);
            map.put("subtype", "3g");
        } else if (com.tencent.mm.sdk.platformtools.w4.q(((zc.u0) bVar.f443391a).f443406d)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetNetworkType", "getNetworkType, 4g", null);
            map.put("subtype", "4g");
        } else if (com.tencent.mm.sdk.platformtools.w4.r(((zc.u0) bVar.f443391a).f443406d)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetNetworkType", "getNetworkType, 5g", null);
            map.put("subtype", "5g");
        }
        bVar.b("network_type:wwan", map);
    }
}
