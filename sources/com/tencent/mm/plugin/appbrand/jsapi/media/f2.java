package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class f2 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 1516;
    private static final String NAME = "bizChooseImage";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        boolean z16;
        String str;
        int iOptInt;
        if (lVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JSApiBizChooseImage", "invoke, env is null", null);
            return;
        }
        Context context = lVar.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JSApiBizChooseImage", "invoke, activity is null", null);
            String str2 = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            if (str2 == null) {
                str2 = "";
            }
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 4);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            lVar.a(i16, u(str2, jSONObject2));
            return;
        }
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JSApiBizChooseImage", "invoke, data is null", null);
            str = TextUtils.isEmpty("fail:invalid data") ? "fail:jsapi invalid request data" : "fail:invalid data";
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 101);
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            lVar.a(i16, u(str, jSONObject3));
            return;
        }
        if (((vj.u7) bv4.n0.c(vj.u7.class)) != null) {
            z16 = oo.b.f321165e;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JSApiBizChooseImage", "live photo core support", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JSApiBizChooseImage", "livePhotoCoreService is null", null);
            z16 = false;
        }
        boolean z17 = jSONObject.optBoolean("supportLivePhoto") && z16;
        if (jSONObject.has("count")) {
            int iOptInt2 = jSONObject.optInt("count");
            if (!(1 <= iOptInt2 && iOptInt2 < 21)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JSApiBizChooseImage", "invalid count " + jSONObject.optInt("count"), null);
                str = TextUtils.isEmpty("fail:invalid count") ? "fail:jsapi invalid request data" : "fail:invalid count";
                String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                JSONObject jSONObject4 = new JSONObject();
                try {
                    jSONObject4.put("errno", 101);
                } catch (Exception e18) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
                }
                lVar.a(i16, u(str, jSONObject4));
                return;
            }
            iOptInt = jSONObject.optInt("count");
        } else {
            iOptInt = 20;
        }
        JSApiBizChooseImage$ChooseTaskRequest jSApiBizChooseImage$ChooseTaskRequest = new JSApiBizChooseImage$ChooseTaskRequest(null, 0, false, 7, null);
        jSApiBizChooseImage$ChooseTaskRequest.e(iOptInt);
        jSApiBizChooseImage$ChooseTaskRequest.f(z17);
        String appId = lVar.getAppId();
        kotlin.jvm.internal.o.f(appId, "getAppId(...)");
        jSApiBizChooseImage$ChooseTaskRequest.d(appId);
        e2 e2Var = new e2(lVar, i16, this);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JSApiBizChooseImage", "chooseMedia supportLivePhoto:%b, count:%d", Boolean.valueOf(z17), Integer.valueOf(iOptInt));
        Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
        AppBrandProcessProxyUI.N6(activity, AppBrandProcessProxyUI.class, jSApiBizChooseImage$ChooseTaskRequest, e2Var, null);
    }
}
