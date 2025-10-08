package com.tencent.mm.plugin.appbrand.jsapi.pay;

import android.content.Intent;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class d1 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 820;
    public static final String NAME = "requestFacetoFacePayment";

    /* renamed from: g, reason: collision with root package name */
    public final int f77722g = je.a.a(this);

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) lVar;
        if (c0Var == null) {
            return;
        }
        if (c0Var.I0() == null) {
            c0Var.a(i16, o("fail:internal error"));
            return;
        }
        if (jSONObject == null) {
            c0Var.a(i16, o("fail:invalid data"));
            return;
        }
        String strOptString = jSONObject.optString("confirm_token");
        if (TextUtils.isEmpty(strOptString)) {
            c0Var.a(i16, o("fail:confirm_token is empty"));
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("key_app_id", c0Var.I0().f70470m);
        intent.putExtra("key_confirm_id", strOptString);
        ue.h.a(c0Var.getF139119d()).f(new c1(this, new WeakReference(c0Var), i16));
        oq4.l.n(c0Var.getF139119d(), "remittance", ".ui.F2FAppBrandRemittanceUI", intent, this.f77722g);
    }
}
