package com.tencent.mm.plugin.appbrand.jsapi;

import android.app.Activity;
import android.content.Intent;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class ic extends f {

    @Deprecated
    public static final int CTRL_INDEX = 990;

    @Deprecated
    public static final String NAME = "sendRedCoverAppMsg";

    /* renamed from: g, reason: collision with root package name */
    public final String f76524g = "MicroMsg.JsApiSendRedCoverAppMsg";

    /* renamed from: h, reason: collision with root package name */
    public final int f76525h = je.a.a(this);

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        c0 c0Var = (c0) lVar;
        kotlin.jvm.internal.o.d(c0Var);
        Activity activityU = c0Var.getRuntime().U();
        String str = this.f76524g;
        if (activityU == null) {
            c0Var.a(i16, o("fail:internal error invalid android context"));
            com.tencent.mm.sdk.platformtools.m2.e(str, "mmActivity is null, invoke fail!", null);
            return;
        }
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        h0Var.f292782d = jSONObject != null ? jSONObject.optString("receiveuri") : null;
        com.tencent.mm.sdk.platformtools.m2.j(str, "receive uri: " + ((String) h0Var.f292782d), null);
        Intent intent = new Intent();
        intent.putExtra("Select_Conv_Type", 3);
        intent.putExtra("select_is_ret", false);
        intent.putExtra("mutil_select_is_ret", false);
        intent.putExtra("scene_from", 12);
        ue.h.a(activityU).f(new hc(this, c0Var, i16, h0Var));
        oq4.l.v(activityU, ".ui.transmit.SelectConversationUI", intent, this.f76525h);
    }
}
