package com.tencent.mm.plugin.lite.jsapi.comms;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/lite/jsapi/comms/j3;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class j3 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        String strOptString;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppJsApiOpenWeAppProfile", "openWeAppProfile %s", jSONObject);
        if (jSONObject != null) {
            try {
                strOptString = jSONObject.optString("searchId", "");
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LiteAppJsApiOpenWeAppProfile", e16, a71.c.NAME, new Object[0]);
                this.f134947f.a(StateEvent.ProcessResult.FAILED);
                return;
            }
        } else {
            strOptString = null;
        }
        String strOptString2 = jSONObject != null ? jSONObject.optString("docId", "") : null;
        Integer numValueOf = jSONObject != null ? Integer.valueOf(jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0)) : null;
        Integer numValueOf2 = jSONObject != null ? Integer.valueOf(jSONObject.optInt("fromScene", 0)) : null;
        Integer numValueOf3 = jSONObject != null ? Integer.valueOf(jSONObject.optInt("type", 0)) : null;
        String strOptString3 = jSONObject != null ? jSONObject.optString("weAppUsername", "") : null;
        Bundle bundle = new Bundle();
        bundle.putInt("stat_scene", 8);
        bundle.putString("stat_search_id", strOptString);
        String str2 = strOptString + ':' + strOptString2 + ':' + numValueOf + ':' + numValueOf3;
        Intent intent = new Intent();
        intent.putExtra("key_username", strOptString3);
        intent.putExtra("key_can_swipe_back", true);
        intent.putExtra("key_from_scene", numValueOf2);
        intent.putExtra("key_scene_note", str2);
        intent.putExtra("_stat_obj", bundle);
        oq4.l.j(c(), "appbrand", ".ui.AppBrandProfileUI", intent, null);
        this.f134947f.c(ph5.b1.d(new oh5.l(TPReportKeys.PlayerStep.PLAYER_REASON, "ok")));
    }
}
