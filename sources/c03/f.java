package c03;

import android.content.Context;
import android.content.Intent;
import bv4.n0;
import com.tencent.mm.plugin.game.p0;
import com.tencent.mm.plugin.lite.api.p;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import iw1.c0;
import iw1.e0;
import java.util.HashMap;
import nt0.w1;
import org.json.JSONException;
import org.json.JSONObject;
import vt2.l1;

/* loaded from: classes.dex */
public class f extends p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        if (jSONObject == null) {
            this.f134947f.a("missing arguments");
            return;
        }
        long jK = w1.k();
        if (!jSONObject.optBoolean("autoJump")) {
            ((p0) ((l1) n0.c(l1.class))).Fa(jK);
            m2.j("LiteAppJsApiOpenGameCenterEntrance", "autoJump is false", null);
            qc.c cVar = this.f134946e;
            cVar.getClass();
            HashMap map = new HashMap();
            map.put("msg", "autoJump is false");
            cVar.e(map);
            return;
        }
        String strOptString = jSONObject.optString("query");
        boolean z17 = x8.f182599a;
        if ((strOptString == null ? "" : strOptString).isEmpty()) {
            m2.j("LiteAppJsApiOpenGameCenterEntrance", "query is empty", null);
            this.f134946e.b("query is empty");
            return;
        }
        if (!((p0) ((l1) n0.c(l1.class))).da(c(), jK)) {
            this.f134946e.b("game entrance is not closed");
            return;
        }
        m2.j("LiteAppJsApiOpenGameCenterEntrance", "openGameCenterEntrance with extra query:" + strOptString, null);
        l1 l1Var = (l1) n0.c(l1.class);
        Context contextC = c();
        ((p0) l1Var).Fa(jK);
        Intent intent = new Intent();
        intent.putExtra("from_find_more_friend", false);
        intent.putExtra("game_report_from_scene", 5);
        intent.putExtra("start_time", System.currentTimeMillis());
        intent.putExtra("has_game_life_chat_msg", false);
        intent.putExtra("game_life_msg_count", 0);
        intent.putExtra("back_to_find_page", true);
        intent.putExtra("game_entrance_query", strOptString);
        if (!((oy1.e) ((e0) n0.c(e0.class))).Na(c0.clicfg_game_find_entrance_liteapp, false)) {
            oq4.l.j(contextC, "game", ".ui.GameCenterUI", intent, null);
            return;
        }
        m2.j("MicroMsg.GameExternalService", "openGameCenterEntranceWithParams start liteapp directly", null);
        intent.putExtra("open_find_game_liteapp", true);
        aw2.f.D(contextC, intent);
    }
}
