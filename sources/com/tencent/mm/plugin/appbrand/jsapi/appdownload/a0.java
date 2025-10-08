package com.tencent.mm.plugin.appbrand.jsapi.appdownload;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class a0 extends v51.c {
    @Override // v51.c
    public void c(com.tencent.mm.plugin.appbrand.jsapi.l lVar, ia1.a aVar, boolean z16, JSONObject jSONObject, int i16, Map map, ia1.d dVar, String str) {
        boolean z17;
        Boolean boolValueOf;
        ia1.x0 x0Var;
        String strOptString = jSONObject.optString("url");
        if (x8.K0(strOptString)) {
            m2.j("MicroMsg.JsApiCreateDownloadTaskGame", "url is null", null);
            e(lVar, str, "url is null or nil", 600005);
            return;
        }
        com.tencent.mm.plugin.appbrand.game.preload.i iVarE = com.tencent.mm.plugin.appbrand.game.preload.i.e(lVar);
        if (iVarE != null) {
            synchronized (iVarE.f73775g) {
                CopyOnWriteArrayList copyOnWriteArrayList = iVarE.f73775g;
                boolean z18 = false;
                z17 = true;
                if (copyOnWriteArrayList == null || !copyOnWriteArrayList.contains(strOptString)) {
                    ia1.x0 x0Var2 = iVarE.f73770b;
                    if (x0Var2 != null) {
                        synchronized (x0Var2.f268882i) {
                            boolValueOf = Boolean.valueOf(((HashMap) x0Var2.f268882i).containsKey(strOptString));
                        }
                        if (boolValueOf.booleanValue()) {
                            z18 = true;
                        }
                    }
                    z17 = z18;
                } else {
                    m2.j("MicroMsg.WAGamePreloadManager", "predownloadingList has url:%s,size:%d", strOptString, Integer.valueOf(iVarE.f73775g.size()));
                    iVarE.f73780l.addAndGet(1);
                }
            }
            if (z17 && (x0Var = iVarE.f73770b) != null) {
                x0Var.b(jSONObject, i16, map, z16 ? aVar.f268707t : null, aVar.f268713z, dVar, str, "createDownloadTask");
                return;
            }
        }
        super.c(lVar, aVar, z16, jSONObject, i16, map, dVar, str);
    }
}
