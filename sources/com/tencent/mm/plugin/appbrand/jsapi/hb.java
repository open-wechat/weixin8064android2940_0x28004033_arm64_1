package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class hb extends f {
    private static final int CTRL_INDEX = 1289;
    private static final String NAME = "publishWeChatStateDirectly";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        String str;
        String str2;
        SetTextStatusParams setTextStatusParams;
        h21.r rVarP;
        com.tencent.mm.vfs.r6 absoluteFile;
        String strO;
        h21.r rVarP2;
        AppBrandInitConfigWC appBrandInitConfigWCA0;
        AppBrandInitConfigWC appBrandInitConfigWCA02;
        AppBrandInitConfigWC appBrandInitConfigWCA03;
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) lVar;
        if (c0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiPublishWeChatStateDirectly", "invoke, env is null", null);
            return;
        }
        String appId = c0Var.getAppId();
        String str3 = appId == null ? "" : appId;
        com.tencent.mm.plugin.appbrand.k6 k6VarI0 = c0Var.I0();
        String str4 = (k6VarI0 == null || (appBrandInitConfigWCA03 = k6VarI0.a0()) == null) ? null : appBrandInitConfigWCA03.f28810x;
        String str5 = str4 == null ? "" : str4;
        com.tencent.mm.plugin.appbrand.k6 k6VarI02 = c0Var.I0();
        int i17 = k6VarI02 != null ? k6VarI02.f70472o.f72851g : 0;
        com.tencent.mm.plugin.appbrand.k6 k6VarI03 = c0Var.I0();
        int i18 = (k6VarI03 == null || (appBrandInitConfigWCA02 = k6VarI03.a0()) == null) ? 0 : appBrandInitConfigWCA02.L;
        com.tencent.mm.plugin.appbrand.k6 k6VarI04 = c0Var.I0();
        String strQ = k6VarI04 != null ? k6VarI04.Q() : null;
        if (strQ == null) {
            strQ = "";
        }
        if (i17 == 0) {
            str = strQ;
        } else {
            str = strQ + '\u00b7' + com.tencent.mm.plugin.appbrand.appcache.p.a(i17);
        }
        StringBuilder sb6 = new StringBuilder("prepareParams, rawAppName: ");
        sb6.append(strQ);
        sb6.append(", appName: ");
        sb6.append(str);
        sb6.append(", content = ");
        sb6.append(jSONObject != null ? jSONObject.toString() : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiPublishWeChatStateDirectly", sb6.toString(), null);
        com.tencent.mm.plugin.appbrand.k6 k6VarI05 = c0Var.I0();
        String str6 = (k6VarI05 == null || (appBrandInitConfigWCA0 = k6VarI05.a0()) == null) ? null : appBrandInitConfigWCA0.f72850f;
        String str7 = str6 == null ? "" : str6;
        if (jSONObject == null) {
            com.tencent.mm.plugin.appbrand.k6 k6VarI06 = c0Var.I0();
            String strB = (k6VarI06 == null || (rVarP2 = k6VarI06.P()) == null) ? null : rVarP2.b();
            if (strB == null) {
                strB = "";
            }
            setTextStatusParams = new SetTextStatusParams(null, null, null, strB, null, null, false, str3, str5, i17, i18, str, str7, false, null, 24695, null);
        } else {
            String str8 = str;
            String strA = ue.e.a(jSONObject, "state");
            String strA2 = ue.e.a(jSONObject, "imgUrl");
            if (wk5.i0.x(strA2, "wxfile://", false, 2, null)) {
                com.tencent.mm.plugin.appbrand.appstorage.t1 fileSystem = c0Var.getFileSystem();
                str2 = (fileSystem == null || (absoluteFile = fileSystem.getAbsoluteFile(strA2)) == null || (strO = absoluteFile.o()) == null) ? "" : strO;
            } else {
                str2 = strA2;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiPublishWeChatStateDirectly", "prepareParams, rawThumbUrl: " + strA2 + ", thumbUrl: " + str2, null);
            String strA3 = ue.e.a(jSONObject, "desc");
            com.tencent.mm.plugin.appbrand.k6 k6VarI07 = c0Var.I0();
            String strB2 = (k6VarI07 == null || (rVarP = k6VarI07.P()) == null) ? null : rVarP.b();
            setTextStatusParams = new SetTextStatusParams(strA, str2, strA3, ue.e.b(jSONObject, "url", strB2 != null ? strB2 : ""), ue.e.a(jSONObject, "verifyInfo"), ue.e.a(jSONObject, "activityId"), true, str3, str5, i17, i18, str8, str7, false, null, 24576, null);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiPublishWeChatStateDirectly", "prepareParams, setTextStatusParams: " + setTextStatusParams, null);
        Context f139119d = c0Var.getF139119d();
        if (f139119d == null) {
            f139119d = com.tencent.mm.sdk.platformtools.a3.f181960a;
        }
        kotlin.jvm.internal.o.d(f139119d);
        gb gbVar = new gb(c0Var, i16, this);
        DoSetTextStatusRequest doSetTextStatusRequest = new DoSetTextStatusRequest(setTextStatusParams);
        fb fbVar = new fb(gbVar);
        Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
        AppBrandProcessProxyUI.N6(f139119d, AppBrandProcessProxyUI.class, doSetTextStatusRequest, fbVar, null);
    }
}
