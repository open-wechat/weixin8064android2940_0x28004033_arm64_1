package o51;

import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.plugin.appbrand.jsapi.coverview.CoverViewContainer;
import com.tencent.mm.plugin.appbrand.jsapi.live.AppBrandLivePusherView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class c1 extends c41.h {
    private static final int CTRL_INDEX = 363;
    public static final String NAME = "operateLivePusher";

    @Override // c41.i
    public int H(JSONObject jSONObject) {
        return jSONObject.optInt("livePusherId");
    }

    @Override // c41.h
    public boolean J() {
        return true;
    }

    @Override // c41.h
    public boolean L(com.tencent.mm.plugin.appbrand.jsapi.t tVar, int i16, View view, JSONObject jSONObject, c41.n nVar) throws JSONException {
        String str;
        m2.j("MicroMsg.JsApiOperateLivePusher", "onOperateView : livePusherId=%d", Integer.valueOf(i16));
        if (!(view instanceof CoverViewContainer)) {
            m2.s("MicroMsg.JsApiOperateLivePusher", "the view(%s) is not a instance of CoverViewContainer", Integer.valueOf(i16));
            return false;
        }
        View view2 = (View) ((CoverViewContainer) view).d(View.class);
        if (!(view2 instanceof AppBrandLivePusherView)) {
            m2.e("MicroMsg.JsApiOperateLivePusher", "targetView not AppBrandLivePusherView", null);
            return false;
        }
        AppBrandLivePusherView appBrandLivePusherView = (AppBrandLivePusherView) view2;
        String strOptString = jSONObject.optString("type");
        m2.j("MicroMsg.JsApiOperateLivePusher", "onOperateView operateType=%s", strOptString);
        if (strOptString.equalsIgnoreCase("snapshot")) {
            appBrandLivePusherView.setSnapshotListener(new b1(this, nVar, tVar));
            if (appBrandLivePusherView.f("snapshot", jSONObject)) {
                return true;
            }
            str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            if (str == null) {
                str = "";
            }
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 4);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            nVar.a(u(str, jSONObject2));
            return true;
        }
        if (!strOptString.equalsIgnoreCase("playBGM")) {
            if (appBrandLivePusherView.f(strOptString, jSONObject)) {
                str = TextUtils.isEmpty(null) ? "ok" : null;
                if (str == null) {
                    str = "";
                }
                String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("errno", 0);
                } catch (Exception e17) {
                    m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
                }
                nVar.a(u(str, jSONObject3));
                return true;
            }
            str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            if (str == null) {
                str = "";
            }
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject4 = new JSONObject();
            try {
                jSONObject4.put("errno", 4);
            } catch (Exception e18) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
            }
            nVar.a(u(str, jSONObject4));
            return true;
        }
        String strOptString2 = jSONObject.optString("url");
        if (x8.K0(strOptString2)) {
            m2.s("MicroMsg.JsApiOperateLivePusher", "operatePlayBgm, url is nil", null);
            String str5 = TextUtils.isEmpty("fail:url is nil") ? "fail:jsapi invalid request data" : "fail:url is nil";
            String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject5 = new JSONObject();
            try {
                jSONObject5.put("errno", 101);
            } catch (Exception e19) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e19);
            }
            nVar.a(u(str5, jSONObject5));
            return true;
        }
        com.tencent.mm.plugin.appbrand.utils.d0.c(tVar, strOptString2, null, new a1(this, jSONObject, appBrandLivePusherView, strOptString2));
        str = TextUtils.isEmpty(null) ? "ok" : null;
        if (str == null) {
            str = "";
        }
        String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject6 = new JSONObject();
        try {
            jSONObject6.put("errno", 0);
        } catch (Exception e26) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e26);
        }
        nVar.a(u(str, jSONObject6));
        return true;
    }
}
