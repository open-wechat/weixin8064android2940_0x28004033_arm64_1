package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class b1 implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyCanShareListUI f138093d;

    public b1(LuckyMoneyCanShareListUI luckyMoneyCanShareListUI) {
        this.f138093d = luckyMoneyCanShareListUI;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyCanShareListUI$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        LuckyMoneyCanShareListUI luckyMoneyCanShareListUI = this.f138093d;
        com.tencent.mm.plugin.luckymoney.model.b4 item = luckyMoneyCanShareListUI.f137350i.getItem((int) j16);
        if (item != null && !com.tencent.mm.sdk.platformtools.x8.K0(item.f136529t)) {
            Intent intent = new Intent();
            intent.setClass(luckyMoneyCanShareListUI.getContext(), LuckyMoneyBeforeDetailUI.class);
            intent.putExtra("key_sendid", item.f136529t);
            LuckyMoneyCanShareListUI luckyMoneyCanShareListUI2 = this.f138093d;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(luckyMoneyCanShareListUI2, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyCanShareListUI$2", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            luckyMoneyCanShareListUI2.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(luckyMoneyCanShareListUI2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyCanShareListUI$2", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyCanShareListUI$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
