package com.tencent.mm.plugin.appbrand.jsapi.fakenative;

import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.liteapp.storage.LiteAppOpenScene;
import com.tencent.liteapp.storage.LiteAppReferrerInfo;
import com.tencent.mm.autogen.events.LiteAppLifeCycleEvent;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.si;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
class WxaOpenLiteAppBusinessViewTask extends com.tencent.mm.plugin.appbrand.ipc.v {

    /* renamed from: d */
    private static final String f76142d = "MicroMsg.WxaOpenLiteAppBusinessViewTask";

    /* renamed from: e */
    private static final int f76143e = 2;

    /* renamed from: f */
    private static final String f76144f = "WeAppLaunchLiteAppResult";

    /* renamed from: g */
    private static final int f76145g = 10000;

    /* renamed from: h */
    private static final int f76146h = 10001;

    /* renamed from: i */
    private static final int f76147i = 10002;

    /* renamed from: m */
    private static final int f76148m = 20000;

    /* renamed from: n */
    private static final int f76149n = 20001;

    /* renamed from: com.tencent.mm.plugin.appbrand.jsapi.fakenative.WxaOpenLiteAppBusinessViewTask$2 */
    public class AnonymousClass2 extends IListener<LiteAppLifeCycleEvent> {

        /* renamed from: d */
        public final /* synthetic */ WxaOpenLiteAppBusinessViewRequest f76151d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(androidx.lifecycle.y yVar, WxaOpenLiteAppBusinessViewRequest wxaOpenLiteAppBusinessViewRequest) {
            super(yVar);
            wxaOpenLiteAppBusinessViewRequest = wxaOpenLiteAppBusinessViewRequest;
            this.__eventId = 1907495603;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            LiteAppLifeCycleEvent liteAppLifeCycleEvent = (LiteAppLifeCycleEvent) iEvent;
            si siVar = liteAppLifeCycleEvent.f51815g;
            if (siVar.f214096a != 3) {
                return false;
            }
            String str = siVar.f214098c;
            WxaOpenLiteAppBusinessViewRequest wxaOpenLiteAppBusinessViewRequest = wxaOpenLiteAppBusinessViewRequest;
            if (!x8.D0(str, wxaOpenLiteAppBusinessViewRequest.f76135t)) {
                return false;
            }
            m2.j(WxaOpenLiteAppBusinessViewTask.f76142d, "close liteapp appId " + liteAppLifeCycleEvent.f51815g.f214098c + ", " + wxaOpenLiteAppBusinessViewRequest.f76135t, null);
            WxaOpenLiteAppBusinessViewResult wxaOpenLiteAppBusinessViewResult = new WxaOpenLiteAppBusinessViewResult();
            wxaOpenLiteAppBusinessViewResult.f76139d = 10001;
            wxaOpenLiteAppBusinessViewResult.f76140e = "fail: close liteapp";
            WxaOpenLiteAppBusinessViewTask.this.finishProcess(wxaOpenLiteAppBusinessViewResult);
            dead();
            return false;
        }
    }

