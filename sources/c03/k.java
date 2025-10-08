package c03;

import android.content.Intent;
import com.tencent.mm.plugin.game.g0;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.plugin.lite.api.p;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class k extends p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        m2.j("LiteAppJsApiQuitGameLifeChatroom", "Invoke startGameLifeConversation", null);
        if (jSONObject == null) {
            this.f134947f.a("fail: data is null");
            return;
        }
        String strOptString = jSONObject.optString("chatroom_name");
        if (x8.K0(strOptString)) {
            this.f134947f.a("data is null");
            return;
        }
        m2.j("LiteAppJsApiQuitGameLifeChatroom", "chatRoomName:%s", strOptString);
        Intent intent = new Intent();
        intent.setAction("com.tencent.mm.game.ACTION_QUIT_CHAT_ROOM");
        intent.putExtra("chatroom_name", strOptString);
        intent.setPackage(a3.f181961b);
        a3.f181960a.sendBroadcast(intent, g0.f131039a);
        LiteAppCenter.closeWindow(this.f134947f.f134944a.f335423a, new Intent());
        this.f134947f.b();
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 0;
    }
}
