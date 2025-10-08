package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class oe implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyNewYearReceiveUI f138633d;

    public oe(LuckyMoneyNewYearReceiveUI luckyMoneyNewYearReceiveUI) {
        this.f138633d = luckyMoneyNewYearReceiveUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearReceiveUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = LuckyMoneyNewYearReceiveUI.R;
        this.f138633d.P6();
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearReceiveUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
