package com.tencent.mm.plugin.appbrand.jsapi.finder;

import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gl.d4;
import org.json.JSONObject;
import wq4.mf2;
import wq4.ms0;
import wq4.nf2;
import wq4.ta2;

/* loaded from: classes6.dex */
public class x extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "modifyFinderAccountNickname";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        t8 t8Var = (t8) lVar;
        m2.j("MicroMsg.Finder.JsApiModifyFinderAccountNickname", "JsApiModifyFinderAccountNickname", null);
        if (jSONObject == null) {
            t8Var.a(i16, o("fail:data is null or nil"));
            return;
        }
        String strOptString = jSONObject.optString(d4.COL_USERNAME, "");
        if (x8.K0(strOptString)) {
            t8Var.a(i16, o("fail:username is null or nil"));
            return;
        }
        String strOptString2 = jSONObject.optString("nickname", "");
        if (x8.K0(strOptString2)) {
            t8Var.a(i16, o("fail:nickname is null or nil"));
            return;
        }
        String strOptString3 = jSONObject.optString("signature", "");
        if (x8.K0(strOptString3)) {
            t8Var.a(i16, o("fail:signature is null or nil"));
            return;
        }
        ta2 ta2Var = new ta2();
        ta2Var.set(0, strOptString2);
        ta2Var.set(1, strOptString3);
        ms0 ms0Var = new ms0();
        ms0Var.set(0, 1);
        try {
            ms0Var.set(1, com.tencent.mm.protobuf.g.b(ta2Var.toByteArray()));
        } catch (Exception unused) {
        }
        mf2 mf2Var = new mf2();
        mf2Var.set(1, strOptString);
        mf2Var.getList(2).add(ms0Var);
        com.tencent.mm.modelbase.l lVar2 = new com.tencent.mm.modelbase.l();
        lVar2.f66577d = 3870;
        lVar2.f66576c = "${FinderCgiConstants.CGI_PRE}/finderoplog";
        lVar2.f66574a = mf2Var;
        lVar2.f66575b = new nf2();
        ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(lVar2.a(), new w(this, t8Var, i16));
    }
}
