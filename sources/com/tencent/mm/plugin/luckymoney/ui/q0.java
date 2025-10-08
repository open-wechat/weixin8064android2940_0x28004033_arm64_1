package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class q0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyBusiReceiveUI f138699d;

    public q0(LuckyMoneyBusiReceiveUI luckyMoneyBusiReceiveUI) {
        this.f138699d = luckyMoneyBusiReceiveUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f138699d.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
