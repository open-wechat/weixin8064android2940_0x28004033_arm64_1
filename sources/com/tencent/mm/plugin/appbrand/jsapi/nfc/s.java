package com.tencent.mm.plugin.appbrand.jsapi.nfc;

import com.tencent.mm.plugin.appbrand.x0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class s implements f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f77562a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f77563b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t f77564c;

    public s(t tVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f77564c = tVar;
        this.f77562a = lVar;
        this.f77563b = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.nfc.f
    public void onResult(int i16, String str) {
        HashMap map = new HashMap();
        map.put("errCode", Integer.valueOf(i16));
        int i17 = this.f77563b;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f77562a;
        t tVar = this.f77564c;
        if (i16 != 0) {
            String strA = v.a(tVar, i16, "fail: " + str, map);
            m2.j("MicroMsg.JsApiNFCStartHCE", "stopHCE callback result: %s", strA);
            if (lVar != null) {
                lVar.a(i17, strA);
                return;
            }
            return;
        }
        tVar.getClass();
        String appId = lVar.getAppId();
        if (appId != null) {
            x0.e(appId, d.f77530c);
        }
        d.a(lVar.getAppId(), 13, null);
        HashMap map2 = new HashMap(2);
        map2.put("errCode", 0);
        String strA2 = v.a(tVar, 0, "ok", map2);
        m2.j("MicroMsg.JsApiNFCStartHCE", "stopHCE callback result: %s", strA2);
        lVar.a(i17, strA2);
    }
}
