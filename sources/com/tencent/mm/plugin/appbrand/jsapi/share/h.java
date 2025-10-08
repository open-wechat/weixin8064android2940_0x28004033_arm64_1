package com.tencent.mm.plugin.appbrand.jsapi.share;

import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class h extends y {
    public static final int CTRL_INDEX = 73;
    public static final String NAME = "shareAppMessage";

    public static void N(String str, String str2, int i16, String str3, int i17, int i18) {
        com.tencent.mm.plugin.appbrand.report.s0.e(str, str2, i16, str3, x8.i1(), i17, i18);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.share.y
    public q C() {
        return new q();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.share.y
    public q F(com.tencent.mm.plugin.appbrand.service.c0 c0Var, JSONObject jSONObject) {
        q qVarF = super.F(c0Var, jSONObject);
        nt0.i2 i2Var = qVarF.f78320b.U0(3).f81032d;
        if (!i2Var.g("user_clicked_share_btn")) {
            throw new p("not allow to share");
        }
        i2Var.j("user_clicked_share_btn", false);
        return qVarF;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.share.y
    public void I(q qVar) {
        N(qVar.f78340v, qVar.f78326h, qVar.f78322d ? 16 : 2, "", 2, -1);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.share.y
    public void J(q qVar, int i16) {
        N(qVar.f78340v, qVar.f78326h, qVar.f78322d ? 16 : 2, "", 3, i16);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.share.y
    public void K(boolean z16, q qVar, String str) {
        if (z16) {
            N(qVar.f78340v, qVar.f78326h, str.toLowerCase().endsWith("@chatroom") ? 15 : 16, str + ":", 1, -1);
        } else {
            N(qVar.f78340v, qVar.f78326h, str.toLowerCase().endsWith("@chatroom") ? 9 : 2, "", 1, -1);
        }
        qVar.f78335q.c(qVar, z16);
    }
}
