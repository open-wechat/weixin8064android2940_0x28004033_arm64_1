package i61;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.plugin.appbrand.page.l5;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class q0 extends com.tencent.mm.plugin.appbrand.jsapi.f {

    /* renamed from: g */
    public p5 f267259g = null;

    /* renamed from: h */
    public int f267260h = 2;

    public void C(Map map, int i16) {
        map.put("errCode", Integer.valueOf(i16));
    }

    public int D(int i16, int i17) {
        if (i16 == 0 && i17 == 0) {
            return 0;
        }
        if (i16 != -10086 && i16 != -10087) {
            return -1000;
        }
        if (i17 == -9) {
            return -3;
        }
        if (i17 == -7) {
            return -2;
        }
        if (i17 != -1) {
            return i17 != 0 ? -1000 : 0;
        }
        return -1;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    /* renamed from: E */
    public final void A(com.tencent.mm.plugin.appbrand.service.c0 c0Var, JSONObject jSONObject, int i16) {
        boolean zA;
        if (c0Var.p0() == null) {
            m2.e("MicroMsg.OpenVoice.JsApiOpenVoiceBase", "hy: no page context", null);
            return;
        }
        ib1.e1.a(c0Var.getAppId(), new o0(this, c0Var, jSONObject, i16));
        Context f139119d = c0Var.getF139119d();
        boolean zA2 = false;
        if (f139119d == null || !(f139119d instanceof Activity)) {
            m2.e("MicroMsg.OpenVoice.JsApiOpenVoiceBase", "fail, requestAudioPermission pageContext is null", null);
            c0Var.a(i16, o("fail: context is null"));
            zA = false;
        } else {
            zA = ue.u.a((Activity) f139119d, c0Var, "android.permission.RECORD_AUDIO", 121, "", "");
            if (zA) {
                ib1.e1.c(c0Var.getAppId());
            }
        }
        if (!zA) {
            m2.e("MicroMsg.OpenVoice.JsApiOpenVoiceBase", "requestAudioPermission is fail", null);
            m2.s("MicroMsg.OpenVoice.JsApiOpenVoiceBase", "hy: no record audio permission", null);
            c0Var.a(i16, o("fail: no record audio permission"));
            return;
        }
        if (jSONObject.optInt("roomType", 2) == 1) {
            ib1.e1.a(c0Var.getAppId(), new p0(this, c0Var, jSONObject, i16));
            Context f139119d2 = c0Var.getF139119d();
            if (f139119d2 == null || !(f139119d2 instanceof Activity)) {
                m2.e("MicroMsg.OpenVoice.JsApiOpenVoiceBase", "fail, requestCameraPermission pageContext is null", null);
                c0Var.a(i16, o("fail: context is null"));
            } else {
                zA2 = ue.u.a((Activity) f139119d2, c0Var, "android.permission.CAMERA", 122, "", "");
                if (zA2) {
                    ib1.e1.c(c0Var.getAppId());
                }
            }
            if (!zA2) {
                m2.e("MicroMsg.OpenVoice.JsApiOpenVoiceBase", "requestCameraPermission is fail", null);
                m2.s("MicroMsg.OpenVoice.JsApiOpenVoiceBase", "hy: no record video permission", null);
                c0Var.a(i16, o("fail: no record video permission"));
                return;
            }
        } else {
            m2.s("MicroMsg.OpenVoice.JsApiOpenVoiceBase", "no need to request camera permission", null);
        }
        l5 l5VarD0 = c0Var.I0().d0();
        if (l5VarD0.getCurrentPage() != null || l5VarD0.getCurrentPage().getCurrentPageView() != null) {
            this.f267259g = l5VarD0.getCurrentPage().getCurrentPageView();
        }
        this.f267260h = jSONObject.optInt("roomType", 2);
        F(c0Var, jSONObject, i16);
    }

    public abstract void F(com.tencent.mm.plugin.appbrand.service.c0 c0Var, JSONObject jSONObject, int i16);

    public no1.b G(com.tencent.mm.plugin.appbrand.service.c0 c0Var, JSONObject jSONObject) throws JSONException {
        no1.b bVar = new no1.b();
        no1.a aVar = bVar.f312977k;
        try {
            bVar.f312968b = c0Var.getAppId();
            bVar.f312970d = jSONObject.optString("signature", "");
            bVar.f312971e = jSONObject.optString("nonceStr", "");
            bVar.f312972f = jSONObject.optString("groupId", "");
            bVar.f312973g = jSONObject.optInt("timeStamp", 0);
            bVar.f312980n = jSONObject.optInt("lifespan", 86400);
            bVar.f312974h = jSONObject.optInt("roomType", 2);
            bVar.f312975i = jSONObject.optInt("maxWidth", 480);
            bVar.f312976j = jSONObject.optInt("maxHeight", 640);
            bVar.f312978l = jSONObject.optString("privateData", "");
            bVar.f312979m = jSONObject.optString("sessionKey", "");
            if (jSONObject.has("roomIdStr")) {
                String strOptString = jSONObject.optString("roomIdStr", "");
                m2.j("MicroMsg.OpenVoice.JsApiOpenVoiceBase", "roomIdStr:%s", strOptString);
                if (!x8.K0(strOptString)) {
                    bVar.f312981o = x8.F1(strOptString, -1L);
                }
            }
            if (bVar.f312981o == -1) {
                bVar.f312981o = jSONObject.optLong("roomId", -1L);
            }
            bVar.f312982p = jSONObject.optInt("videoRatio", 133);
            JSONObject jSONObject2 = jSONObject.getJSONObject("muteConfig");
            aVar.f312964a = jSONObject2.optBoolean("muteMicrophone", false);
            aVar.f312965b = jSONObject2.optBoolean("muteEarphone", false);
            aVar.f312966c = jSONObject.optBoolean("handsFree", false);
            bVar.f312967a = (c0Var.I0() == null || !c0Var.I0().L1()) ? 1 : 0;
            bVar.f312985s = jSONObject.optInt("fixedVideoResolution", 640);
            bVar.f312984r = jSONObject.optInt("maxDecodeFPS", 15);
            bVar.f312983q = jSONObject.optInt("videoRotation", 2);
            return bVar;
        } catch (JSONException e16) {
            m2.n("MicroMsg.OpenVoice.JsApiOpenVoiceBase", e16, "handle join voice voip data exception", new Object[0]);
            return null;
        }
    }
}
