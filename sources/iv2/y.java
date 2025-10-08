package iv2;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class y extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        if (jSONObject == null) {
            this.f134947f.a("invalid_params");
            return;
        }
        Context context = a3.f181960a;
        if (com.tencent.mm.plugin.game.luggage.p.b(context)) {
            this.f134947f.a("exist_tab");
            return;
        }
        String strOptString = jSONObject.optString("tabKey");
        m2.j("LiteAppJsApiOpenGameTabHome", "tabKey:[%s]", strOptString);
        long jOptLong = jSONObject.optLong("sourceid", 0L);
        long jOptLong2 = jSONObject.optLong(TPDownloadProxyEnum.USER_SSID, 0L);
        Intent intent = new Intent();
        intent.putExtra("from_find_more_friend", false);
        intent.putExtra("game_report_from_scene", 5);
        intent.putExtra("start_time", System.currentTimeMillis());
        intent.putExtra("has_game_life_chat_msg", false);
        intent.putExtra("default_game_tab_key", strOptString);
        intent.putExtra("disable_game_page_swipe", true);
        intent.putExtra("game_report_sourceid", jOptLong);
        intent.putExtra("game_report_ssid", jOptLong2);
        oq4.l.j(context, "game", ".ui.GameCenterUI", intent, null);
        this.f134947f.b();
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
