package com.tencent.mm.plugin.game.luggage.jsapi;

import com.tencent.tmassistantsdk.openSDK.OpenSDKTool4Assistant;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class d4 extends com.tencent.mm.plugin.webview.luggage.jsapi.q5 {

    /* renamed from: a */
    public final /* synthetic */ e4 f131205a;

    public d4(e4 e4Var) {
        this.f131205a = e4Var;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.q5
    public void a(String str, JSONObject jSONObject) {
        e4 e4Var = this.f131205a;
        if (jSONObject != null) {
            e4Var.f131219a.putString("ret", jSONObject.toString());
        } else {
            e4Var.f131219a.putBoolean(oa.b.SUCCESS, false);
            e4Var.f131219a.putString(OpenSDKTool4Assistant.EXTRA_ERROR_MSG, str);
        }
        e4Var.f131220b.a(e4Var.f131219a);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.q5
    public void b(String str, JSONObject jSONObject) {
    }
}
