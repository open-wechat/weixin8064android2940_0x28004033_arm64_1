package com.tencent.mm.plugin.luckymoney.ui;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class eg implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewYearSendUI f138224d;

    public eg(LuckyMoneyNewYearSendUI luckyMoneyNewYearSendUI) {
        this.f138224d = luckyMoneyNewYearSendUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        LuckyMoneyNewYearSendUI luckyMoneyNewYearSendUI = this.f138224d;
        h23.j.a(luckyMoneyNewYearSendUI, luckyMoneyNewYearSendUI.Q);
        luckyMoneyNewYearSendUI.R.dismiss();
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
