package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Bundle;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class sb implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ c0 f78024d;

    /* renamed from: e */
    public final /* synthetic */ int f78025e;

    /* renamed from: f */
    public final /* synthetic */ tb f78026f;

    public sb(c0 c0Var, int i16, tb tbVar) {
        this.f78024d = c0Var;
        this.f78025e = i16;
        this.f78026f = tbVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) throws JSONException {
        String string;
        Bundle bundle = (Bundle) obj;
        if (bundle == null || (string = bundle.getString("ret")) == null) {
            string = "fail";
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiRequestPayAuthen", "callback ret is\uff1a%s", string);
        boolean zB = kotlin.jvm.internal.o.b(string, "ok");
        tb tbVar = this.f78026f;
        int i16 = this.f78025e;
        c0 c0Var = this.f78024d;
        if (!zB) {
            tbVar.getClass();
            TextUtils.isEmpty("fail");
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", -1);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            c0Var.a(i16, tbVar.u("fail", jSONObject));
            return;
        }
        tbVar.getClass();
        String str2 = TextUtils.isEmpty(null) ? "ok" : null;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("errno", 0);
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
        }
        c0Var.a(i16, tbVar.u(str2, jSONObject2));
    }
}
