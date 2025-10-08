package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class i extends com.tencent.mm.plugin.webview.luggage.jsapi.r5 {
    @Override // zc.c
    public String b() {
        return "searchChatRoomMemberByName";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) throws JSONException {
        if (q5Var == null) {
            return;
        }
        JSONObject jSONObjectE = com.tencent.mm.plugin.webview.luggage.util.g.e(str);
        if (jSONObjectE == null) {
            q5Var.a("invalid_params", null);
            return;
        }
        String strOptString = jSONObjectE.optString("chatroomName");
        String strOptString2 = jSONObjectE.optString("searchText");
        if (x8.K0(strOptString) || x8.K0(strOptString2)) {
            q5Var.a("invalid_params", null);
            return;
        }
        ((bu2.j0) ((cu2.f) bv4.n0.c(cu2.f.class))).getClass();
        List<hu2.g> listVc = ((hu2.h) bv4.n0.c(hu2.h.class)).vc(strOptString2, strOptString);
        String string = "";
        if (x8.L0(listVc)) {
            com.tencent.mm.sdk.platformtools.m2.j("GameChatRoom.PluginGameChatRoom", "searchChatRoomMemberByName  chatroomName = %s  keywords = %s   result null", strOptString, strOptString2);
        } else {
            JSONArray jSONArray = new JSONArray();
            for (hu2.g gVar : listVc) {
                if (gVar.field_role != 1) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("userName", gVar.field_userName);
                        jSONObject.put("nickName", gVar.field_nickName);
                        jSONObject.put("avatar", gVar.field_avatarURL);
                    } catch (JSONException e16) {
                        com.tencent.mm.sdk.platformtools.m2.n("GameChatRoom.PluginGameChatRoom", e16, "", new Object[0]);
                    }
                    jSONArray.put(jSONObject);
                }
            }
            string = jSONArray.toString();
            com.tencent.mm.sdk.platformtools.m2.j("GameChatRoom.PluginGameChatRoom", "searchChatRoomMemberByName  chatroomName = %s  keywords = %s   jsonArrayResultStr = %s", strOptString, strOptString2, string);
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("searchResult", new JSONArray(string));
        } catch (JSONException unused) {
            jSONObject2.put("searchResult", "[]");
        }
        q5Var.a(null, jSONObject2);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
