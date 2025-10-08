package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public final class sd extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ boolean f138803d;

    /* renamed from: e */
    public final /* synthetic */ LuckyMoneyNewReceiveUI f138804e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sd(boolean z16, LuckyMoneyNewReceiveUI luckyMoneyNewReceiveUI) {
        super(false);
        this.f138803d = z16;
        this.f138804e = luckyMoneyNewReceiveUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewReceiveUI", "click check detail layout", null);
        i13.j.f266223a.a(5);
        boolean z16 = this.f138803d;
        LuckyMoneyNewReceiveUI luckyMoneyNewReceiveUI = this.f138804e;
        if (z16) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr = new Object[5];
            objArr[0] = 6;
            com.tencent.mm.plugin.luckymoney.model.y5 y5Var = luckyMoneyNewReceiveUI.f137635x1;
            int i16 = y5Var != null ? y5Var.f137018y : 0;
            objArr[1] = Integer.valueOf(i16 != 0 ? i16 != 1 ? 0 : 1 : 2);
            objArr[2] = Integer.valueOf(luckyMoneyNewReceiveUI.O6());
            objArr[3] = 0;
            objArr[4] = 1;
            g0Var.c(11701, objArr);
        }
        Intent intent = new Intent();
        intent.setClass(luckyMoneyNewReceiveUI.getContext(), LuckyMoneyBeforeDetailUI.class);
        intent.putExtra("key_swipe", luckyMoneyNewReceiveUI.f137628u1);
        com.tencent.mm.plugin.luckymoney.model.y5 y5Var2 = luckyMoneyNewReceiveUI.f137635x1;
        intent.putExtra("key_native_url", y5Var2 != null ? y5Var2.f137007n : null);
        com.tencent.mm.plugin.luckymoney.model.y5 y5Var3 = luckyMoneyNewReceiveUI.f137635x1;
        intent.putExtra("key_sendid", y5Var3 != null ? y5Var3.f137006m : null);
        intent.putExtra("key_lucky_money_can_received", true);
        intent.putExtra("key_username", luckyMoneyNewReceiveUI.getIntent().getStringExtra("key_username"));
        intent.putExtra("key_from_username", luckyMoneyNewReceiveUI.getIntent().getStringExtra("key_from_username"));
        intent.putExtra("scene_id", luckyMoneyNewReceiveUI.f137612l1);
        intent.putExtra("key_msgid", luckyMoneyNewReceiveUI.X);
        luckyMoneyNewReceiveUI.R6(intent);
        LuckyMoneyNewReceiveUI luckyMoneyNewReceiveUI2 = this.f138804e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(luckyMoneyNewReceiveUI2, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewReceiveUI$onSceneEnd$3", "onRealClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        luckyMoneyNewReceiveUI2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(luckyMoneyNewReceiveUI2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewReceiveUI$onSceneEnd$3", "onRealClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        luckyMoneyNewReceiveUI.finish();
        luckyMoneyNewReceiveUI.T6(yc2.l4.f434093p, true);
    }
}
