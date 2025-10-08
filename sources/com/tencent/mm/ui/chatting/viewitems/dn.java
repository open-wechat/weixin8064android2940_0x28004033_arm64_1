package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.widget.TextView;
import java.util.LinkedList;
import java.util.Map;

/* loaded from: classes7.dex */
public abstract class dn {
    public static void a(nx4.c cVar, cq cqVar, Map map, com.tencent.mm.storage.i8 i8Var) throws Exception {
        String str = (String) map.get(".msg.appmsg.content");
        String str2 = (String) map.get(".msg.appmsg.tip");
        Bundle bundle = new Bundle();
        bundle.putLong("msgId", i8Var.getMsgId());
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        int textSize = (int) cqVar.f190748b.getTextSize();
        LinkedList linkedList = com.tencent.mm.pluginsdk.ui.span.a0.f180718a;
        com.tencent.mm.pluginsdk.ui.span.h1 h1Var = new com.tencent.mm.pluginsdk.ui.span.h1(context);
        h1Var.f180755i = true;
        h1Var.f180751e = true;
        h1Var.f180752f = true;
        h1Var.f180754h = com.tencent.mm.pluginsdk.ui.span.a0.d();
        h1Var.f180764r = true;
        h1Var.f180771y = 4;
        h1Var.f180756j = true;
        h1Var.f180759m = false;
        h1Var.B = true;
        h1Var.D = 7;
        h1Var.H = bundle;
        h1Var.f180770x = true;
        SpannableString spannableStringE = h1Var.e(str, textSize, false);
        cqVar.f190762p.setText(str2);
        cqVar.f190748b.c(spannableStringE, TextView.BufferType.SPANNABLE, null);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        String strT = ah0.v.t(i8Var.getMsgId());
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
        g0Var.c(20849, 7, 1, strT, com.tencent.mm.plugin.finder.service.m4.f118706a.h(i8Var.G0()));
    }
}
