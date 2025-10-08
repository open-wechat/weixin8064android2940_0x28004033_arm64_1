package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import android.content.Intent;
import android.content.pm.Signature;
import android.os.Bundle;
import com.tencent.mm.app.f7;
import com.tencent.mm.autogen.events.Launch3RdAppEvent;
import com.tencent.mm.opensdk.constants.Build;
import com.tencent.mm.opensdk.modelmsg.WXAppExtendObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import dl.li;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class z1 extends s5 {
    @Override // zc.c
    public String b() {
        return "launch3rdApp";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, q5 q5Var) {
        Signature signature;
        String strG;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLaunch3RdApp", "invokeInMM", null);
        JSONObject jSONObjectE = com.tencent.mm.plugin.webview.luggage.util.g.e(str);
        if (jSONObjectE == null) {
            q5Var.a("invalid_data", null);
            return;
        }
        int iOptInt = jSONObjectE.optInt("type");
        String strOptString = jSONObjectE.optString("appID");
        if (iOptInt == 0) {
            String strOptString2 = jSONObjectE.optString("extInfo");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLaunch3RdApp", "appid:[%s], extinfo:[%s]", strOptString, strOptString2);
            if (x8.K0(strOptString)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiLaunch3RdApp", "appid is null or nil", null);
                q5Var.a("fail", null);
                return;
            }
            if (!((f7) wi4.a.f392261b).fa(com.tencent.mm.sdk.platformtools.a3.f181960a, strOptString)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiLaunch3RdApp", "app is not installed, appid:[%s]", strOptString);
                q5Var.a("fail", null);
                return;
            }
            WXAppExtendObject wXAppExtendObject = new WXAppExtendObject();
            wXAppExtendObject.extInfo = strOptString2;
            WXMediaMessage wXMediaMessage = new WXMediaMessage(wXAppExtendObject);
            wXMediaMessage.sdkVer = Build.SDK_INT;
            wXMediaMessage.messageExt = strOptString2;
            Launch3RdAppEvent launch3RdAppEvent = new Launch3RdAppEvent();
            li liVar = launch3RdAppEvent.f51808g;
            liVar.f213510a = wXMediaMessage;
            liVar.f213511b = strOptString;
            liVar.f213513d = context;
            liVar.f213514e = new x1(this, q5Var);
            launch3RdAppEvent.e();
            return;
        }
        if (iOptInt != 1) {
            q5Var.a("invalid_type", null);
            return;
        }
        String strOptString3 = jSONObjectE.optString("signature");
        String strOptString4 = jSONObjectE.optString(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME);
        String strOptString5 = jSONObjectE.optString("param");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLaunch3RdApp", "doLaunch3RdApp, signature:[%s], packageName:[%s], param:[%s]", strOptString3, strOptString4, strOptString5);
        if (x8.K0(strOptString3) || x8.K0(strOptString4)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiLaunch3RdApp", "doLaunch3RdApp invalid_args", null);
            q5Var.a("invalid_args", null);
            return;
        }
        if (!com.tencent.mm.pluginsdk.model.app.k1.f(context, strOptString4)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiLaunch3RdApp", "doLaunch3RdApp not_install", null);
            if (!x8.v0(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
                q5Var.a("not_install", null);
                return;
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiLaunch3RdApp", "doLaunch3RdApp isAffectedByPackageVisibility", null);
                f(context, strOptString4, jSONObjectE, strOptString5, q5Var);
                return;
            }
        }
        Signature[] signatureArrA = com.tencent.mm.pluginsdk.model.app.c.a(context, strOptString4, false);
        if (signatureArrA != null && (signature = signatureArrA[0]) != null && (strG = rj.k.g(signature.toByteArray())) != null && strG.equalsIgnoreCase(strOptString3)) {
            f(context, strOptString4, jSONObjectE, strOptString5, q5Var);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiLaunch3RdApp", "doLaunch3RdApp signature_mismatch", null);
            q5Var.a("signature_mismatch", null);
        }
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }

    public final void f(Context context, String str, JSONObject jSONObject, String str2, q5 q5Var) {
        Intent launchIntentForPackage;
        String strOptString = jSONObject.optString("currentUrl");
        String strOptString2 = jSONObject.optString("preVerifyAppId");
        try {
            launchIntentForPackage = com.tencent.mm.sdk.platformtools.a3.f181960a.getPackageManager().getLaunchIntentForPackage(str);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiLaunch3RdApp", "doLaunch3RdApp getLaunchIntentForPackage, %s", e16.getMessage());
        }
        if (launchIntentForPackage == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiLaunch3RdApp", "doLaunch3RdApp  intent == null, pkg:" + str, null);
            q5Var.a("fail", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLaunch3RdApp", "doLaunch3RdApp  intent != null, pkg:" + str, null);
        Bundle bundle = new Bundle();
        com.tencent.mm.pluginsdk.model.app.k1.i(bundle, str2);
        launchIntentForPackage.putExtras(bundle);
        launchIntentForPackage.addFlags(268435456);
        Bundle bundle2 = new Bundle();
        bundle2.putString("current_page_url", strOptString);
        bundle2.putString("current_page_appid", strOptString2);
        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
        y1 y1Var = new y1(this, str, q5Var);
        ((cs.c) i0Var).getClass();
        com.tencent.mm.pluginsdk.model.app.w.u(context, launchIntentForPackage, null, y1Var, bundle2);
    }
}
