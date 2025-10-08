package com.tencent.mm.ui.chatting;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.ui.chatting.viewitems.gt;
import java.util.Map;

/* loaded from: classes7.dex */
public class x5 extends q5 {
    @Override // com.tencent.mm.ui.chatting.q5
    public void a(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        Activity activityG = cVar.g();
        String strV = cVar.v();
        Map map = l5.f189705a;
        gt gtVar = (gt) view.getTag();
        String strQ = gtVar.f191151i;
        if (TextUtils.isEmpty(strQ)) {
            strQ = ((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).Q(gtVar.f191164v);
        }
        if (TextUtils.isEmpty(strQ)) {
            Intent intent = new Intent();
            intent.putExtra("geta8key_username", strV);
            intent.putExtra("rawUrl", gtVar.f191164v);
            oq4.l.j(activityG, "webview", ".ui.tools.WebViewUI", intent, null);
            return;
        }
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        vj.c0 c0Var = new vj.c0(strQ == null ? "" : strQ);
        if (gtVar.f191152j) {
            c0Var.f383170a = 20;
            c0Var.f383223f = 3;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12953, 1, strQ);
        } else if (gtVar.f191153k) {
            c0Var.f383170a = 25;
            c0Var.f383223f = 9;
        } else {
            c0Var.f383170a = 22;
            c0Var.f383223f = 122;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10993, 2, strQ);
        }
        com.tencent.mm.feature.emoji.api.p6 p6Var = (com.tencent.mm.feature.emoji.api.p6) bv4.n0.c(com.tencent.mm.feature.emoji.api.p6.class);
        if (p6Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemHelper", "emoticon liteapp service not found", null);
        } else {
            ((com.tencent.mm.feature.emoji.t3) p6Var).aa(activityG, c0Var);
        }
    }
}
