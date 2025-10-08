package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import java.util.ArrayList;
import wq4.u37;

/* loaded from: classes10.dex */
public class z2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u37 f139079d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyDetailUI f139080e;

    public z2(LuckyMoneyDetailUI luckyMoneyDetailUI, u37 u37Var) {
        this.f139080e = luckyMoneyDetailUI;
        this.f139079d = u37Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyDetailUI$45", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "[setWxAppInfoEntrance] click wxapp entrance", null);
        i13.h.a(42, this.f139080e.P2);
        u37 u37Var = this.f139079d;
        com.tencent.mm.wallet_core.ui.r1.d0(u37Var.f411287d, u37Var.f411288e, 0, 1100);
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyDetailUI$45", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
