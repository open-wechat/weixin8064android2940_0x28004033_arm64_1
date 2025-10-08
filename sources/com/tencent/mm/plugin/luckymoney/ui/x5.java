package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class x5 implements tw4.d1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y5 f139006a;

    public x5(y5 y5Var) {
        this.f139006a = y5Var;
    }

    @Override // tw4.d1
    public void a(int i16, int i17) {
        int i18 = 1;
        if (i17 != 1) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11701, 3, 0, 0, 0, 5);
            i18 = 2;
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11701, 3, 0, 0, 0, 6);
        }
        Intent intent = new Intent();
        y5 y5Var = this.f139006a;
        intent.setClass(y5Var.f139050d.getContext(), LuckyMoneyMyRecordUI.class);
        intent.putExtra("key_username", y5Var.f139050d.getIntent().getStringExtra("key_username"));
        intent.putExtra("key_type", i18);
        LuckyMoneyIndexUI luckyMoneyIndexUI = y5Var.f139050d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(luckyMoneyIndexUI, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyIndexUI$4$1", "onClick", "(II)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        luckyMoneyIndexUI.startActivity((Intent) arrayList.get(0));
        ie0.a.f(luckyMoneyIndexUI, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyIndexUI$4$1", "onClick", "(II)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
