package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class d3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyDetailUI f138168d;

    public d3(LuckyMoneyDetailUI luckyMoneyDetailUI) {
        this.f138168d = luckyMoneyDetailUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyDetailUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        LuckyMoneyDetailUI luckyMoneyDetailUI = this.f138168d;
        com.tencent.mm.plugin.wallet_core.utils.n nVar = luckyMoneyDetailUI.f137373h2;
        if (nVar == null) {
            luckyMoneyDetailUI.finish();
            ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyDetailUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        } else if (!com.tencent.mm.plugin.wallet_core.utils.k0.d(nVar)) {
            luckyMoneyDetailUI.finish();
            ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyDetailUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        } else {
            luckyMoneyDetailUI.f137376i2.b(luckyMoneyDetailUI.f137373h2, new c3(this));
            luckyMoneyDetailUI.f137373h2 = null;
            ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyDetailUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }
}
