package com.tencent.mm.plugin.game.luggage.jsapi;

import android.os.Bundle;
import com.tencent.tmassistantsdk.openSDK.OpenSDKTool4Assistant;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class f4 extends com.tencent.mm.plugin.webview.luggage.jsapi.q5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bundle f131228a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f131229b;

    public f4(g4 g4Var, Bundle bundle, com.tencent.mm.ipcinvoker.r rVar) {
        this.f131228a = bundle;
        this.f131229b = rVar;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.q5
    public void a(String str, JSONObject jSONObject) {
        Bundle bundle = this.f131228a;
        if (jSONObject != null) {
            bundle.putString("ret", jSONObject.toString());
        } else {
            bundle.putBoolean(oa.b.SUCCESS, false);
            bundle.putString(OpenSDKTool4Assistant.EXTRA_ERROR_MSG, str);
        }
        this.f131229b.a(bundle);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.q5
    public void b(String str, JSONObject jSONObject) {
    }
}
