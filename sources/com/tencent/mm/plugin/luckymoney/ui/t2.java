package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import wq4.gm3;
import wq4.im3;

/* loaded from: classes10.dex */
public class t2 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u2 f138820d;

    public t2(u2 u2Var) {
        this.f138820d = u2Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        com.tencent.mm.plugin.luckymoney.model.d6 d6VarA;
        ArrayList arrayList;
        int itemId = menuItem.getItemId();
        u2 u2Var = this.f138820d;
        if (itemId == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "click OPTIONS_MENU_ITEM_ID_LUCKY_MONEY_RECORD", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11701, Integer.valueOf(u2Var.f138862d.K1 == 2 ? 13 : 7), 0, 0, 0, 4);
            Intent intent = new Intent();
            LuckyMoneyDetailUI luckyMoneyDetailUI = u2Var.f138862d;
            intent.setClass(luckyMoneyDetailUI.getContext(), LuckyMoneyMyRecordUI.class);
            intent.putExtra("key_type", 2);
            intent.putExtra("key_username", luckyMoneyDetailUI.F1);
            LuckyMoneyDetailUI luckyMoneyDetailUI2 = u2Var.f138862d;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(luckyMoneyDetailUI2, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyDetailUI$41$2", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            luckyMoneyDetailUI2.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(luckyMoneyDetailUI2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyDetailUI$41$2", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return;
        }
        if (menuItem.getItemId() != 1) {
            com.tencent.mm.plugin.luckymoney.model.z0 z0Var = u2Var.f138862d.O2;
            ArrayList arrayList3 = (z0Var == null || (d6VarA = com.tencent.mm.plugin.luckymoney.model.d6.a(z0Var.T)) == null || (arrayList = d6VarA.f136574c) == null || arrayList.size() <= 0) ? null : d6VarA.f136574c;
            if (arrayList3 == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "mTextInfoList == null || mTextInfoList.size() ==0", null);
                return;
            }
            if (menuItem.getItemId() - 2 > arrayList3.size() - 1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "menuItem.getItemId() > mTextInfoList.size() : %s , %s", Integer.valueOf(menuItem.getItemId()), Integer.valueOf(arrayList3.size()));
                return;
            }
            im3 im3Var = (im3) arrayList3.get(menuItem.getItemId() - 2);
            if (im3Var == null || im3Var.f401719e == null) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "click OPTIONS_MENU_ITEM_ID_LUCKY_MONEY_PAY_OPTIONAL_URL\uff0cindex: %s, word: %s\uff0ctype: %s", Integer.valueOf(menuItem.getItemId()), im3Var.f401718d, Integer.valueOf(im3Var.f401719e.f400047d));
            gm3 gm3Var = im3Var.f401719e;
            int i17 = gm3Var.f400047d;
            if (i17 == 1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "textInfo.jumpInfo.url \uff1a%s", gm3Var.f400048e);
                com.tencent.mm.wallet_core.ui.r1.Y(u2Var.f138862d.getContext(), im3Var.f401719e.f400048e, false);
                return;
            } else if (i17 == 2) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "textInfo.jumpInfo.username \uff1a%s", gm3Var.f400049f);
                gm3 gm3Var2 = im3Var.f401719e;
                com.tencent.mm.wallet_core.ui.r1.d0(gm3Var2.f400049f, gm3Var2.f400050g, 0, 1000);
                return;
            } else if (i17 != 3) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyDetailUI", "unknow text info type", null);
                return;
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyDetailUI", "text info type is OPTIONS_MENU_ITEM_JUMP_TYPE_NATIVE", null);
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "click OPTIONS_MENU_ITEM_ID_LUCKY_MONEY_BASIC_OPTIONAL_URL", null);
        AppCompatActivity activity = u2Var.f138862d.getContext();
        kotlin.jvm.internal.o.g(activity, "activity");
        a4 a4Var = (a4) d05.z.f207384a.a(activity).a(a4.class);
        AppCompatActivity activity2 = a4Var.getActivity();
        LuckyMoneyDetailUI luckyMoneyDetailUI3 = activity2 instanceof LuckyMoneyDetailUI ? (LuckyMoneyDetailUI) activity2 : null;
        String str = luckyMoneyDetailUI3 != null ? luckyMoneyDetailUI3.N2 : null;
        if (str == null) {
            str = "";
        }
        int intExtra = a4Var.getIntent().getIntExtra("key_packet_source", 0);
        Bundle bundle = new Bundle();
        bundle.putString("appId", "wxalited4df4810a40b1d9ddc0cbea44d263fd9");
        StringBuilder sb6 = new StringBuilder("scene=103");
        sb6.append("&packet_id=".concat(str));
        sb6.append("&packet_source=" + intExtra);
        bundle.putString("query", sb6.toString());
        bundle.putString("minVersion", "2.0.0");
        bundle.putInt("nextAnimIn", R.anim.f34723e0);
        bundle.putInt("currentAnimOut", R.anim.f34724e1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUIFunctionUIC", "[doShowUpRightCornerLiteApp] packetID \uff1a" + str + " \uff0cpacketSource \uff1a" + intExtra + " \n query: " + ((Object) sb6), null);
        com.tencent.mm.plugin.lite.s sVar = new com.tencent.mm.plugin.lite.s();
        sVar.f135536d = z3.f139081a;
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Zd(a4Var.getActivity(), bundle, true, true, sVar, new y3(a4Var));
    }
}
