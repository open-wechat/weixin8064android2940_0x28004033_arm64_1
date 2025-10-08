package com.tencent.mm.plugin.appbrand.jsapi.share;

import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.v9;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class o1 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 464;
    public static final String NAME = "updateShareMenuUpdatable";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        t8 t8Var = (t8) lVar;
        p5 p5VarL0 = t8Var.l0();
        if (p5VarL0 == null) {
            t8Var.a(i16, o("fail"));
            return;
        }
        com.tencent.mm.plugin.appbrand.menu.t0 t0VarU0 = p5VarL0.U0(3);
        if (t0VarU0 == null) {
            t8Var.a(i16, o("fail:menu item do not exist"));
            return;
        }
        boolean zOptBoolean = jSONObject.optBoolean("updatable", false);
        String strOptString = jSONObject.optString("templateId", "");
        boolean zOptBoolean2 = jSONObject.optBoolean("isPrivateMessage", false);
        Boolean boolValueOf = Boolean.valueOf(zOptBoolean);
        nt0.i2 i2Var = t0VarU0.f81032d;
        i2Var.i("enable_share_with_updateable_msg", boolValueOf);
        i2Var.i("enable_share_with_updateable_msg_template_id", strOptString);
        i2Var.i("enable_share_with_private_msg", Boolean.valueOf(zOptBoolean2));
        boolean zOptBoolean3 = jSONObject.optBoolean("useForChatTool", false);
        String strOptString2 = jSONObject.optString("participant", "");
        int iOptInt = jSONObject.optInt("chooseType", 1);
        i2Var.i("share_useForChatTool", Boolean.valueOf(zOptBoolean3));
        i2Var.i("share_participant", strOptString2);
        i2Var.i("share_choose_type", Integer.valueOf(iOptInt));
        t8Var.a(i16, o("ok"));
        if (v9.f182561c) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiUpdateShareMenuUpdatable", "updateShareMenuUpdatable %s", jSONObject);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiUpdateShareMenuUpdatable", "update share menu updatable(%s) isPrivateMessage(%s)", Boolean.valueOf(zOptBoolean), Boolean.valueOf(zOptBoolean2));
    }
}
