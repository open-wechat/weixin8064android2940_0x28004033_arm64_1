package com.tencent.mm.plugin.appbrand.jsapi;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class t6 extends f {
    private static final int CTRL_INDEX = 1248;
    private static final String NAME = "jumpToWCPayMessage";

    /* renamed from: g, reason: collision with root package name */
    public final int f78555g = je.a.a(this);

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        c0 c0Var = (c0) lVar;
        if (c0Var == null || jSONObject == null) {
            return;
        }
        Activity activityU = c0Var.getRuntime().U();
        if (activityU == null) {
            c0Var.a(i16, "jumpToWCPayMessage:fail");
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiJumpToWCPayMessage", "context null", null);
            return;
        }
        ue.h.a(activityU).f(new s6(this, c0Var, i16));
        Bundle bundle = new Bundle();
        bundle.putString("appId", c0Var.getAppId());
        bundle.putString("timeStamp", jSONObject.optString("timeStamp"));
        bundle.putString("packageExt", jSONObject.optString("package"));
        bundle.putString("nonceStr", jSONObject.optString("nonceStr"));
        bundle.putString("paySignature", jSONObject.optString("paySign"));
        bundle.putString("signtype", jSONObject.optString("signType"));
        bundle.putString("jsapiName", NAME);
        oq4.l.n(activityU, "wallet_index", ".ui.WalletOpenViewProxyUI", new Intent().putExtras(bundle), this.f78555g);
    }
}
