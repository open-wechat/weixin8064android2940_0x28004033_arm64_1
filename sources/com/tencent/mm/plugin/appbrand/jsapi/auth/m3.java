package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.jsapi.oe;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.js3;

/* loaded from: classes8.dex */
public final class m3 extends n3 {

    /* renamed from: e */
    public final js3 f75174e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3(h4 sharedContext, js3 response) {
        super(sharedContext, null);
        kotlin.jvm.internal.o.g(sharedContext, "sharedContext");
        kotlin.jvm.internal.o.g(response, "response");
        this.f75174e = response;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.n3
    public void d() throws JSONException {
        h4 h4Var = this.f75074d;
        o0 o0Var = h4Var.f75107f;
        boolean z16 = x8.f182599a;
        o0Var.f75195i = System.currentTimeMillis();
        oe oeVar = h4Var.f75106e;
        j4 j4Var = h4Var.f75105d;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("data", this.f75174e.f402660e.i());
        o0 o0Var2 = h4Var.f75107f;
        o0Var2.getClass();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("queueLength", o0Var2.f75187a);
        jSONObject2.put("wxdataQueueTimestamp", o0Var2.f75188b);
        jSONObject2.put("wxdataDequeueTimestamp", o0Var2.f75189c);
        jSONObject2.put("isConfirm", o0Var2.f75190d);
        jSONObject2.put("beginCGITimestamp", o0Var2.f75191e);
        jSONObject2.put("CGICallbackTimestamp", o0Var2.f75192f);
        jSONObject2.put("beginCGITimestampAfterConfirm", o0Var2.f75193g);
        jSONObject2.put("CGICallbackTimestampAfterConfirm", o0Var2.f75194h);
        jSONObject2.put("wxlibCallbackTimestamp", o0Var2.f75195i);
        jSONObject.put("clientInfo", jSONObject2);
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = oeVar.f77595b;
        j4Var.getClass();
        String str = TextUtils.isEmpty(null) ? "ok" : null;
        if (str == null) {
            str = "";
        }
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        try {
            jSONObject.put("errno", 0);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        lVar.a(oeVar.f77598e, j4Var.u(str, jSONObject));
    }
}
