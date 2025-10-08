package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Intent;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class kc implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewPrepareUI f138483d;

    public kc(LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI) {
        this.f138483d = luckyMoneyNewPrepareUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        kotlin.jvm.internal.o.g(menuItem, "menuItem");
        String str = LuckyMoneyNewPrepareUI.f137548r2;
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = this.f138483d;
        if (i16 == 0) {
            Intent intent = new Intent();
            intent.setClass(luckyMoneyNewPrepareUI.getContext(), LuckyMoneyMyRecordUI.class);
            intent.putExtra("key_username", luckyMoneyNewPrepareUI.getIntent().getStringExtra("key_username"));
            intent.putExtra("key_type", 2);
            LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI2 = this.f138483d;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(luckyMoneyNewPrepareUI2, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewPrepareUI$showMenu$2", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            luckyMoneyNewPrepareUI2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(luckyMoneyNewPrepareUI2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewPrepareUI$showMenu$2", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return;
        }
        if (i16 == LuckyMoneyNewPrepareUI.O2) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15511, Integer.valueOf(luckyMoneyNewPrepareUI.f137584q1), 1);
            if (luckyMoneyNewPrepareUI.f137584q1 == 1) {
                com.tencent.mm.wallet_core.ui.r1.Y(luckyMoneyNewPrepareUI.getContext(), LuckyMoneyNewPrepareUI.f137548r2, false);
                return;
            }
            Object[] objArr = new Object[1];
            com.tencent.mm.plugin.luckymoney.model.x0 x0Var = luckyMoneyNewPrepareUI.f137580p0;
            objArr[0] = x0Var != null ? x0Var != null ? x0Var.f136967r : null : "";
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewPrepareUI", "show qa foreign, config url: %s", objArr);
            com.tencent.mm.plugin.luckymoney.model.x0 x0Var2 = luckyMoneyNewPrepareUI.f137580p0;
            if (x0Var2 != null) {
                if (!com.tencent.mm.sdk.platformtools.x8.K0(x0Var2 != null ? x0Var2.f136967r : null)) {
                    AppCompatActivity context = luckyMoneyNewPrepareUI.getContext();
                    com.tencent.mm.plugin.luckymoney.model.x0 x0Var3 = luckyMoneyNewPrepareUI.f137580p0;
                    com.tencent.mm.wallet_core.ui.r1.Y(context, x0Var3 != null ? x0Var3.f136967r : null, false);
                    return;
                }
            }
            com.tencent.mm.wallet_core.ui.r1.Y(luckyMoneyNewPrepareUI.getContext(), LuckyMoneyNewPrepareUI.f137549s2, false);
        }
    }
}
