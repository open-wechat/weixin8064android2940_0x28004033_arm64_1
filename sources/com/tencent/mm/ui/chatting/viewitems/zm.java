package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.os.Bundle;
import android.widget.TextView;
import java.util.Map;
import wq4.nf4;

/* loaded from: classes7.dex */
public final class zm {
    public zm(kotlin.jvm.internal.i iVar) {
    }

    public static final void a(zm zmVar, nx4.c cVar, cq cqVar, Map map) throws Exception {
        zmVar.getClass();
        String str = (String) map.get(".msg.appmsg.giftinfo.attrcontent");
        String str2 = (String) map.get(".msg.appmsg.giftinfo.tip");
        String str3 = (String) map.get(".msg.appmsg.giftinfo.object_id");
        long jY = str3 != null ? ah0.v.Y(str3) : 0L;
        String str4 = (String) map.get(".msg.appmsg.giftinfo.gift_id");
        nf4 nf4Var = new nf4();
        nf4Var.f405630e = str4;
        nf4Var.f405629d = jY;
        Bundle bundle = new Bundle();
        try {
            bundle.putByteArray("KEY_FINDER_LIVE_JUMP_DATA", nf4Var.toByteArray());
            String str5 = (String) map.get(".msg.appmsg.finder_appmsg_type");
            bundle.putInt("KEY_FINDER_LIVE_JUMP_TYPE", str5 != null ? Integer.parseInt(str5) : 0);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("ChattingItemFinderLiveLotteryGift", "putByteArray error:" + th6, null);
        }
        cqVar.f190762p.setText(str2);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        int textSize = (int) cqVar.f190748b.getTextSize();
        ((w90.e) xVar).getClass();
        cqVar.f190748b.c(com.tencent.mm.pluginsdk.ui.span.a0.l(context, str, textSize, 4, bundle, true), TextView.BufferType.SPANNABLE, null);
    }
}
