package com.tencent.mm.plugin.appbrand.jsapi.audio;

import java.util.HashMap;
import java.util.Vector;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class x extends com.tencent.mm.plugin.appbrand.jsapi.z0 {
    public static final int CTRL_INDEX = 291;
    public static final String NAME = "createAudioInstance";

    /* renamed from: g, reason: collision with root package name */
    public static final Vector f74837g = new Vector();

    public static String B(com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        String appId = lVar.getAppId();
        String strA = v93.h.a();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Audio.JsApiCreateAudioInstance", "createAudioInstance appId:%s, audioId:%s", appId, strA);
        w wVar = new w();
        wVar.f74833e = strA;
        wVar.f74834f = 0;
        wVar.f74832d = appId;
        wVar.c();
        v vVar = new v(appId, lVar);
        Vector vector = f74837g;
        if (!vector.contains(appId)) {
            com.tencent.mm.plugin.appbrand.x0.a(appId, vVar);
            vector.add(appId);
        }
        return strA;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.z0
    public String z(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject) {
        HashMap map = new HashMap();
        map.put("audioId", B(lVar));
        return r("ok", map);
    }
}
