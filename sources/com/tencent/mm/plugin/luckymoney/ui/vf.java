package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class vf implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyNewYearReceiveUIV2 f138922d;

    public vf(LuckyMoneyNewYearReceiveUIV2 luckyMoneyNewYearReceiveUIV2) {
        this.f138922d = luckyMoneyNewYearReceiveUIV2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearReceiveUIV2$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUIV2", "click voicePlayer", null);
        LuckyMoneyNewYearReceiveUIV2 luckyMoneyNewYearReceiveUIV2 = this.f138922d;
        if (luckyMoneyNewYearReceiveUIV2.f137677u1) {
            luckyMoneyNewYearReceiveUIV2.W6(true);
        } else {
            int i16 = luckyMoneyNewYearReceiveUIV2.G1;
            if (i16 == 3) {
                LuckyMoneyNewYearReceiveUIV2.M6(luckyMoneyNewYearReceiveUIV2);
            } else if (i16 == 2) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUIV2", "voice is downloading", null);
                luckyMoneyNewYearReceiveUIV2.H1 = true;
                com.tencent.mm.ui.widget.dialog.r3 r3Var = luckyMoneyNewYearReceiveUIV2.B;
                if (r3Var != null) {
                    r3Var.show();
                }
            } else if (i16 == 4) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUIV2", "voice down fail", null);
                tw4.u7.m(luckyMoneyNewYearReceiveUIV2.getContext(), luckyMoneyNewYearReceiveUIV2.getContext().getResources().getString(R.string.gk4));
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearReceiveUIV2$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
