package com.tencent.mm.plugin.appbrand.jsapi.finder;

import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.protocal.protobuf.FinderUserPageResponse;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gl.d4;
import org.json.JSONObject;
import wq4.ct2;

/* loaded from: classes6.dex */
public class g extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "fetchFinderProfileFeed";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        t8 t8Var = (t8) lVar;
        m2.j("MicroMsg.Finder.JsApiFetchFinderProfileFeed", "JsApiFetchFinderProfileFeed", null);
        if (jSONObject == null) {
            t8Var.a(i16, o("fail:data is null or nil"));
            return;
        }
        String strOptString = jSONObject.optString(d4.COL_USERNAME, "");
        if (x8.K0(strOptString)) {
            t8Var.a(i16, o("fail:username is null or nil"));
            return;
        }
        String strOptString2 = jSONObject.optString("maxId", "");
        if (x8.K0(strOptString2)) {
            t8Var.a(i16, o("fail:maxId is null or nil"));
            return;
        }
        ct2 ct2Var = new ct2();
        ct2Var.set(2, Long.valueOf(Long.valueOf(strOptString2).longValue()));
        ct2Var.set(1, strOptString);
        com.tencent.mm.modelbase.l lVar2 = new com.tencent.mm.modelbase.l();
        lVar2.f66577d = 3736;
        lVar2.f66576c = "${FinderCgiConstants.CGI_PRE}/finderuserpage";
        lVar2.f66574a = ct2Var;
        lVar2.f66575b = new FinderUserPageResponse();
        ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(lVar2.a(), new f(this, t8Var, i16));
    }
}
