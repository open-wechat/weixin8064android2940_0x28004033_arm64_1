package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class e8 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewDetailUI f138209d;

    public e8(LuckyMoneyNewDetailUI luckyMoneyNewDetailUI) {
        this.f138209d = luckyMoneyNewDetailUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewDetailUI$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        LuckyMoneyNewDetailUI luckyMoneyNewDetailUI = this.f138209d;
        com.tencent.mm.plugin.wallet_core.utils.n nVar = luckyMoneyNewDetailUI.f137495h2;
        if (nVar == null) {
            luckyMoneyNewDetailUI.finish();
            ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewDetailUI$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        } else {
            if (!com.tencent.mm.plugin.wallet_core.utils.k0.d(nVar)) {
                luckyMoneyNewDetailUI.finish();
                ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewDetailUI$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            com.tencent.mm.plugin.wallet_core.utils.k0 k0Var = luckyMoneyNewDetailUI.f137498i2;
            if (k0Var != null) {
                k0Var.b(luckyMoneyNewDetailUI.f137495h2, new d8(luckyMoneyNewDetailUI));
            }
            luckyMoneyNewDetailUI.f137495h2 = null;
            ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewDetailUI$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }
}
