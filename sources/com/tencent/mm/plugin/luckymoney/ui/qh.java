package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class qh implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewYearSendUIV2 f138725d;

    public qh(LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2) {
        this.f138725d = luckyMoneyNewYearSendUIV2;
    }

    @Override // java.lang.Runnable
    public void run() {
        LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2 = this.f138725d;
        String strD = com.tencent.mm.plugin.luckymoney.model.r4.d(luckyMoneyNewYearSendUIV2.D1, luckyMoneyNewYearSendUIV2.f137771w1);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strD)) {
            luckyMoneyNewYearSendUIV2.U6(6);
            return;
        }
        View view = luckyMoneyNewYearSendUIV2.f137778y0;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$30", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$30", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = luckyMoneyNewYearSendUIV2.f137744n;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$30", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$30", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = luckyMoneyNewYearSendUIV2.f137748p;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$30", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$30", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (luckyMoneyNewYearSendUIV2.f137771w1.equals("loop")) {
            if (luckyMoneyNewYearSendUIV2.f137740l1.getVisibility() == 0) {
                com.tencent.mm.plugin.luckymoney.model.r4.m(luckyMoneyNewYearSendUIV2.f137771w1, strD, luckyMoneyNewYearSendUIV2.f137740l1, luckyMoneyNewYearSendUIV2.f137750p1, luckyMoneyNewYearSendUIV2.f137753q1, luckyMoneyNewYearSendUIV2.f137756r1);
                return;
            } else {
                com.tencent.mm.plugin.luckymoney.model.r4.m(luckyMoneyNewYearSendUIV2.f137771w1, strD, luckyMoneyNewYearSendUIV2.f137750p1, luckyMoneyNewYearSendUIV2.f137740l1, luckyMoneyNewYearSendUIV2.f137753q1, luckyMoneyNewYearSendUIV2.f137756r1);
                return;
            }
        }
        if (luckyMoneyNewYearSendUIV2.f137740l1.getVisibility() == 0) {
            com.tencent.mm.plugin.luckymoney.model.r4.m(luckyMoneyNewYearSendUIV2.f137771w1, strD, luckyMoneyNewYearSendUIV2.f137750p1, luckyMoneyNewYearSendUIV2.f137740l1, luckyMoneyNewYearSendUIV2.f137753q1, luckyMoneyNewYearSendUIV2.f137756r1);
        } else {
            com.tencent.mm.plugin.luckymoney.model.r4.m(luckyMoneyNewYearSendUIV2.f137771w1, strD, luckyMoneyNewYearSendUIV2.f137740l1, luckyMoneyNewYearSendUIV2.f137750p1, luckyMoneyNewYearSendUIV2.f137753q1, luckyMoneyNewYearSendUIV2.f137756r1);
        }
    }
}
