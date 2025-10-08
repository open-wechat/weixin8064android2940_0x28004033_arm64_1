package com.tencent.mm.plugin.appbrand.jsapi.nfc;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class l implements f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f77542a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f77543b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ JSONObject f77544c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f77545d;

    public l(m mVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, JSONObject jSONObject) {
        this.f77545d = mVar;
        this.f77542a = lVar;
        this.f77543b = i16;
        this.f77544c = jSONObject;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.nfc.f
    public void onResult(int i16, String str) {
        HashMap map = new HashMap();
        map.put("errCode", Integer.valueOf(i16));
        int i17 = this.f77543b;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f77542a;
        m mVar = this.f77545d;
        if (i16 != 0) {
            String strA = v.a(mVar, i16, "fail: " + str, map);
            m2.j("MicroMsg.JsApiNFCSendHCEResponseCommand", "sendHCEMessage callback json: %s", strA);
            if (lVar != null) {
                lVar.a(i17, strA);
                return;
            }
            return;
        }
        mVar.getClass();
        HashMap map2 = new HashMap();
        String strOptString = this.f77544c.optString("data");
        if (!x8.K0(strOptString)) {
            Bundle bundle = new Bundle();
            bundle.putString("key_apdu_command", strOptString);
            d.a(lVar.getAppId(), 32, bundle);
            map2.put("errCode", 0);
            lVar.a(i17, v.a(mVar, 0, "ok", map2));
            return;
        }
        map2.put("errCode", 13005);
        String strA2 = v.a(mVar, 13005, "fail", map2);
        m2.j("MicroMsg.JsApiNFCSendHCEResponseCommand", "sendHCEMessage callback json: %s", strA2);
        if (lVar != null) {
            lVar.a(i17, strA2);
        }
    }
}
