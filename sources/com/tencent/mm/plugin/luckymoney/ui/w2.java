package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import java.util.ArrayList;
import wq4.gd3;

/* loaded from: classes10.dex */
public class w2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f138966d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x2 f138967e;

    public w2(x2 x2Var, com.tencent.mm.modelbase.f fVar) {
        this.f138967e = x2Var;
        this.f138966d = fVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyDetailUI$43$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.modelbase.f fVar = this.f138966d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "click fissison entrance\uff1a %s", ((gd3) fVar.f66523d).f399832h);
        x2 x2Var = this.f138967e;
        i13.h.a(22, x2Var.f139003a.P2);
        com.tencent.mm.wallet_core.ui.r1.Y(x2Var.f139003a.getContext(), ((gd3) fVar.f66523d).f399832h, true);
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyDetailUI$43$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
