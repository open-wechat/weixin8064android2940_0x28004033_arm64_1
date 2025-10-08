package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class k0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyBusiReceiveUI f138465d;

    public k0(LuckyMoneyBusiReceiveUI luckyMoneyBusiReceiveUI) {
        this.f138465d = luckyMoneyBusiReceiveUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11701, 11, 0, 0, 0, 4);
        Intent intent = new Intent();
        LuckyMoneyBusiReceiveUI luckyMoneyBusiReceiveUI = this.f138465d;
        intent.setClass(luckyMoneyBusiReceiveUI.getContext(), LuckyMoneyBusiDetailUI.class);
        intent.putExtra("key_native_url", luckyMoneyBusiReceiveUI.C);
        intent.putExtra("key_sendid", luckyMoneyBusiReceiveUI.H.f136631i);
        intent.putExtra("key_static_from_scene", luckyMoneyBusiReceiveUI.G);
        LuckyMoneyBusiReceiveUI luckyMoneyBusiReceiveUI2 = this.f138465d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(luckyMoneyBusiReceiveUI2, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUI$4", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        luckyMoneyBusiReceiveUI2.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(luckyMoneyBusiReceiveUI2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUI$4", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        luckyMoneyBusiReceiveUI.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiReceiveUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
