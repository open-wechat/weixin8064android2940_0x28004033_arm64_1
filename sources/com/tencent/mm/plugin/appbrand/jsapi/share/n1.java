package com.tencent.mm.plugin.appbrand.jsapi.share;

import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class n1 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 798;
    public static final String NAME = "updateShareMenuToDo";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        t8 t8Var = (t8) lVar;
        p5 p5VarL0 = t8Var != null ? t8Var.l0() : null;
        if (p5VarL0 == null) {
            if (t8Var != null) {
                t8Var.a(i16, o("fail"));
                return;
            }
            return;
        }
        com.tencent.mm.plugin.appbrand.menu.t0 t0VarU0 = p5VarL0.U0(3);
        if (t0VarU0 == null) {
            t8Var.a(i16, o("fail:menu item do not exist"));
            return;
        }
        boolean zOptBoolean = jSONObject != null ? jSONObject.optBoolean("isToDoMessage", false) : false;
        String strOptString = jSONObject != null ? jSONObject.optString("toDoActivityId", "") : null;
        String str = strOptString != null ? strOptString : "";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiUpdateShareMenuToDo", "isToDoMessage=" + zOptBoolean + "  toDoActivityId=" + str, null);
        Boolean boolValueOf = Boolean.valueOf(zOptBoolean);
        nt0.i2 i2Var = t0VarU0.f81032d;
        i2Var.i("is_todo_message", boolValueOf);
        i2Var.i("share_todo_activity_id", str);
        t8Var.a(i16, o("ok"));
    }
}
