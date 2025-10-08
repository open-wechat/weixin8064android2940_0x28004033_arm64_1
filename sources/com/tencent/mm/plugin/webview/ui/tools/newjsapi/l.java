package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Intent;
import com.tencent.mm.ui.rc;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;
import wq4.ay4;

/* loaded from: classes.dex */
public final class l implements rc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HashMap f176188a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176189b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f176190c;

    public l(HashMap map, gj4.j jVar, gj4.y2 y2Var) {
        this.f176188a = map;
        this.f176189b = jVar;
        this.f176190c = y2Var;
    }

    @Override // com.tencent.mm.ui.rc
    public final void a(int i16, Intent intent) {
        byte[] byteArrayExtra;
        int i17 = i16 == -1 ? 0 : -1;
        Integer numValueOf = Integer.valueOf(i17);
        HashMap map = this.f176188a;
        map.put("errCode", numValueOf);
        map.put("action", Integer.valueOf(i17));
        ay4 ay4Var = new ay4();
        if (intent != null && (byteArrayExtra = intent.getByteArrayExtra("KSelectUserList")) != null) {
            try {
                ay4Var.parseFrom(byteArrayExtra);
            } catch (Throwable unused) {
            }
        }
        JSONObject json = ay4Var.toJSON();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseChatRoomMember", "contactListJson: " + json, null);
        JSONArray jSONArrayOptJSONArray = json.optJSONArray("dataList");
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONArray();
        }
        map.put("dataList", jSONArrayOptJSONArray);
        gj4.j jVar = this.f176189b;
        gj4.y2 y2Var = this.f176190c;
        if (i17 == 0) {
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":ok", map);
            return;
        }
        jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail", map);
    }
}
