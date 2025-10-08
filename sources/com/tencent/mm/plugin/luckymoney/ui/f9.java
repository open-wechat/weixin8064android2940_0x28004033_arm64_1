package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import java.util.ArrayList;
import wq4.u37;

/* loaded from: classes10.dex */
public final class f9 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewDetailUI f138263d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u37 f138264e;

    public f9(LuckyMoneyNewDetailUI luckyMoneyNewDetailUI, u37 u37Var) {
        this.f138263d = luckyMoneyNewDetailUI;
        this.f138264e = u37Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewDetailUI$setWxAppInfoEntrance$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUI", "[setWxAppInfoEntrance] click wxapp entrance", null);
        i13.h.a(42, this.f138263d.P2);
        u37 u37Var = this.f138264e;
        com.tencent.mm.wallet_core.ui.r1.d0(u37Var.f411287d, u37Var.f411288e, 0, 1100);
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewDetailUI$setWxAppInfoEntrance$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
