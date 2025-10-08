package com.tencent.mm.ui.chatting.viewitems;

import android.content.Intent;
import android.view.MenuItem;

/* loaded from: classes7.dex */
public abstract class ec {
    public static boolean a(nx4.c cVar, MenuItem menuItem, com.tencent.mm.storage.i8 i8Var) {
        if (menuItem.getItemId() != 131) {
            return false;
        }
        com.tencent.mm.modelimage.e0 e0VarN2 = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgImg", "long click go to photo eidt", null);
        Intent intent = menuItem.getIntent();
        if (intent == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppMsgImg", "[LONGCLICK_MENU_PHOTO_EDIT] intent is null!", null);
        } else {
            int intExtra = intent.getIntExtra("img_gallery_width", 0);
            int intExtra2 = intent.getIntExtra("img_gallery_height", 0);
            int[] iArr = {intent.getIntExtra("img_gallery_left", 0), intent.getIntExtra("img_gallery_top", 0)};
            String strV0 = cVar.A() || ((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) cVar.f315255c.a(hx4.g.class))).f187076s ? i8Var.V0() : null;
            if (i8Var.getMsgId() > 0) {
                ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
                e0VarN2 = com.tencent.mm.modelimage.c2.ya().D2(i8Var.V0(), i8Var.getMsgId());
            }
            if ((e0VarN2 == null || e0VarN2.f66876a <= 0) && i8Var.P0() > 0) {
                ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
                e0VarN2 = com.tencent.mm.modelimage.c2.ya().N2(i8Var.V0(), i8Var.P0());
            }
            String strBa = e0VarN2 == null ? "" : ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(i8Var, v55.t.f378974a.d(e0VarN2.l()), e0VarN2.f66880e, "", "");
            if (e0VarN2 == null || e0VarN2.f66892q == -1 || i8Var.S0() == 5) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppMsgImg", "raw img not get successfully ,msgId:%s", Long.valueOf(i8Var.getMsgId()));
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgImg", "[LONGCLICK_MENU_PHOTO_EDIT] msgId:%s imgFullPath:%s", Long.valueOf(i8Var.getMsgId()), strBa);
                com.tencent.mm.ui.chatting.l5.v(cVar, i8Var, strBa, i8Var.getMsgId(), i8Var.P0(), i8Var.V0(), 0, false, 0L, strV0, iArr, intExtra, intExtra2, true);
            }
        }
        return true;
    }
}
