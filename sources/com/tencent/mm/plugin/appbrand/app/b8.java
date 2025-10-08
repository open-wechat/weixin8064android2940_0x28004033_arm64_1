package com.tencent.mm.plugin.appbrand.app;

import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import com.tencent.luggage.sdk.processes.LuggageServiceType;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.jsapi.h5_interact.SendDataToMiniProgramFromH5Event;
import com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

@cv4.b(dependencies = {PluginAppBrand.class})
/* loaded from: classes8.dex */
public class b8 extends bv4.w implements com.tencent.mm.plugin.appbrand.service.q4 {
    public static boolean aa(String str, lf0.g gVar) {
        try {
            lf0.g gVar2 = new lf0.g(gVar.optString("invokeData"));
            String strOptString = gVar2.optString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
            lf0.g gVar3 = new lf0.g(gVar2.optString("args"));
            if (!"standaloneFunctionalDirectApi".equals(strOptString)) {
                return false;
            }
            ec1.e.a(str, ec1.d.valueOf(gVar3.optString("standaloneDirectApiType")), gVar3);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.service.q4
    public void F6(List list) {
        com.tencent.mm.plugin.appbrand.config.p.c(list, h21.w0.MP_PRELOAD, null).b(new f8(this));
    }

    @Override // com.tencent.mm.plugin.appbrand.service.q4
    public void Gf(int i16, String str, Object obj) throws JSONException {
        com.tencent.mm.plugin.appbrand.jsapi.webview.o oVar;
        SparseArray sparseArray = com.tencent.mm.plugin.appbrand.jsapi.webview.a.f78942a;
        SparseArray sparseArray2 = com.tencent.mm.plugin.appbrand.jsapi.webview.a.f78942a;
        synchronized (sparseArray2) {
            oVar = (com.tencent.mm.plugin.appbrand.jsapi.webview.o) sparseArray2.get(i16);
        }
        if (oVar != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("htmlId", oVar.getCoverViewId());
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, str);
            jSONObject.put("arg", obj);
            oVar.i0(jSONObject);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.service.q4
    public void L9(final String str, final o0.a aVar) {
        if (!TextUtils.isEmpty(str)) {
            com.tencent.mm.plugin.appbrand.appcache.q7.a(true, new Runnable() { // from class: com.tencent.mm.plugin.appbrand.app.b8$$a
                @Override // java.lang.Runnable
                public final void run() {
                    AppBrandInitConfigWC appBrandInitConfigWCH = com.tencent.mm.plugin.appbrand.task.s0.B().H(str);
                    o0.a aVar2 = aVar;
                    if (appBrandInitConfigWCH == null) {
                        if (aVar2 != null) {
                            aVar2.apply("fail miniprogram not running");
                            return;
                        }
                        return;
                    }
                    if (aVar2 != null) {
                        aVar2.apply("ok");
                    }
                    LaunchParcel launchParcelA = h21.f0.a(appBrandInitConfigWCH);
                    launchParcelA.Z = true;
                    ((com.tencent.mm.plugin.appbrand.launching.a) com.tencent.mm.plugin.appbrand.launching.precondition.x.f80161a).a(com.tencent.mm.sdk.platformtools.a3.f181960a, launchParcelA);
                }
            });
        } else if (aVar != null) {
            aVar.apply("fail invalid appId");
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.service.q4
    public e65.q T1(String str) {
        return ma5.h.a().s(new d8(this, str));
    }

    @Override // com.tencent.mm.plugin.appbrand.service.q4
    public void Tf(String str) {
        com.tencent.mm.plugin.appbrand.task.s0.B().O(LuggageServiceType.f29142e, com.tencent.mm.plugin.appbrand.service.r5.f83595s);
    }

    @Override // com.tencent.mm.plugin.appbrand.service.q4
    public void ac(String str, String str2, int i16) {
        SendDataToMiniProgramFromH5Event sendDataToMiniProgramFromH5Event = new SendDataToMiniProgramFromH5Event();
        sendDataToMiniProgramFromH5Event.f76494d = str;
        sendDataToMiniProgramFromH5Event.f76495e = str2;
        sendDataToMiniProgramFromH5Event.f76496f = i16;
        com.tencent.mm.plugin.appbrand.ipc.j0.b(str, sendDataToMiniProgramFromH5Event);
    }

    public int da() {
        if (!rg0.j1.b().f345558p || !bv4.n0.h(j11.q0.class)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.ServiceForWebView", "getWxaCommLibVersion, invalid account status, stack:%s", Log.getStackTraceString(new Throwable()));
            return -1;
        }
        ICommLibReader iCommLibReaderA = com.tencent.mm.plugin.appbrand.appcache.e7.a();
        if (iCommLibReaderA == null) {
            try {
                com.tencent.mm.plugin.appbrand.appcache.c7.c();
                iCommLibReaderA = com.tencent.mm.plugin.appbrand.appcache.e7.a();
            } catch (nt0.c unused) {
                return -1;
            }
        }
        if (iCommLibReaderA == null) {
            return -1;
        }
        return iCommLibReaderA.i();
    }

    @Override // com.tencent.mm.plugin.appbrand.service.q4
    public void tf(String str, String str2, com.tencent.mm.plugin.appbrand.service.p4 p4Var) {
        if (TextUtils.isEmpty(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.ServiceForWebView", "privateOpenWeappFunctionalPage invalid uuid", null);
        } else {
            ma5.h.a().i(new h8(this, str, str2, p4Var)).B();
        }
    }
}
