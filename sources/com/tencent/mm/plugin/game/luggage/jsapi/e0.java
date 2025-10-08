package com.tencent.mm.plugin.game.luggage.jsapi;

import java.util.Map;

/* loaded from: classes9.dex */
public class e0 implements dw2.x {

    /* renamed from: a */
    public final /* synthetic */ iw2.i f131207a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.plugin.webview.luggage.jsapi.q5 f131208b;

    /* renamed from: c */
    public final /* synthetic */ lf0.g f131209c;

    public e0(f0 f0Var, iw2.i iVar, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var, lf0.g gVar) {
        this.f131207a = iVar;
        this.f131208b = q5Var;
        this.f131209c = gVar;
    }

    @Override // dw2.x
    public void a(Map map) {
        lf0.g gVar = this.f131209c;
        iw2.i iVar = this.f131207a;
        dw2.u uVar = (dw2.u) map.get(iVar.field_talker);
        com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var = this.f131208b;
        if (uVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiGetGameChatRedInfo", "contact is null", null);
            q5Var.a("contact is null", null);
            return;
        }
        lf0.g gVar2 = new lf0.g();
        try {
            gVar2.h("avatarUrl", ((hw2.m) uVar).field_avatarURL);
            gVar2.r("isValid", ((hw2.m) uVar).B);
            gVar2.h("nickName", ((hw2.m) uVar).field_nickname);
            gVar2.o("unreadCount", iVar.field_unReadCount);
            gVar2.h("userName", iVar.field_talker);
            gVar2.p("lastMsgUpdateTime", iVar.field_updateTime);
            gVar.h("lastUnReadConversationInfo", gVar2);
        } catch (lf0.f unused) {
        }
        q5Var.a(null, gVar);
    }
}
