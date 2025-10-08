package c03;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.lite.api.p;
import com.tencent.mm.plugin.lite.ui.WxaLiteAppApiProxyUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class i extends p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        m2.j("LiteAppJsApiOpenGameLifeChatroom", "Invoke openGameLifeChatroom", null);
        if (jSONObject == null) {
            this.f134947f.a("fail: data is null");
            return;
        }
        String strOptString = jSONObject.optString("chatroom_name");
        if (x8.K0(strOptString)) {
            this.f134947f.a("data is null");
            return;
        }
        String strOptString2 = jSONObject.optString("chatroom_icon");
        boolean zOptBoolean = jSONObject.optBoolean("is_auto_join", false);
        long jOptLong = jSONObject.optLong("sourceid", 0L);
        long jOptLong2 = jSONObject.optLong(TPDownloadProxyEnum.USER_SSID, 0L);
        boolean zOptBoolean2 = jSONObject.optBoolean("backToRoomList", false);
        int iOptInt = jSONObject.optInt("targetChannelId", -1);
        long jOptLong3 = jSONObject.optLong("targetSeq", -1L);
        m2.j("LiteAppJsApiOpenGameLifeChatroom", "chatRoomName:%s, iconUrl:%s, isAutoJoin:%b, sourceId:%d, ssid:%d, backToRoomList:%b, targetChannelId:%s, targetSeq:%s", strOptString, strOptString2, Boolean.valueOf(zOptBoolean), Long.valueOf(jOptLong), Long.valueOf(jOptLong2), Boolean.valueOf(zOptBoolean2), Integer.valueOf(iOptInt), Long.valueOf(jOptLong3));
        HashMap map = new HashMap();
        map.put("chatroom_name", strOptString);
        map.put("chatroom_icon", strOptString2);
        map.put("is_auto_join", String.valueOf(zOptBoolean));
        map.put("sourceid", String.valueOf(jOptLong));
        map.put(TPDownloadProxyEnum.USER_SSID, String.valueOf(jOptLong2));
        map.put("backToRoomList", String.valueOf(zOptBoolean2));
        map.put("targetChannelId", String.valueOf(iOptInt));
        map.put("targetSeq", String.valueOf(jOptLong3));
        Intent intent = new Intent();
        intent.setClass(c(), WxaLiteAppApiProxyUI.class);
        intent.putExtra("proxyui_action_code_key", 8);
        intent.putExtra("open_game_life_chatroom_params", map);
        int i16 = vz2.j.f387528q + 1;
        vz2.j.f387528q = i16;
        vz2.j.f387529r.put(Integer.valueOf(i16), this);
        intent.putExtra("callback_id", vz2.j.f387528q);
        Context contextC = c();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(contextC, arrayList.toArray(), "com/tencent/mm/plugin/lite/jsapi/gamecenter/LiteAppJsApiOpenGameLifeChatroom", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        contextC.startActivity((Intent) arrayList.get(0));
        ie0.a.f(contextC, "com/tencent/mm/plugin/lite/jsapi/gamecenter/LiteAppJsApiOpenGameLifeChatroom", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public void r() throws JSONException {
        this.f134947f.b();
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
