package com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class r extends a {
    private static final int CTRL_INDEX = 351;
    private static final String NAME = "navigateToDevMiniProgram";

    static {
        ib1.e.a(NAME);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.y yVar = (com.tencent.mm.plugin.appbrand.y) lVar;
        String strOptString = jSONObject.optString("appId");
        String strOptString2 = jSONObject.optString("downloadURL");
        String strOptString3 = jSONObject.optString("checkSumMd5");
        String strOptString4 = jSONObject.optString("envVersion");
        b bVar = b.DEVELOP;
        b bVarA = b.a(strOptString4, bVar);
        String strOptString5 = jSONObject.optString("relativeURL");
        String strOptString6 = jSONObject.optString("extoptions");
        if (x8.K0(strOptString)) {
            yVar.a(i16, o("fail:appID is empty"));
            return;
        }
        if (bVar == bVarA && !TextUtils.isEmpty(strOptString3)) {
            JsApiNavigateToDevMiniProgram$DevPkgInfo jsApiNavigateToDevMiniProgram$DevPkgInfo = new JsApiNavigateToDevMiniProgram$DevPkgInfo();
            jsApiNavigateToDevMiniProgram$DevPkgInfo.f77329d = strOptString;
            jsApiNavigateToDevMiniProgram$DevPkgInfo.f77330e = strOptString2;
            jsApiNavigateToDevMiniProgram$DevPkgInfo.f77331f = strOptString3;
            jsApiNavigateToDevMiniProgram$DevPkgInfo.f77332g = strOptString6;
            try {
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrand.JsApiNavigateToDevMiniProgram", "invoke IPCFlushDevPkg, parcel:%s, exception:%s", jsApiNavigateToDevMiniProgram$DevPkgInfo, e16);
            }
            boolean z16 = com.tencent.mm.ipcinvoker.d0.f(a3.f181961b, jsApiNavigateToDevMiniProgram$DevPkgInfo, q.class) != null;
            if (!z16) {
                yVar.a(i16, o("fail save packageInfo failed"));
                return;
            }
        }
        d dVar = new d();
        dVar.f77348a = i16;
        dVar.f77349b = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        dVar.f77350c = jSONObject.optString("sceneNote");
        dVar.f77351d = jSONObject.optInt("preScene", 0);
        dVar.f77352e = jSONObject.optString("preSceneNote");
        dVar.f77357j = jSONObject.optBoolean("noRelaunchIfPathUnchanged", false);
        r0.f77405b.b(yVar, strOptString, bVarA.f77340d, strOptString5, dVar, jSONObject, null, new o(this, yVar, i16));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.a
    public h C() {
        return r0.f77405b;
    }
}
