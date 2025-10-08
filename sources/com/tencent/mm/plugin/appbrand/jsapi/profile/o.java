package com.tencent.mm.plugin.appbrand.jsapi.profile;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gl.d4;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class o extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 508;
    private static final String NAME = "profile";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l env, JSONObject data, int i16) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        String strOptString = data.optString(d4.COL_USERNAME);
        int iOptInt = data.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 122);
        String strOptString2 = data.optString("profileReportInfo");
        String strOptString3 = data.optString("tabType");
        if (x8.K0(strOptString)) {
            env.a(i16, o("fail:invalid data"));
            return;
        }
        ProfileRequest profileRequest = new ProfileRequest();
        profileRequest.d(strOptString);
        profileRequest.c(iOptInt);
        n nVar = new n(env, i16, this, strOptString2, iOptInt, strOptString3, strOptString);
        Context f139119d = env.getF139119d();
        Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
        AppBrandProcessProxyUI.N6(f139119d, AppBrandProcessProxyUI.class, profileRequest, nVar, null);
    }
}
