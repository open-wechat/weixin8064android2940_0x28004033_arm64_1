package com.tencent.mm.plugin.appbrand.jsapi.game;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import com.tencent.mm.plugin.appbrand.ipc.u;
import com.tencent.mm.plugin.appbrand.jsapi.game.JsApiOpenGameDetail$OpenGameDetailTask;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import org.json.JSONException;
import org.json.JSONObject;
import rd5.t0;

/* loaded from: classes8.dex */
public class a implements u {

    /* renamed from: a */
    public final /* synthetic */ t8 f76462a;

    /* renamed from: b */
    public final /* synthetic */ int f76463b;

    /* renamed from: c */
    public final /* synthetic */ f f76464c;

    public a(f fVar, t8 t8Var, int i16) {
        this.f76464c = fVar;
        this.f76462a = t8Var;
        this.f76463b = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.u
    public void onReceiveResult(AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) throws JSONException {
        String str;
        String str2;
        JsApiOpenGameDetail$OpenGameDetailTask.OpenGameDetailResult openGameDetailResult = (JsApiOpenGameDetail$OpenGameDetailTask.OpenGameDetailResult) appBrandProxyUIProcessTask$ProcessResult;
        if (openGameDetailResult == null) {
            m2.e("MicroMsg.JsApiOpenGameDetail", "onReceiveResult is null", null);
            t8 t8Var = this.f76462a;
            int i16 = this.f76463b;
            f fVar = this.f76464c;
            fVar.getClass();
            str = TextUtils.isEmpty("fail") ? null : "fail";
            str2 = str != null ? str : "";
            String str3 = z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 8);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            t8Var.a(i16, fVar.u(str2, jSONObject));
            return;
        }
        m2.j("MicroMsg.JsApiOpenGameDetail", "onReceiveResult:%b", Boolean.valueOf(openGameDetailResult.f76459d));
        if (openGameDetailResult.f76459d) {
            t8 t8Var2 = this.f76462a;
            int i17 = this.f76463b;
            f fVar2 = this.f76464c;
            fVar2.getClass();
            TextUtils.isEmpty("ok");
            String str4 = z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 0);
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            t8Var2.a(i17, fVar2.u("ok", jSONObject2));
            return;
        }
        if (openGameDetailResult.f76461f.equals("showAlert")) {
            f fVar3 = this.f76464c;
            Context f139119d = this.f76462a.getF139119d();
            String str5 = openGameDetailResult.f76460e;
            fVar3.getClass();
            ((t0) t0.f344539d).B(new b(fVar3, f139119d, str5));
        }
        t8 t8Var3 = this.f76462a;
        int i18 = this.f76463b;
        f fVar4 = this.f76464c;
        String str6 = "fail:" + openGameDetailResult.f76460e;
        fVar4.getClass();
        str = TextUtils.isEmpty(str6) ? null : str6;
        str2 = str != null ? str : "";
        String str7 = z.f182616a;
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("errno", 8);
        } catch (Exception e18) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
        }
        t8Var3.a(i18, fVar4.u(str2, jSONObject3));
    }
}
