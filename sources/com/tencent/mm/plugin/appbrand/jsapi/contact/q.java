package com.tencent.mm.plugin.appbrand.jsapi.contact;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class q extends com.tencent.mm.plugin.appbrand.jsapi.f {

    @Deprecated
    public static final int CTRL_INDEX = 72;

    @Deprecated
    public static final String NAME = "chooseContact";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        if (lVar == null || jSONObject == null) {
            return;
        }
        Activity activityA = mt4.a.a(lVar.getContext());
        if (activityA == null) {
            lVar.a(i16, "fail:internal error invalid android context");
            return;
        }
        if (Build.VERSION.SDK_INT < 30) {
            C(lVar, activityA, jSONObject, i16);
        } else if (u3.j.a(activityA, "android.permission.READ_CONTACTS") == 0) {
            C(lVar, activityA, jSONObject, i16);
        } else {
            ue.h.a(activityA).c(lVar, "android.permission.READ_CONTACTS", new o(this, lVar, activityA, jSONObject, i16));
        }
    }

    public final void C(com.tencent.mm.plugin.appbrand.jsapi.l lVar, Activity activity, JSONObject jSONObject, int i16) {
        ue.h hVarA = ue.h.a(activity);
        Intent intent = new Intent("android.intent.action.PICK");
        intent.setType("vnd.android.cursor.dir/phone_v2");
        hVarA.j(intent, new p(lVar, i16, this));
    }
}
