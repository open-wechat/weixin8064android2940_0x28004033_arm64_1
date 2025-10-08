package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class j0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyBusiReceiveUI f138419d;

    public j0(LuckyMoneyBusiReceiveUI luckyMoneyBusiReceiveUI) {
        this.f138419d = luckyMoneyBusiReceiveUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.c(11701, 10, 0, 0, 0, 2);
        LuckyMoneyBusiReceiveUI luckyMoneyBusiReceiveUI = this.f138419d;
        if (luckyMoneyBusiReceiveUI.A.isChecked()) {
            g0Var.c(13050, Integer.valueOf(luckyMoneyBusiReceiveUI.G), 2, luckyMoneyBusiReceiveUI.H.f136642w);
        } else {
            g0Var.c(13050, Integer.valueOf(luckyMoneyBusiReceiveUI.G), 2, "");
        }
        String stringExtra = luckyMoneyBusiReceiveUI.getIntent().getStringExtra("key_username");
        com.tencent.mm.plugin.luckymoney.model.f5 f5Var = luckyMoneyBusiReceiveUI.H;
        luckyMoneyBusiReceiveUI.doSceneProgress(new com.tencent.mm.plugin.luckymoney.model.e5(f5Var.f136631i, f5Var.f136630h, f5Var.f136632m, luckyMoneyBusiReceiveUI.getIntent().getStringExtra("packageExt"), stringExtra), false);
        luckyMoneyBusiReceiveUI.f137321o.setVisibility(8);
        com.tencent.mm.plugin.luckymoney.model.z4.G(luckyMoneyBusiReceiveUI.f137322p, 0);
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
