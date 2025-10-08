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
public final class l7 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewDetailUI f138511d;

    public l7(LuckyMoneyNewDetailUI luckyMoneyNewDetailUI) {
        this.f138511d = luckyMoneyNewDetailUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        String str;
        kotlin.jvm.internal.o.g(menuItem, "menuItem");
        int itemId = menuItem.getItemId();
        LuckyMoneyNewDetailUI luckyMoneyNewDetailUI = this.f138511d;
        if (itemId == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUI", "click OPTIONS_MENU_ITEM_ID_LUCKY_MONEY_RECORD", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11701, Integer.valueOf(luckyMoneyNewDetailUI.K1 == 2 ? 13 : 7), 0, 0, 0, 4);
            Intent intent = new Intent();
            intent.setClass(luckyMoneyNewDetailUI.getContext(), LuckyMoneyMyRecordUI.class);
            intent.putExtra("key_type", 2);
            intent.putExtra("key_username", luckyMoneyNewDetailUI.F1);
            LuckyMoneyNewDetailUI luckyMoneyNewDetailUI2 = this.f138511d;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(luckyMoneyNewDetailUI2, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewDetailUI$addOptionsMenuIfNeed$2$2", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            luckyMoneyNewDetailUI2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(luckyMoneyNewDetailUI2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewDetailUI$addOptionsMenuIfNeed$2$2", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return;
        }
        if (menuItem.getItemId() == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUI", "click OPTIONS_MENU_ITEM_ID_LUCKY_MONEY_BASIC_OPTIONAL_URL", null);
            AppCompatActivity context = luckyMoneyNewDetailUI.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            v9 v9Var = (v9) d05.z.f207384a.a(context).a(v9.class);
            AppCompatActivity activity = v9Var.getActivity();
            LuckyMoneyNewDetailUI luckyMoneyNewDetailUI3 = activity instanceof LuckyMoneyNewDetailUI ? (LuckyMoneyNewDetailUI) activity : null;
            if (luckyMoneyNewDetailUI3 == null || (str = luckyMoneyNewDetailUI3.N2) == null) {
                str = "";
            }
            int intExtra = v9Var.getIntent().getIntExtra("key_packet_source", 0);
            Bundle bundle = new Bundle();
            bundle.putString("appId", "wxalited4df4810a40b1d9ddc0cbea44d263fd9");
            StringBuilder sb6 = new StringBuilder("scene=103");
            sb6.append("&packet_id=".concat(str));
            sb6.append("&packet_source=" + intExtra);
            bundle.putString("query", sb6.toString());
            bundle.putString("minVersion", "2.0.0");
            bundle.putInt("nextAnimIn", R.anim.f34723e0);
            bundle.putInt("currentAnimOut", R.anim.f34724e1);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUIFunctionUIC", "[doShowUpRightCornerLiteApp] packetID \uff1a" + str + " \uff0cpacketSource \uff1a" + intExtra + " \n query: " + ((Object) sb6), null);
            com.tencent.mm.plugin.lite.s sVar = new com.tencent.mm.plugin.lite.s();
            sVar.f135536d = u9.f138876a;
            ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Zd(v9Var.getActivity(), bundle, true, true, sVar, new t9(v9Var));
            return;
        }
        ArrayList arrayListO6 = LuckyMoneyNewDetailUI.O6(luckyMoneyNewDetailUI);
        if (arrayListO6 == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUI", "mTextInfoList == null || mTextInfoList.size() ==0", null);
            return;
        }
        if (menuItem.getItemId() - 2 > arrayListO6.size() - 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUI", "menuItem.getItemId() > mTextInfoList.size() : %s , %s", Integer.valueOf(menuItem.getItemId()), Integer.valueOf(arrayListO6.size()));
            return;
        }
        Object obj = arrayListO6.get(menuItem.getItemId() - 2);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        im3 im3Var = (im3) obj;
        if (im3Var.f401719e == null) {
            return;
        }
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf(menuItem.getItemId());
        objArr[1] = im3Var.f401718d;
        gm3 gm3Var = im3Var.f401719e;
        objArr[2] = gm3Var != null ? Integer.valueOf(gm3Var.f400047d) : null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUI", "click OPTIONS_MENU_ITEM_ID_LUCKY_MONEY_PAY_OPTIONAL_URL\uff0cindex: %s, word: %s\uff0ctype: %s", objArr);
        gm3 gm3Var2 = im3Var.f401719e;
        Integer numValueOf = gm3Var2 != null ? Integer.valueOf(gm3Var2.f400047d) : null;
        if (numValueOf != null && numValueOf.intValue() == 1) {
            Object[] objArr2 = new Object[1];
            gm3 gm3Var3 = im3Var.f401719e;
            objArr2[0] = gm3Var3 != null ? gm3Var3.f400048e : null;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUI", "textInfo.jumpInfo.url \uff1a%s", objArr2);
            AppCompatActivity context2 = luckyMoneyNewDetailUI.getContext();
            gm3 gm3Var4 = im3Var.f401719e;
            com.tencent.mm.wallet_core.ui.r1.Y(context2, gm3Var4 != null ? gm3Var4.f400048e : null, false);
            return;
        }
        if (numValueOf == null || numValueOf.intValue() != 2) {
            if (numValueOf != null && numValueOf.intValue() == 3) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewDetailUI", "text info type is OPTIONS_MENU_ITEM_JUMP_TYPE_NATIVE", null);
                return;
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewDetailUI", "unknow text info type", null);
                return;
            }
        }
        Object[] objArr3 = new Object[1];
        gm3 gm3Var5 = im3Var.f401719e;
        objArr3[0] = gm3Var5 != null ? gm3Var5.f400049f : null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUI", "textInfo.jumpInfo.username \uff1a%s", objArr3);
        gm3 gm3Var6 = im3Var.f401719e;
        com.tencent.mm.wallet_core.ui.r1.d0(gm3Var6 != null ? gm3Var6.f400049f : null, gm3Var6 != null ? gm3Var6.f400050g : null, 0, 1000);
    }
}
