package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.ipc.MMToClientEvent;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import org.json.JSONArray;
import org.json.JSONObject;
import wq4.q17;

/* loaded from: classes8.dex */
public class g6 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 30;
    public static final String NAME = "previewImage";

    /* renamed from: g, reason: collision with root package name */
    public final int f76975g = je.a.a(this);

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws IOException {
        String strO;
        int iIntValue;
        l31.a aVar;
        l31.e eVar;
        t8 t8Var = (t8) lVar;
        AppBrandInitConfigWC appBrandInitConfigWC = (AppBrandInitConfigWC) t8Var.getRuntime().a0();
        if (appBrandInitConfigWC != null && appBrandInitConfigWC.k() && (aVar = (l31.a) t8Var.l0().P0(l31.a.class)) != null && (eVar = ((l31.t) aVar).f295526x) != null) {
            q17 q17Var = eVar.f295515a;
            if (q17Var != null && q17Var.f407927d) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiPreviewImage", "addCustomDataListener to report canvas data", null);
                String appId = t8Var.getAppId();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OnStartReportCanvasDataEvent", "startListeningOperationEvent, appId:%s", appId);
                if (j31.d.f276510i == null) {
                    j31.d.f276510i = new j31.b(appId, t8Var);
                }
                MMToClientEvent.x(appId, j31.d.f276510i);
            }
        }
        Activity activityP0 = t8Var.p0();
        com.tencent.mm.plugin.appbrand.page.p5 p5VarL0 = t8Var.l0();
        String appId2 = t8Var.getAppId();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("urls");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0 || p5VarL0 == null || p5VarL0.L0() == null) {
            strO = o("fail:invalid data");
        } else {
            int length = jSONArrayOptJSONArray.length();
            String[] strArr = new String[length];
            for (int i17 = 0; i17 < jSONArrayOptJSONArray.length(); i17++) {
                strArr[i17] = jSONArrayOptJSONArray.optString(i17);
            }
            Object objOpt = jSONObject.opt("current");
            if (objOpt instanceof Integer) {
                iIntValue = ((Integer) objOpt).intValue();
            } else if (objOpt instanceof String) {
                int i18 = 0;
                for (int i19 = 0; i19 < length; i19++) {
                    if (objOpt.equals(strArr[i19])) {
                        i18 = i19;
                    }
                }
                iIntValue = i18;
            } else {
                iIntValue = 0;
            }
            for (int i26 = 0; i26 < length; i26++) {
                com.tencent.mm.vfs.r6 absoluteFile = p5VarL0.getFileSystem().getAbsoluteFile(strArr[i26]);
                if (absoluteFile == null) {
                    absoluteFile = p5VarL0.getFileSystem().getPrivateAbsoluteFile(strArr[i26]);
                }
                if (absoluteFile != null) {
                    strArr[i26] = absoluteFile.o();
                }
            }
            String[] strArrA = w71.a.a(strArr);
            String[] strArrB = w71.a.b(strArrA, strArr);
            if (iIntValue >= strArrA.length) {
                iIntValue = 0;
            }
            if (activityP0 instanceof Activity) {
                boolean zOptBoolean = jSONObject.optBoolean("showmenu", true);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiPreviewImage", "showmenu:%b", Boolean.valueOf(zOptBoolean));
                Intent intent = new Intent();
                intent.putExtra("nowUrl", strArrA[iIntValue]);
                intent.putExtra("urlList", strArrA);
                intent.putExtra("type", -255);
                intent.putExtra("isFromWebView", true);
                intent.putExtra("isFromAppBrand", true);
                intent.putExtra("showmenu", zOptBoolean);
                int i27 = p5VarL0.L0().getResources().getConfiguration().orientation;
                int i28 = i27 == 2 ? 0 : i27 == 1 ? 1 : -1;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiPreviewImage", "KOrientation:%d", Integer.valueOf(i28));
                intent.putExtra("KOrientation", i28);
                ia1.a aVar2 = (ia1.a) p5VarL0.b(ia1.a.class);
                if (aVar2 == null || x8.K0(aVar2.D)) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiPreviewImage", "config.referer is null", null);
                } else {
                    m7.a(p5VarL0, jSONObject, intent, aVar2.D);
                }
                AppBrandInitConfigWC appBrandInitConfigWC2 = (AppBrandInitConfigWC) p5VarL0.getRuntime().a0();
                if (appBrandInitConfigWC2 != null) {
                    intent.putExtra("wxaSessionId", appBrandInitConfigWC2.f28806v);
                    intent.putExtra("isFromAppBrandGame", appBrandInitConfigWC2.k());
                    AppBrandStatObject appBrandStatObject = appBrandInitConfigWC2.R1;
                    if (appBrandStatObject != null) {
                        intent.putExtra("wxaScene", appBrandStatObject.f82713f);
                    }
                }
                intent.putExtra("shouldShowScanQrCodeMenu", true);
                intent.putExtra("scanQrCodeGetA8KeyScene", 44);
                Bundle bundle = new Bundle();
                bundle.putInt("stat_scene", 6);
                bundle.putString("stat_app_id", appId2);
                bundle.putString("stat_url", p5VarL0.e1());
                bundle.putString("wxappPathWithQuery", p5VarL0.f1());
                intent.putExtra("_stat_obj", bundle);
                intent.setClassName(activityP0, "com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI");
                try {
                    int length2 = intent.getExtras().toString().length();
                    if (length2 > 524288) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiPreviewImage", "data too large size:%d", Integer.valueOf(length2));
                        strO = o("fail:data too large");
                    } else {
                        ue.h.a(activityP0).f(new f6(this, strArrB));
                        oq4.l.o(activityP0, "subapp", ".ui.gallery.GestureGalleryUI", intent, this.f76975g, false);
                        strO = o("ok");
                    }
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiPreviewImage", e16, "JsApiPreviewImage get size error", new Object[0]);
                    strO = o("fail");
                }
            } else {
                strO = o("fail:internal error invalid android context");
            }
        }
        t8Var.a(i16, strO);
    }
}
