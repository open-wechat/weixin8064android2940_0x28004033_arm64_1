package com.tencent.mm.plugin.luckymoney.ui;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import wq4.em3;

/* loaded from: classes10.dex */
public class bm implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ em f138117d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ cm f138118e;

    public bm(cm cmVar, em emVar) {
        this.f138118e = cmVar;
        this.f138117d = emVar;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$CreateEnvelopeVH$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int action = motionEvent.getAction();
        cm cmVar = this.f138118e;
        if (action == 0) {
            cmVar.f138158n.setIconColor(cmVar.f138160p.getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_1));
            cmVar.f138156i.setTextColor(cmVar.f138160p.getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_1));
        } else {
            cmVar.f138158n.setIconColor(cmVar.f138160p.getContext().getResources().getColor(R.color.f36176x2));
            cmVar.f138156i.setTextColor(cmVar.f138160p.getContext().getResources().getColor(R.color.f36176x2));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "on click ", null);
            em3 em3Var = this.f138117d.f138238b;
            com.tencent.mm.wallet_core.ui.r1.d0(em3Var.f398309t, em3Var.f398310u, 0, 1100);
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Integer numValueOf = Integer.valueOf(cmVar.f138160p.f137877x + 1);
            Integer numValueOf2 = Integer.valueOf(cmVar.f138160p.f137876w + 1);
            LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI = cmVar.f138160p;
            String str = luckyMoneyPickEnvelopeUI.L;
            String strS6 = luckyMoneyPickEnvelopeUI.S6();
            LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI2 = cmVar.f138160p;
            g0Var.c(18892, 32, numValueOf, numValueOf2, str, strS6, luckyMoneyPickEnvelopeUI2.K, Integer.valueOf(luckyMoneyPickEnvelopeUI2.f137865o.getItemCount() - 1), Integer.valueOf(cmVar.f138160p.R6()), Integer.valueOf(cmVar.f138160p.b7()), cmVar.f138160p.a7());
            if (cmVar.f138152e == 1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "click CreateEnvelopeVH: %s", Integer.valueOf(cmVar.getLayoutPosition()));
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$CreateEnvelopeVH$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
