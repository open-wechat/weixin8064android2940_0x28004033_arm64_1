package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class e2 implements com.tencent.mm.plugin.appbrand.ipc.u {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f76932a;

    /* renamed from: b */
    public final /* synthetic */ int f76933b;

    /* renamed from: c */
    public final /* synthetic */ f2 f76934c;

    public e2(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, f2 f2Var) {
        this.f76932a = lVar;
        this.f76933b = i16;
        this.f76934c = f2Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.u
    public void onReceiveResult(AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) throws JSONException {
        String str;
        String str2;
        JSONArray jSONArray;
        JSApiBizChooseImage$ChooseResult jSApiBizChooseImage$ChooseResult = (JSApiBizChooseImage$ChooseResult) appBrandProxyUIProcessTask$ProcessResult;
        f2 f2Var = this.f76934c;
        int i16 = this.f76933b;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f76932a;
        if (jSApiBizChooseImage$ChooseResult == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JSApiBizChooseImage", "chooseMedia fail, onReceiveResult result is null", null);
            f2Var.getClass();
            str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str != null ? str : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 4);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            lVar.a(i16, f2Var.u(str2, jSONObject));
            return;
        }
        if (jSApiBizChooseImage$ChooseResult.f76789d != -1) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JSApiBizChooseImage", "select failed, onReceiveResult", null);
            f2Var.getClass();
            str = TextUtils.isEmpty(null) ? "fail:jsapi returns empty data" : null;
            str2 = str != null ? str : "";
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 107);
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            lVar.a(i16, f2Var.u(str2, jSONObject2));
            return;
        }
        String str5 = jSApiBizChooseImage$ChooseResult.f76790e;
        try {
            jSONArray = new JSONArray(jSApiBizChooseImage$ChooseResult.f76791f);
        } catch (JSONException e18) {
            String message = e18.getMessage();
            if (message == null) {
                message = "null";
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JSApiBizChooseImage", "parse json error = ".concat(message), null);
            jSONArray = null;
        }
        if (jSONArray != null) {
            HashMap map = new HashMap();
            map.put("type", str5);
            map.put("tempFiles", jSONArray);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JSApiBizChooseImage", "chooseMedia ok, type:%s, localIds:%s", str5, jSONArray);
            f2Var.getClass();
            String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
            map.put("errno", 0);
            lVar.a(i16, f2Var.t("ok", map));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JSApiBizChooseImage", "localIds is null", null);
        f2Var.getClass();
        str = TextUtils.isEmpty(null) ? "fail:jsapi returns empty data" : null;
        str2 = str != null ? str : "";
        String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("errno", 107);
        } catch (Exception e19) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e19);
        }
        lVar.a(i16, f2Var.u(str2, jSONObject3));
    }
}
