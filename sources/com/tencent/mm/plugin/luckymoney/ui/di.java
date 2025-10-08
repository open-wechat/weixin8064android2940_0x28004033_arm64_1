package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class di implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyNewYearStateReceiveUI f138191d;

    public di(LuckyMoneyNewYearStateReceiveUI luckyMoneyNewYearStateReceiveUI) {
        this.f138191d = luckyMoneyNewYearStateReceiveUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearStateReceiveUI$initViewOnCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.putExtra("msg", "user close");
        LuckyMoneyNewYearStateReceiveUI luckyMoneyNewYearStateReceiveUI = this.f138191d;
        luckyMoneyNewYearStateReceiveUI.setResult(-1, intent);
        luckyMoneyNewYearStateReceiveUI.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearStateReceiveUI$initViewOnCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
