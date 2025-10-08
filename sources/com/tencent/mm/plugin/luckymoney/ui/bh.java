package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class bh implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewYearSendUIV2 f138113d;

    public bh(LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2) {
        this.f138113d = luckyMoneyNewYearSendUIV2;
    }

    @Override // java.lang.Runnable
    public void run() {
        LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2 = this.f138113d;
        luckyMoneyNewYearSendUIV2.M.setVisibility(0);
        luckyMoneyNewYearSendUIV2.F.setVisibility(0);
        luckyMoneyNewYearSendUIV2.N.setVisibility(0);
        luckyMoneyNewYearSendUIV2.E.setVisibility(0);
        View view = luckyMoneyNewYearSendUIV2.A;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$18", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$18", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        luckyMoneyNewYearSendUIV2.K.setVisibility(0);
        luckyMoneyNewYearSendUIV2.L.setVisibility(8);
        luckyMoneyNewYearSendUIV2.U.setVisibility(8);
        luckyMoneyNewYearSendUIV2.Y.setVisibility(8);
        if (!luckyMoneyNewYearSendUIV2.X6()) {
            luckyMoneyNewYearSendUIV2.Z.setChecked(true);
            luckyMoneyNewYearSendUIV2.S.setVisibility(0);
        }
        luckyMoneyNewYearSendUIV2.i7(true, luckyMoneyNewYearSendUIV2.M);
        luckyMoneyNewYearSendUIV2.i7(true, luckyMoneyNewYearSendUIV2.P);
    }
}
