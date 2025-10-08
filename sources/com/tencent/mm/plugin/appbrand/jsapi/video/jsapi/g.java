package com.tencent.mm.plugin.appbrand.jsapi.video.jsapi;

import bv4.n0;
import c71.r1;
import c71.z1;
import com.tencent.mm.plugin.appbrand.jsapi.video.AppBrandVideoDownLoadMgr;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class g extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 482;
    public static final String NAME = "loadVideoResource";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        if (jSONObject == null) {
            lVar.a(i16, o("fail:data nil"));
            m2.s("MicroMsg.JsApiLoadVideoResource", "data is null", null);
            return;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("resources");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            m2.s("MicroMsg.JsApiLoadVideoResource", "dataArr nil", null);
            lVar.a(i16, o("fail:dataArr nil"));
            return;
        }
        int i17 = 0;
        for (int i18 = 0; i18 < jSONArrayOptJSONArray.length(); i18++) {
            String strOptString = jSONArrayOptJSONArray.optString(i18, "");
            if (x8.K0(strOptString)) {
                m2.s("MicroMsg.JsApiLoadVideoResource", "videoUrl i nil", null);
            } else {
                r1 r1Var = (r1) n0.c(r1.class);
                if (r1Var != null) {
                    f fVar = new f(this, lVar, r1Var);
                    ((z1) r1Var).getClass();
                    AppBrandVideoDownLoadMgr appBrandVideoDownLoadMgr = AppBrandVideoDownLoadMgr.f78606d;
                    int iB = appBrandVideoDownLoadMgr != null ? appBrandVideoDownLoadMgr.b(strOptString, fVar) : -3;
                    if (iB != 0) {
                        m2.j("MicroMsg.JsApiLoadVideoResource", "leonlad downloadVideo genPreLoad fail ret = %s, videoUrl = %s", Integer.valueOf(iB), strOptString);
                        C(lVar, strOptString, iB, 0);
                    }
                }
            }
            i17++;
        }
        if (i17 == 0 || i17 != jSONArrayOptJSONArray.length()) {
            return;
        }
        lVar.a(i16, o("fail"));
    }

    public final void C(com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str, int i16, int i17) {
        String str2;
        if (i16 != -5) {
            str2 = i16 != -4 ? i16 != -3 ? i16 != -2 ? i16 != -1 ? "" : "args illegal" : "downloading" : "start download fail" : "create file fail";
        } else {
            str2 = "cdn download fail errCode:" + i17;
        }
        HashMap map = new HashMap();
        map.put("errMsg", str2);
        map.put("resource", str);
        String string = new JSONObject(map).toString();
        l71.l lVar2 = new l71.l();
        lVar2.p(lVar);
        lVar2.r(string);
        lVar2.m();
    }
}
