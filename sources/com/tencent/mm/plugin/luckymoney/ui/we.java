package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class we implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyNewYearReceiveUI f138988d;

    public we(LuckyMoneyNewYearReceiveUI luckyMoneyNewYearReceiveUI) {
        this.f138988d = luckyMoneyNewYearReceiveUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearReceiveUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUI", "goto detail!", null);
        Intent intent = new Intent();
        LuckyMoneyNewYearReceiveUI luckyMoneyNewYearReceiveUI = this.f138988d;
        intent.putExtra("key_native_url", luckyMoneyNewYearReceiveUI.P);
        oq4.l.j(luckyMoneyNewYearReceiveUI, "luckymoney", ".ui.LuckyMoneyBeforeDetailUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearReceiveUI$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
