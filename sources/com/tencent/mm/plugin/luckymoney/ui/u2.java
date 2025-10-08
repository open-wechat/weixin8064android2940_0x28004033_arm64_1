package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class u2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyDetailUI f138862d;

    public u2(LuckyMoneyDetailUI luckyMoneyDetailUI) {
        this.f138862d = luckyMoneyDetailUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyDetailUI$41", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i13.j.f266223a.a(7);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) this.f138862d, 1, false);
        i1Var.f198461i = new s2(this);
        i1Var.f198469q = new t2(this);
        i1Var.u();
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyDetailUI$41", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
