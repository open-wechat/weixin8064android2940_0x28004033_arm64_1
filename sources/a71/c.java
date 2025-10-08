package a71;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.ui.AppBrandProfileUI;
import com.tencent.mm.plugin.appbrand.y;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gl.d4;
import h21.f5;
import org.json.JSONObject;
import vt0.m;

/* loaded from: classes7.dex */
public final class c extends com.tencent.mm.plugin.appbrand.jsapi.f {

    @Deprecated
    public static final int CTRL_INDEX = 650;

    @Deprecated
    public static final String NAME = "openWeAppProfile";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        y yVar = (y) lVar;
        if (yVar == null || yVar.getContext() == null || jSONObject == null) {
            return;
        }
        String strOptString = jSONObject.optString(d4.COL_USERNAME, null);
        if (strOptString == null || !m.a(strOptString)) {
            yVar.a(i16, o("fail:invalid data"));
            return;
        }
        int iOptInt = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        String strOptString2 = jSONObject.optString("sceneNote", null);
        int iOptInt2 = jSONObject.optInt("exposeScene", 0);
        try {
            Context context = yVar.getContext();
            f5 f5Var = new f5();
            f5Var.f258182d = strOptString;
            f5Var.f258188j = iOptInt2;
            AppBrandProfileUI.M6(context, strOptString, iOptInt, strOptString2, true, f5Var.a(), new Bundle(), null);
            yVar.a(i16, o("ok"));
        } catch (Exception e16) {
            yVar.a(i16, o("fail:internal error " + e16.getMessage()));
        }
    }
}
