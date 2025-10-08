package com.tencent.mm.plugin.game.chatroom.view;

import com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo;
import java.net.URLEncoder;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class s implements com.tencent.mm.plugin.game.luggage.m1 {

    /* renamed from: a */
    public final /* synthetic */ t f130874a;

    public s(t tVar) {
        this.f130874a = tVar;
    }

    @Override // com.tencent.mm.plugin.game.luggage.m1
    public void a(boolean z16, boolean z17) throws JSONException {
        int iH;
        com.tencent.mm.sdk.platformtools.m2.j("GameChatRoom.ChatMemberListView", "checkPreload,  hasPreload:[%b], result[%b]", Boolean.valueOf(z16), Boolean.valueOf(z17));
        t tVar = this.f130874a;
        if (z16) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("user_name", tVar.f130888p.username);
                JumpInfo jumpInfo = tVar.f130891s.f130897e.f130475f2;
                jumpInfo.jump_url = bu2.y.b(jumpInfo.jump_url, "username=" + tVar.f130888p.username);
                jSONObject.put("user_data", ah0.b0.g(tVar.f130888p).toString());
                jSONObject.put("raw_url", tVar.f130889q.jump_url);
                jSONObject.put("source_id", 1302L);
                String str = tVar.f130891s.f130897e.f130476g2;
                if (str != null) {
                    jSONObject.put("premade_info", str);
                }
            } catch (JSONException unused) {
            }
            String strEncode = URLEncoder.encode(jSONObject.toString());
            ChatMemberListView chatMemberListView = tVar.f130891s.f130897e;
            iH = bu2.y.i(chatMemberListView.Y1, chatMemberListView.f130475f2, 12, strEncode);
            com.tencent.mm.sdk.platformtools.m2.j("GameChatRoom.ChatMemberListView", "use preload personal profile url: %s", tVar.f130891s.f130897e.f130475f2.jump_url);
        } else {
            iH = bu2.y.h(tVar.f130891s.f130897e.Y1, tVar.f130889q);
            JumpInfo jumpInfo2 = tVar.f130889q;
            if (jumpInfo2 != null) {
                com.tencent.mm.sdk.platformtools.m2.j("GameChatRoom.ChatMemberListView", "slot jump url: %s", jumpInfo2.jump_url);
            }
        }
        tVar.h(iH);
    }
}
