package com.tencent.mm.plugin.appbrand.jsapi.fakenative;

import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.autogen.events.NavigateBackMiniProgramEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dl.mk;
import java.util.HashMap;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class h extends com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.a {
    public static final int CTRL_INDEX = 592;
    public static final String NAME = "openBusinessView";

    /* renamed from: g, reason: collision with root package name */
    public boolean f76175g = false;

    /* renamed from: h, reason: collision with root package name */
    public r3 f76176h;

    /* renamed from: i, reason: collision with root package name */
    public IListener f76177i;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, final int i16) {
        final com.tencent.mm.plugin.appbrand.y yVar = (com.tencent.mm.plugin.appbrand.y) lVar;
        final String strOptString = jSONObject.optString("businessType");
        if (x8.K0(strOptString)) {
            D(yVar, i16, -4, "fail invalid businessType");
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(WxaLiteAppInfo.KEY_EXTRA_DATA);
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        JSONObject jSONObject2 = jSONObjectOptJSONObject;
        if (jSONObject.optJSONObject("privateExtraData") == null) {
            new JSONObject();
        }
        String strOptString2 = jSONObject.optString("queryString");
        int i17 = yVar.getRuntime().i0().f258277r.f71036d;
        int i18 = (i17 == 1 || i17 == 2) ? com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.b.a(jSONObject.optString("envVersion"), com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.b.RELEASE).f77340d : 0;
        int iOptInt = jSONObject.optInt("sourcetype", 5);
        String strOptString3 = jSONObject.optString("agentId");
        com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.d dVar = new com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.d();
        dVar.f77348a = i16;
        dVar.f77349b = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        dVar.f77350c = jSONObject.optString("sceneNote");
        dVar.f77351d = jSONObject.optInt("preScene", 0);
        dVar.f77352e = jSONObject.optString("preSceneNote");
        dVar.f77354g = iOptInt;
        dVar.f77353f = strOptString3;
        dVar.f77356i = strOptString;
        dVar.f77358k = jSONObject.optBoolean("sticky", false);
        dVar.f77359l = jSONObject.optBoolean("disableVisibilityEvent", false);
        String appId = yVar.getAppId();
        this.f76175g = false;
        x3.h(new l(this, yVar.getContext(), new i(this, yVar, i16)));
        IListener iListener = this.f76177i;
        if (iListener != null) {
            iListener.dead();
        }
        final androidx.lifecycle.y lifecycleOwner = yVar.getLifecycleOwner();
        Objects.requireNonNull(lifecycleOwner);
        IListener<NavigateBackMiniProgramEvent> iListener2 = new IListener<NavigateBackMiniProgramEvent>(lifecycleOwner) { // from class: com.tencent.mm.plugin.appbrand.jsapi.fakenative.JsApiOpenBusinessView$3
            {
                this.__eventId = -1201570635;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                JSONObject jSONObject3;
                NavigateBackMiniProgramEvent navigateBackMiniProgramEvent = (NavigateBackMiniProgramEvent) iEvent;
                if (!ym5.l.c(navigateBackMiniProgramEvent.f51861g.f213591b, strOptString)) {
                    return false;
                }
                mk mkVar = navigateBackMiniProgramEvent.f51861g;
                String str = mkVar.f213593d;
                com.tencent.mm.plugin.appbrand.y yVar2 = yVar;
                if (!ym5.l.c(str, yVar2.getAppId())) {
                    return false;
                }
                int i19 = mkVar.f213590a;
                h hVar = this.f76112g;
                int i26 = i16;
                if (i19 < 0) {
                    HashMap map = new HashMap();
                    map.put("errCode", Integer.valueOf(i19));
                    String str2 = i19 == -2 ? "fail CGI error" : i19 == -3 ? "fail cancel" : i19 == -4 ? "fail invalid businessType" : "fail system error";
                    m2.j("MicroMsg.JsApiOpenBusinessView", "navigate back MiniProgram fail, errCode:%s, errMsg:%s", Integer.valueOf(i19), str2);
                    yVar2.a(i26, hVar.r(str2, map));
                } else {
                    HashMap map2 = new HashMap();
                    map2.put("errCode", Integer.valueOf(i19));
                    String str3 = mkVar.f213592c;
                    boolean z16 = x8.f182599a;
                    if (str3 == null) {
                        str3 = "{}";
                    }
                    try {
                        jSONObject3 = new JSONObject(str3);
                    } catch (JSONException e16) {
                        m2.e("MicroMsg.JsApiOpenBusinessView", "navigate back MiniProgram, parse extraData fail", e16);
                        jSONObject3 = new JSONObject();
                    }
                    map2.put(WxaLiteAppInfo.KEY_EXTRA_DATA, jSONObject3);
                    m2.j("MicroMsg.JsApiOpenBusinessView", "navigate back MiniProgram success", null);
                    yVar2.a(i26, hVar.r("ok", map2));
                }
                dead();
                return false;
            }
        };
        this.f76177i = iListener2;
        iListener2.alive();
        z.h(3, strOptString, strOptString2, appId, null, new k(this, yVar, i16, strOptString2, jSONObject2, i18, dVar, jSONObject));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.a
    public com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.h C() {
        return y.f76222c;
    }

    public final void D(com.tencent.mm.plugin.appbrand.y yVar, int i16, int i17, String str) {
        HashMap map = new HashMap();
        map.put("errCode", Integer.valueOf(i17));
        yVar.a(i16, r(str, map));
    }
}
