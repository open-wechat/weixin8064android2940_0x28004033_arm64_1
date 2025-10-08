package com.tencent.mm.plugin.lite.jsapi.comms;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.lite.ui.WxaLiteAppApiProxyUI;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import kotlin.Metadata;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.ay4;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/lite/jsapi/comms/p;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class p extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        if (jSONObject == null) {
            this.f134947f.a("data is null");
            return;
        }
        String strOptString = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "");
        String strOptString2 = jSONObject.optString("chatRoomUserName", "");
        String strOptString3 = jSONObject.optString("selectedUserNameList");
        String strOptString4 = jSONObject.optString("allUserNameList");
        HashMap map = new HashMap();
        map.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, strOptString);
        map.put("chatRoomUserName", strOptString2);
        map.put("selectedUserNameList", strOptString3);
        map.put("allUserNameList", strOptString4);
        Intent intent = new Intent();
        intent.setClass(c(), WxaLiteAppApiProxyUI.class);
        intent.putExtra("proxyui_action_code_key", 9);
        intent.putExtra("choose_chat_room_member_params", map);
        int i16 = vz2.j.f387530s + 1;
        vz2.j.f387530s = i16;
        vz2.j.f387531t.put(Integer.valueOf(i16), this);
        intent.putExtra("callback_id", vz2.j.f387530s);
        Context contextC = c();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(contextC, arrayList.toArray(), "com/tencent/mm/plugin/lite/jsapi/comms/LiteAppJsApiChooseChatRoomMember", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        contextC.startActivity((Intent) arrayList.get(0));
        ie0.a.f(contextC, "com/tencent/mm/plugin/lite/jsapi/comms/LiteAppJsApiChooseChatRoomMember", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public void g(int i16, int i17, Intent intent) throws JSONException {
        byte[] byteArrayExtra;
        HashMap map = new HashMap();
        int i18 = i17 == -1 ? 0 : -1;
        map.put("errCode", Integer.valueOf(i18));
        map.put("action", Integer.valueOf(i18));
        ay4 ay4Var = new ay4();
        if (intent != null && (byteArrayExtra = intent.getByteArrayExtra("KSelectUserList")) != null) {
            try {
                ay4Var.parseFrom(byteArrayExtra);
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiChooseChatRoomMember", th6.getMessage(), null);
            }
        }
        JSONArray jSONArrayOptJSONArray = ay4Var.toJSON().optJSONArray("dataList");
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONArray();
        }
        map.put("dataList", jSONArrayOptJSONArray);
        if (i18 == 0) {
            this.f134947f.c(map);
        } else {
            this.f134947f.a(map.toString());
        }
    }
}
