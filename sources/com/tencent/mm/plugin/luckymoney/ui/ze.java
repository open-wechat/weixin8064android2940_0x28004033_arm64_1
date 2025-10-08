package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class ze implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.luckymoney.model.s5 f139100d;

    /* renamed from: e */
    public final /* synthetic */ LuckyMoneyNewYearReceiveUIV2 f139101e;

    public ze(LuckyMoneyNewYearReceiveUIV2 luckyMoneyNewYearReceiveUIV2, com.tencent.mm.plugin.luckymoney.model.s5 s5Var) {
        this.f139101e = luckyMoneyNewYearReceiveUIV2;
        this.f139100d = s5Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = LuckyMoneyNewYearReceiveUIV2.S1;
        LuckyMoneyNewYearReceiveUIV2 luckyMoneyNewYearReceiveUIV2 = this.f139101e;
        if (luckyMoneyNewYearReceiveUIV2.isFinishing() || luckyMoneyNewYearReceiveUIV2.isDestroyed()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUIV2", "this activity has finished", null);
            return;
        }
        com.tencent.mm.plugin.luckymoney.model.s5 s5Var = this.f139100d;
        String strO = com.tencent.mm.wallet_core.ui.r1.o(s5Var.f136883h.f137031q / 100.0d);
        View viewFindViewById = luckyMoneyNewYearReceiveUIV2.findViewById(R.id.j4g);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearReceiveUIV2", "doUpdateAmount", "(Lcom/tencent/mm/plugin/luckymoney/model/NetSceneOpenLuckyMoney;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearReceiveUIV2", "doUpdateAmount", "(Lcom/tencent/mm/plugin/luckymoney/model/NetSceneOpenLuckyMoney;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        luckyMoneyNewYearReceiveUIV2.f137664o.setVisibility(0);
        luckyMoneyNewYearReceiveUIV2.f137663n.setVisibility(0);
        luckyMoneyNewYearReceiveUIV2.f137663n.setContentDescription(strO);
        luckyMoneyNewYearReceiveUIV2.f137663n.setFinalText(strO);
        LuckyMoneyAutoScrollView luckyMoneyAutoScrollView = luckyMoneyNewYearReceiveUIV2.f137663n;
        luckyMoneyAutoScrollView.f137283y = new nf(luckyMoneyNewYearReceiveUIV2, s5Var);
        com.tencent.mm.sdk.platformtools.x3.h(new j(luckyMoneyAutoScrollView));
    }
}