    public boolean d(long j16, String str, Object obj, int i16) {
        m2.j(f76142d, "actionName:" + str + " data:" + obj, null);
        WxaOpenLiteAppBusinessViewResult wxaOpenLiteAppBusinessViewResult = new WxaOpenLiteAppBusinessViewResult();
        if (f76144f.equals(str)) {
            if (obj instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) obj;
                try {
                    int i17 = jSONObject.has("errno") ? jSONObject.getInt("errno") : 0;
                    String string = jSONObject.has("errMsg") ? jSONObject.getString("errMsg") : "";
                    JSONObject jSONObject2 = jSONObject.has("data") ? jSONObject.getJSONObject("data") : new JSONObject();
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(i17 == 0 ? "ok: " : "fail: ");
                    sb6.append(string);
                    String string2 = sb6.toString();
                    wxaOpenLiteAppBusinessViewResult.f76139d = i17;
                    wxaOpenLiteAppBusinessViewResult.f76140e = string2;
                    wxaOpenLiteAppBusinessViewResult.f76141f = jSONObject2;
                } catch (JSONException e16) {
                    m2.e(f76142d, "fail: json parse fail:", e16);
                    wxaOpenLiteAppBusinessViewResult.f76139d = 20000;
                    wxaOpenLiteAppBusinessViewResult.f76140e = "fail: json parse fail";
                }
            } else {
                m2.e(f76142d, "data is not json object", null);
                wxaOpenLiteAppBusinessViewResult.f76139d = 20001;
                wxaOpenLiteAppBusinessViewResult.f76140e = "fail: data is not json object";
            }
        }
        finishProcess(wxaOpenLiteAppBusinessViewResult);
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.v
    public void handleRequest(AppBrandProxyUIProcessTask$ProcessRequest appBrandProxyUIProcessTask$ProcessRequest) {
        WxaOpenLiteAppBusinessViewResult wxaOpenLiteAppBusinessViewResult = new WxaOpenLiteAppBusinessViewResult();
        if (!(appBrandProxyUIProcessTask$ProcessRequest instanceof WxaOpenLiteAppBusinessViewRequest)) {
            m2.e(f76142d, "handleRequest, request not instance of WxaOpenLiteAppBusinessViewTask", null);
            wxaOpenLiteAppBusinessViewResult.f76139d = 10000;
            wxaOpenLiteAppBusinessViewResult.f76140e = "fail: request not instance of WxaOpenLiteAppBusinessViewTask";
            finishProcess(wxaOpenLiteAppBusinessViewResult);
            return;
        }
        WxaOpenLiteAppBusinessViewRequest wxaOpenLiteAppBusinessViewRequest = (WxaOpenLiteAppBusinessViewRequest) appBrandProxyUIProcessTask$ProcessRequest;
        Bundle bundle = new Bundle();
        bundle.putString("appId", wxaOpenLiteAppBusinessViewRequest.f76135t);
        bundle.putString(ConstantsKinda.INTENT_LITEAPP_PATH, wxaOpenLiteAppBusinessViewRequest.f76136u);
        bundle.putString("query", wxaOpenLiteAppBusinessViewRequest.f76134s);
        bundle.putBoolean("isHalfScreen", wxaOpenLiteAppBusinessViewRequest.f76125g == 2);
        bundle.putLong("timeout", wxaOpenLiteAppBusinessViewRequest.f76122d);
        bundle.putBoolean(ConstantsKinda.INTENT_LITEAPP_TRANSPARENT, wxaOpenLiteAppBusinessViewRequest.f76127i);
        bundle.putBoolean("withDownloadLoading", wxaOpenLiteAppBusinessViewRequest.f76131p);
        bundle.putBoolean("forbidRightGesture", wxaOpenLiteAppBusinessViewRequest.f76129n);
        bundle.putString("minVersion", wxaOpenLiteAppBusinessViewRequest.f76130o);
        if (wxaOpenLiteAppBusinessViewRequest.f76126h != 0) {
            ((WindowManager) a3.f181960a.getSystemService("window")).getDefaultDisplay().getMetrics(new DisplayMetrics());
            bundle.putDouble("heightPercent", wxaOpenLiteAppBusinessViewRequest.f76126h / r0.heightPixels);
        } else {
            float f16 = wxaOpenLiteAppBusinessViewRequest.f76133r;
            if (f16 != 0.0f) {
                bundle.putDouble("heightPercent", f16);
            }
        }
        LiteAppReferrerInfo liteAppReferrerInfo = new LiteAppReferrerInfo();
        liteAppReferrerInfo.scene = LiteAppOpenScene.WAAPP;
        liteAppReferrerInfo.sceneId = wxaOpenLiteAppBusinessViewRequest.f76137v;
        try {
            liteAppReferrerInfo.extraData = new JSONObject(wxaOpenLiteAppBusinessViewRequest.f76138w);
        } catch (JSONException unused) {
            m2.e(f76142d, "parse extraData fail", null);
        }
        bundle.putParcelable("liteappReferrerInfo", liteAppReferrerInfo);
        com.tencent.mm.plugin.lite.s sVar = new com.tencent.mm.plugin.lite.s();
        sVar.f135536d = new com.tencent.mm.plugin.lite.r() { // from class: com.tencent.mm.plugin.appbrand.jsapi.fakenative.WxaOpenLiteAppBusinessViewTask$$a
            @Override // com.tencent.mm.plugin.lite.r
            public final boolean onDispatch(long j16, String str, Object obj, int i16) {
                return this.f76150a.d(j16, str, obj, i16);
            }
        };
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Zd(getActivityContext(), bundle, wxaOpenLiteAppBusinessViewRequest.f76123e, wxaOpenLiteAppBusinessViewRequest.f76124f, sVar, new n0(this));
        new IListener<LiteAppLifeCycleEvent>(com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.plugin.appbrand.jsapi.fakenative.WxaOpenLiteAppBusinessViewTask.2

            /* renamed from: d */
            public final /* synthetic */ WxaOpenLiteAppBusinessViewRequest f76151d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(androidx.lifecycle.y yVar, WxaOpenLiteAppBusinessViewRequest wxaOpenLiteAppBusinessViewRequest2) {
                super(yVar);
                wxaOpenLiteAppBusinessViewRequest = wxaOpenLiteAppBusinessViewRequest2;
                this.__eventId = 1907495603;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                LiteAppLifeCycleEvent liteAppLifeCycleEvent = (LiteAppLifeCycleEvent) iEvent;
                si siVar = liteAppLifeCycleEvent.f51815g;
                if (siVar.f214096a != 3) {
                    return false;
                }
                String str = siVar.f214098c;
                WxaOpenLiteAppBusinessViewRequest wxaOpenLiteAppBusinessViewRequest2 = wxaOpenLiteAppBusinessViewRequest;
                if (!x8.D0(str, wxaOpenLiteAppBusinessViewRequest2.f76135t)) {
                    return false;
                }
                m2.j(WxaOpenLiteAppBusinessViewTask.f76142d, "close liteapp appId " + liteAppLifeCycleEvent.f51815g.f214098c + ", " + wxaOpenLiteAppBusinessViewRequest2.f76135t, null);
                WxaOpenLiteAppBusinessViewResult wxaOpenLiteAppBusinessViewResult2 = new WxaOpenLiteAppBusinessViewResult();
                wxaOpenLiteAppBusinessViewResult2.f76139d = 10001;
                wxaOpenLiteAppBusinessViewResult2.f76140e = "fail: close liteapp";
                WxaOpenLiteAppBusinessViewTask.this.finishProcess(wxaOpenLiteAppBusinessViewResult2);
                dead();
                return false;
            }
        }.alive();
    }
}
