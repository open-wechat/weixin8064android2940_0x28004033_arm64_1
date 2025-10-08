package com.tencent.mm.storage;

import android.content.Context;
import android.content.Intent;
import java.util.Map;

/* loaded from: classes7.dex */
public final class b2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f183246d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f183247e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y0 f183248f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(Map map, Context context, y0 y0Var) {
        super(0);
        this.f183246d = map;
        this.f183247e = context;
        this.f183248f = y0Var;
    }

    @Override // di5.a
    public Object invoke() {
        String strK2;
        String str;
        Map map = this.f183246d;
        String strA = rn0.f0.a((String) map.get(".msg.appmsg.mmreader.notify_msg.url"), 0, 10000, (int) (System.currentTimeMillis() / 1000));
        Object obj = map.get(".msg.appmsg.mmreader.category.item.title");
        Object obj2 = map.get(".msg.appmsg.mmreader.category.item.cover");
        Object obj3 = map.get(".msg.appmsg.mmreader.category.item.cover_1_1");
        Object obj4 = map.get(".msg.appmsg.template_id");
        String str2 = (String) map.get(".msg.fromusername");
        String str3 = (String) map.get(".msg.appmsg.mmreader.notify_msg.publisher_username");
        if (str2 != null) {
            d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str2, true);
            strK2 = d3VarN != null ? d3VarN.k2() : null;
            if (strK2 == null) {
                strK2 = str2;
            }
        } else {
            strK2 = null;
        }
        int iO = com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".msg.appmsg.mmreader.notify_msg.item_show_type"), -1);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", strA);
        intent.putExtra("shortUrl", strA);
        intent.putExtra("webpageTitle", (String) obj);
        String str4 = (String) obj3;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str4)) {
            str4 = (String) obj2;
        }
        intent.putExtra("thumbUrl", str4);
        intent.putExtra("KTemplateId", (String) obj4);
        y0 y0Var = this.f183248f;
        long j16 = y0Var.field_msgId;
        if (j16 >= 0) {
            intent.putExtra("msg_id", j16);
            intent.putExtra("msg_talker", y0Var.field_talker);
        }
        intent.putExtra("KPublisherId", "msg_" + y0Var.field_msgSvrId);
        intent.putExtra("pre_username", y0Var.field_talker);
        intent.putExtra("prePublishId", "msg_" + y0Var.field_msgSvrId);
        intent.putExtra("preChatName", y0Var.field_talker);
        intent.putExtra("geta8key_username", y0Var.field_talker);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str2) && !com.tencent.mm.sdk.platformtools.x8.K0(strK2)) {
            intent.putExtra("srcUsername", str2);
            intent.putExtra("srcDisplayname", strK2);
            intent.putExtra("mode", 1);
        }
        intent.putExtra("message_id", y0Var.field_msgSvrId);
        intent.putExtra("from_scence", 1);
        intent.putExtra("start_activity_time", System.currentTimeMillis());
        intent.putExtra(com.tencent.mm.ui.x2.f199141j, iO);
        intent.putExtra("key_enable_fts_quick", true);
        intent.addFlags(536870912);
        intent.putExtra("geta8key_scene", 102);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
            intent.putExtra("msgUsername", str3);
        }
        ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).getClass();
        if (com.tencent.mm.plugin.brandservice.ui.timeline.preload.p1.e(2)) {
            str = "rawUrl";
            if (((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).M(this.f183247e, strA, iO, false, 0, 10000, intent)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizTimeLineStorageLogicExKt", "jump to TmplWebview", null);
            }
            return oh5.f0.f319900a;
        }
        str = "rawUrl";
        intent.putExtra(str, strA);
        oq4.l.j(this.f183247e, "webview", ".ui.tools.WebViewUI", intent, null);
        return oh5.f0.f319900a;
    }
}
