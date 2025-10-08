package com.tencent.mm.plugin.aa.ui;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class c7 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d7 f68404d;

    public c7(d7 d7Var) {
        this.f68404d = d7Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        LinkedList linkedList;
        int itemId = menuItem.getItemId();
        d7 d7Var = this.f68404d;
        if (itemId == 1) {
            if (!x8.K0(d7Var.f68424e.I)) {
                if (com.tencent.mm.storage.d3.e4(d7Var.f68424e.I)) {
                    tw4.e1.D(d7Var.f68424e.getContext(), d7Var.f68424e.getString(R.string.kzd), "", d7Var.f68424e.getString(R.string.l_e), false, new a7(this));
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.PaylistAAUI", "click OptionsMenu launchAAUI", null);
                    Intent intent = new Intent(d7Var.f68424e.getContext(), (Class<?>) LaunchAAUI.class);
                    intent.putExtra("enter_scene", 3);
                    intent.putExtra("chatroom_name", d7Var.f68424e.I);
                    PaylistAAUI paylistAAUI = d7Var.f68424e;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent);
                    Collections.reverse(arrayList);
                    ie0.a.d(paylistAAUI, arrayList.toArray(), "com/tencent/mm/plugin/aa/ui/PaylistAAUI$6$2", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    paylistAAUI.startActivity((Intent) arrayList.get(0));
                    ie0.a.f(paylistAAUI, "com/tencent/mm/plugin/aa/ui/PaylistAAUI$6$2", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                }
            }
            int i17 = d7Var.f68423d.f396927t;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13721, 7, Integer.valueOf(i17 == 2 ? 1 : i17 == 1 ? 2 : 3));
        } else if (itemId == 2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.PaylistAAUI", "click OptionsMenu stop AA", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13721, 4, 5, Integer.valueOf(d7Var.f68424e.R));
            tw4.e1.j(d7Var.f68424e, R.string.f45696w, -1, R.string.f45698y, R.string.f46319sg, new b7(this), null);
        }
        if (menuItem.getItemId() < 4 || (linkedList = d7Var.f68423d.I) == null || linkedList.size() <= 0) {
            return;
        }
        LinkedList linkedList2 = d7Var.f68423d.I;
        if (menuItem.getItemId() - 4 > linkedList2.size() - 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.PaylistAAUI", "oversize  : %s ,size :%s", Integer.valueOf(menuItem.getItemId()), Integer.valueOf(linkedList2.size()));
            return;
        }
        wq4.h0 h0Var = (wq4.h0) linkedList2.get(menuItem.getItemId() - 4);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.PaylistAAUI", "click option item : %s ,type:%s", h0Var.f400429d, Integer.valueOf(h0Var.f400430e.f400425d));
        wq4.h hVar = h0Var.f400430e;
        int i18 = hVar.f400425d;
        if (i18 == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.PaylistAAUI", "textInfo.jumpInfo.url \uff1a%s", hVar.f400426e);
            com.tencent.mm.wallet_core.ui.r1.Y(d7Var.f68424e.getContext(), h0Var.f400430e.f400426e, false);
        } else if (i18 == 2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.PaylistAAUI", "textInfo.jumpInfo.username \uff1a%s", hVar.f400427f);
            wq4.h hVar2 = h0Var.f400430e;
            com.tencent.mm.wallet_core.ui.r1.d0(hVar2.f400427f, hVar2.f400428g, 0, 1000);
        } else if (i18 != 3) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Aa.PaylistAAUI", "unknow text info type", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Aa.PaylistAAUI", "text info type is OPTIONS_MENU_ITEM_JUMP_TYPE_NATIVE", null);
        }
    }
}
