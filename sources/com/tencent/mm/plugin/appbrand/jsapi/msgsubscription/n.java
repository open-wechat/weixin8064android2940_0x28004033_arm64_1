package com.tencent.mm.plugin.appbrand.jsapi.msgsubscription;

import com.tencent.luggage.sdk.jsapi.component.service.x;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public final class n {
    public n(kotlin.jvm.internal.i iVar) {
    }

    public final void a(x service, s jsapi, int i16, String status, Map map, int i17) {
        kotlin.jvm.internal.o.g(service, "service");
        kotlin.jvm.internal.o.g(jsapi, "jsapi");
        kotlin.jvm.internal.o.g(status, "status");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (i17 != -1 && i17 != 0) {
            linkedHashMap.put("errCode", Integer.valueOf(i17));
        }
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        String strR = jsapi.r(status, linkedHashMap);
        m2.j("JsApiRequestSubscribeMessage", "[callbackJsApi] return json:" + strR, null);
        service.a(i16, strR);
    }
}
