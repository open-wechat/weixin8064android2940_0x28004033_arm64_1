package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class v extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.luckymoney.model.z0 f138900d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyBusiDetailUI f138901e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(LuckyMoneyBusiDetailUI luckyMoneyBusiDetailUI, com.tencent.mm.plugin.luckymoney.model.z0 z0Var) {
        super(false);
        this.f138901e = luckyMoneyBusiDetailUI;
        this.f138900d = z0Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        int i16 = this.f138900d.f137020J;
        int i17 = LuckyMoneyBusiDetailUI.Q;
        LuckyMoneyBusiDetailUI luckyMoneyBusiDetailUI = this.f138901e;
        luckyMoneyBusiDetailUI.getClass();
        g0Var.c(11701, Integer.valueOf(i16 == 2 ? 13 : 7), 0, 0, 0, 4);
        Intent intent = new Intent();
        intent.setClass(luckyMoneyBusiDetailUI.getContext(), LuckyMoneyMyRecordUI.class);
        intent.putExtra("key_type", 2);
        LuckyMoneyBusiDetailUI luckyMoneyBusiDetailUI2 = this.f138901e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(luckyMoneyBusiDetailUI2, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiDetailUI$14", "onRealClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        luckyMoneyBusiDetailUI2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(luckyMoneyBusiDetailUI2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiDetailUI$14", "onRealClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
