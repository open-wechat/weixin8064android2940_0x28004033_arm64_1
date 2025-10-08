package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mm.media.model.AppBrandMediaSource;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.ipc.MMToClientEvent;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;
import wq4.q17;

/* loaded from: classes8.dex */
public class l6 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 787;
    public static final String NAME = "previewMedia";

    /* renamed from: g, reason: collision with root package name */
    public final int f77076g = je.a.a(this);

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f77077h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    public final HashMap f77078i = new HashMap();

    /* renamed from: m, reason: collision with root package name */
    public final Object f77079m = new Object();

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws IOException {
        int iIntValue;
        l31.a aVar;
        l31.e eVar;
        t8 t8Var = (t8) lVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiPreviewMedia", "previewMedia data:%s", jSONObject);
        AppBrandInitConfigWC appBrandInitConfigWC = (AppBrandInitConfigWC) t8Var.getRuntime().a0();
        if (appBrandInitConfigWC != null && appBrandInitConfigWC.k() && (aVar = (l31.a) t8Var.l0().P0(l31.a.class)) != null && (eVar = ((l31.t) aVar).f295526x) != null) {
            q17 q17Var = eVar.f295515a;
            if (q17Var != null && q17Var.f407927d) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiPreviewMedia", "addCustomDataListener to report canvas data", null);
                String appId = t8Var.getAppId();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OnStartReportCanvasDataEvent", "startListeningOperationEvent, appId:%s", appId);
                if (j31.d.f276510i == null) {
                    j31.d.f276510i = new j31.b(appId, t8Var);
                }
                MMToClientEvent.x(appId, j31.d.f276510i);
            }
        }
        String appId2 = t8Var.getAppId();
        Activity activityP0 = t8Var.p0();
        com.tencent.mm.plugin.appbrand.page.p5 p5VarL0 = t8Var.l0();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("sources");
        if (jSONArrayOptJSONArray == null || p5VarL0 == null || p5VarL0.L0() == null) {
            t8Var.a(i16, o("fail:invalid data"));
            return;
        }
        int length = jSONArrayOptJSONArray.length();
        String[] strArr = new String[length];
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i17 = 0; i17 < jSONArrayOptJSONArray.length(); i17++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i17);
            AppBrandMediaSource appBrandMediaSource = new AppBrandMediaSource();
            appBrandMediaSource.f64924d = jSONObjectOptJSONObject.optString("url");
            appBrandMediaSource.f64925e = jSONObjectOptJSONObject.optString("type");
            appBrandMediaSource.f64926f = jSONObjectOptJSONObject.optString("poster");
            appBrandMediaSource.f64927g = jSONObjectOptJSONObject.optString("thumbUrl");
            strArr[i17] = appBrandMediaSource.f64924d;
            if (!TextUtils.isEmpty(appBrandMediaSource.f64926f)) {
                com.tencent.mm.vfs.r6 absoluteFile = p5VarL0.getFileSystem().getAbsoluteFile(appBrandMediaSource.f64926f);
                if (absoluteFile != null) {
                    appBrandMediaSource.f64926f = absoluteFile.o();
                }
                if (appBrandMediaSource.f64926f.startsWith("http") && !arrayList2.contains(appBrandMediaSource.f64926f)) {
                    arrayList2.add(appBrandMediaSource.f64926f);
                }
            }
            if (!TextUtils.isEmpty(appBrandMediaSource.f64924d)) {
                com.tencent.mm.vfs.r6 absoluteFile2 = p5VarL0.getFileSystem().getAbsoluteFile(appBrandMediaSource.f64924d);
                if (absoluteFile2 != null) {
                    strArr[i17] = absoluteFile2.o();
                    appBrandMediaSource.f64924d = absoluteFile2.o();
                }
                if (appBrandMediaSource.f64924d.startsWith("http") && !"video".equalsIgnoreCase(appBrandMediaSource.f64925e) && !arrayList2.contains(appBrandMediaSource.f64924d)) {
                    arrayList2.add(appBrandMediaSource.f64924d);
                }
            }
            if (!TextUtils.isEmpty(appBrandMediaSource.f64927g)) {
                com.tencent.mm.vfs.r6 absoluteFile3 = p5VarL0.getFileSystem().getAbsoluteFile(appBrandMediaSource.f64927g);
                if (absoluteFile3 != null) {
                    appBrandMediaSource.f64927g = absoluteFile3.o();
                }
                if (appBrandMediaSource.f64927g.startsWith("http") && !arrayList2.contains(appBrandMediaSource.f64927g)) {
                    arrayList2.add(appBrandMediaSource.f64927g);
                }
            }
            arrayList.add(appBrandMediaSource);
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
        if (iIntValue < 0 || iIntValue >= length) {
            iIntValue = 0;
        }
        String[] strArrA = w71.a.a(strArr);
        String[] strArrB = w71.a.b(strArrA, strArr);
        int i26 = iIntValue >= strArrA.length ? 0 : iIntValue;
        if (!(activityP0 instanceof Activity)) {
            t8Var.a(i16, o("fail:internal error invalid android context"));
            return;
        }
        synchronized (this.f77079m) {
            this.f77077h.clear();
            this.f77078i.clear();
            if (strArrB.length > 0) {
                this.f77077h.addAll(Arrays.asList(strArrB));
            }
        }
        if (arrayList2.isEmpty()) {
            t8Var.a(i16, C(activityP0, p5VarL0, appId2, jSONObject, strArrA, i26, arrayList));
            return;
        }
        String[] strArr2 = (String[]) arrayList2.toArray(new String[0]);
        h6 h6Var = new h6(this, strArrA, arrayList, activityP0, p5VarL0, appId2, jSONObject, i26, t8Var, i16);
        ArrayList arrayList3 = new ArrayList(Arrays.asList(strArr2));
        for (String str : strArr2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiPreviewMedia", "getImageFromDiskCache url:%s", str);
            if (str.startsWith("http")) {
                p5VarL0.L.n(str, new j6(this, arrayList3, h6Var));
            }
        }
    }

    public final String C(Context context, com.tencent.mm.plugin.appbrand.page.p5 p5Var, String str, JSONObject jSONObject, String[] strArr, int i16, ArrayList arrayList) {
        boolean zOptBoolean = jSONObject.optBoolean("showmenu", true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiPreviewMedia", "showmenu:%b", Boolean.valueOf(zOptBoolean));
        Intent intent = new Intent();
        intent.putExtra("nowUrl", strArr[i16]);
        intent.putParcelableArrayListExtra("mediaSource", arrayList);
        intent.putExtra("urlList", strArr);
        intent.putExtra("type", -255);
        intent.putExtra("isFromWebView", true);
        intent.putExtra("isFromAppBrand", true);
        int i17 = p5Var.L0().getResources().getConfiguration().orientation;
        int i18 = i17 == 2 ? 0 : i17 == 1 ? 1 : -1;
        intent.putExtra("KOrientation", i18);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiPreviewMedia", "KOrientation:%d", Integer.valueOf(i18));
        intent.putExtra("showmenu", zOptBoolean);
        ia1.a aVar = (ia1.a) p5Var.b(ia1.a.class);
        if (aVar == null || x8.K0(aVar.D)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiPreviewMedia", "config.referer is null", null);
        } else {
            m7.a(p5Var, jSONObject, intent, aVar.D);
        }
        AppBrandInitConfigWC appBrandInitConfigWC = (AppBrandInitConfigWC) p5Var.getRuntime().a0();
        if (appBrandInitConfigWC != null) {
            intent.putExtra("wxaSessionId", appBrandInitConfigWC.f28806v);
            intent.putExtra("isFromAppBrandGame", appBrandInitConfigWC.k());
            AppBrandStatObject appBrandStatObject = appBrandInitConfigWC.R1;
            if (appBrandStatObject != null) {
                intent.putExtra("wxaScene", appBrandStatObject.f82713f);
            }
        }
        intent.putExtra("shouldShowScanQrCodeMenu", true);
        intent.putExtra("scanQrCodeGetA8KeyScene", 44);
        Bundle bundle = new Bundle();
        bundle.putInt("stat_scene", 6);
        bundle.putString("stat_app_id", str);
        bundle.putString("stat_url", p5Var.e1());
        bundle.putString("wxappPathWithQuery", p5Var.f1());
        intent.putExtra("_stat_obj", bundle);
        intent.setClassName(context, "com.tencent.mm.plugin.subapp.ui.gallery.GestureGalleryUI");
        try {
            int length = intent.getExtras().toString().length();
            if (length > 524288) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiPreviewMedia", "data too large size:%d", Integer.valueOf(length));
                return o("fail:data too large");
            }
            ue.h.a(context).f(new i6(this));
            oq4.l.o(context, "subapp", ".ui.gallery.GestureGalleryUI", intent, this.f77076g, false);
            return o("ok");
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiPreviewMedia", e16, "JsApiPreviewImage get size error", new Object[0]);
            return o("fail");
        }
    }
}
