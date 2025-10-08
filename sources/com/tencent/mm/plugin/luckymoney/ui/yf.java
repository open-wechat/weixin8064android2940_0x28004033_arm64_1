package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class yf implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyNewYearReceiveUIV2 f139064d;

    public yf(LuckyMoneyNewYearReceiveUIV2 luckyMoneyNewYearReceiveUIV2) {
        this.f139064d = luckyMoneyNewYearReceiveUIV2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearReceiveUIV2$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        LuckyMoneyNewYearReceiveUIV2 luckyMoneyNewYearReceiveUIV2 = this.f139064d;
        luckyMoneyNewYearReceiveUIV2.finish();
        int i16 = LuckyMoneyNewYearReceiveUIV2.S1;
        luckyMoneyNewYearReceiveUIV2.U6(6);
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearReceiveUIV2$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
