package com.tencent.mm.plugin.luckymoney.ui;

import android.content.DialogInterface;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class qb implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewPrepareUI f138719d;

    public qb(LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI) {
        this.f138719d = luckyMoneyNewPrepareUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface arg0, int i16) {
        kotlin.jvm.internal.o.g(arg0, "arg0");
        Intent intent = new Intent();
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = this.f138719d;
        intent.setClass(luckyMoneyNewPrepareUI.getContext(), LuckyMoneyMyRecordUI.class);
        intent.putExtra("key_type", 1);
        intent.putExtra("key_username", luckyMoneyNewPrepareUI.getIntent().getStringExtra("key_username"));
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI2 = this.f138719d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(luckyMoneyNewPrepareUI2, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewPrepareUI$onSceneEnd$5", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        luckyMoneyNewPrepareUI2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(luckyMoneyNewPrepareUI2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewPrepareUI$onSceneEnd$5", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
