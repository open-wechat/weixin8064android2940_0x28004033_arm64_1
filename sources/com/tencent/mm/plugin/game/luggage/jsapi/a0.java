package com.tencent.mm.plugin.game.luggage.jsapi;

import com.tencent.mm.autogen.events.QueryGameLifeMsgEvent;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class a0 implements dw2.x {

    /* renamed from: a */
    public final /* synthetic */ QueryGameLifeMsgEvent f131174a;

    /* renamed from: b */
    public final /* synthetic */ b0 f131175b;

    /* renamed from: c */
    public final /* synthetic */ com.tencent.mm.plugin.webview.luggage.jsapi.q5 f131176c;

    public a0(QueryGameLifeMsgEvent queryGameLifeMsgEvent, b0 b0Var, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
        this.f131174a = queryGameLifeMsgEvent;
        this.f131175b = b0Var;
        this.f131176c = q5Var;
    }

    @Override // dw2.x
    public final void a(Map map) throws JSONException {
        QueryGameLifeMsgEvent queryGameLifeMsgEvent = this.f131174a;
        dw2.u uVar = (dw2.u) map.get(queryGameLifeMsgEvent.f51983g.f212729c);
        this.f131175b.getClass();
        Object[] objArr = new Object[2];
        objArr[0] = uVar != null ? ((hw2.m) uVar).field_avatarURL : null;
        objArr[1] = queryGameLifeMsgEvent.f51983g.f212728b;
        com.tencent.mm.sdk.platformtools.m2.j("fetchGameCenterEntranceInfo", "gameLifeEvent isShow = true iconUrl:%s , wording:%s", objArr);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("iconUrl", uVar != null ? ((hw2.m) uVar).field_avatarURL : null);
        jSONObject.put("wording", queryGameLifeMsgEvent.f51983g.f212728b);
        jSONObject.put("unReadCount", queryGameLifeMsgEvent.f51983g.f212730d);
        jSONObject.put("msgType", 3);
        this.f131176c.a(null, jSONObject);
    }
}
