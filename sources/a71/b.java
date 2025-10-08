package a71;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.ui.AppBrandLauncherFolderUI;
import com.tencent.mm.plugin.appbrand.ui.b5;
import com.tencent.mm.plugin.appbrand.y;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import kotlin.jvm.internal.o;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class b extends com.tencent.mm.plugin.appbrand.jsapi.f {

    @Deprecated
    public static final int CTRL_INDEX = 648;

    @Deprecated
    public static final String NAME = "openWeAppHistoryList";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        y yVar = (y) lVar;
        if (yVar == null || jSONObject == null) {
            return;
        }
        int iOptInt = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        String strOptString = jSONObject.optString("sceneNote");
        int iOptInt2 = jSONObject.optInt("getUsageReason", 0);
        try {
            b5 b5Var = AppBrandLauncherFolderUI.f84132g;
            Context context = yVar.getContext();
            o.f(context, "getContext(...)");
            Intent intent = new Intent();
            intent.putExtra("extra_get_usage_reason", iOptInt2);
            intent.putExtra("extra_enter_scene", iOptInt);
            intent.putExtra("extra_enter_scene_note", strOptString);
            b5Var.b(context, intent);
            yVar.a(i16, o("ok"));
        } catch (Exception e16) {
            yVar.a(i16, o("fail:internal error " + e16.getMessage()));
        }
    }
}
