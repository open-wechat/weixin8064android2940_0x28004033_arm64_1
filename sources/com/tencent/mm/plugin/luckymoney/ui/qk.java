package com.tencent.mm.plugin.luckymoney.ui;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import wq4.em3;

/* loaded from: classes10.dex */
public class qk extends androidx.recyclerview.widget.t2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rk f138728d;

    public qk(rk rkVar) {
        this.f138728d = rkVar;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        int i17;
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$10$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        if (i16 == 0) {
            rk rkVar = this.f138728d;
            LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI = rkVar.f138765d;
            if (!luckyMoneyPickEnvelopeUI.f137870q1 && (i17 = luckyMoneyPickEnvelopeUI.f137876w) >= 0 && i17 < ((ArrayList) luckyMoneyPickEnvelopeUI.f137874u).size()) {
                LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI2 = rkVar.f138765d;
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19272, 1, rkVar.f138765d.L, ((em) ((ArrayList) luckyMoneyPickEnvelopeUI2.f137874u).get(luckyMoneyPickEnvelopeUI2.f137876w)).f138238b.f398298f);
                rkVar.f138765d.f137870q1 = true;
            }
            LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI3 = rkVar.f138765d;
            int i18 = luckyMoneyPickEnvelopeUI3.f137876w;
            if (i18 >= 0 && i18 < ((ArrayList) luckyMoneyPickEnvelopeUI3.f137874u).size()) {
                LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI4 = rkVar.f138765d;
                em3 em3Var = ((em) ((ArrayList) luckyMoneyPickEnvelopeUI4.f137874u).get(luckyMoneyPickEnvelopeUI4.f137876w)).f138238b;
                if (em3Var.f398304o == 3) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22104, em3Var.f398298f, 2);
                }
            }
            rkVar.f138765d.h7();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$10$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$10$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        rk rkVar = this.f138728d;
        int iY = rkVar.f138765d.f137864n.y();
        LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI = rkVar.f138765d;
        if (!luckyMoneyPickEnvelopeUI.f137881z && luckyMoneyPickEnvelopeUI.A == 1 && iY == luckyMoneyPickEnvelopeUI.f137865o.getItemCount() - 1) {
            rkVar.f138765d.Q6(false);
        }
        LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI2 = rkVar.f138765d;
        int iT0 = rkVar.f138765d.f137863m.t0(luckyMoneyPickEnvelopeUI2.E.n(luckyMoneyPickEnvelopeUI2.f137864n));
        rkVar.f138765d.getClass();
        LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI3 = rkVar.f138765d;
        if (iT0 != luckyMoneyPickEnvelopeUI3.f137876w && iT0 >= 0 && iT0 < ((ArrayList) luckyMoneyPickEnvelopeUI3.f137874u).size()) {
            em emVar = (em) ((ArrayList) rkVar.f138765d.f137874u).get(iT0);
            em3 em3Var = emVar.f138238b;
            if (em3Var != null && (em3Var.f398301i == 1 || em3Var.f398305p == 1)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "expired: %s", Integer.valueOf(iT0));
                LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI4 = rkVar.f138765d;
                int i18 = luckyMoneyPickEnvelopeUI4.f137876w;
                if (i18 >= 0 && i18 < ((ArrayList) luckyMoneyPickEnvelopeUI4.f137874u).size()) {
                    LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI5 = rkVar.f138765d;
                    ((em) ((ArrayList) luckyMoneyPickEnvelopeUI5.f137874u).get(luckyMoneyPickEnvelopeUI5.f137876w)).f138237a = false;
                    LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI6 = rkVar.f138765d;
                    luckyMoneyPickEnvelopeUI6.d7(luckyMoneyPickEnvelopeUI6.f137876w, false);
                    rkVar.f138765d.f137876w = -1;
                }
                ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$10$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
                return;
            }
            if (emVar.f138239c) {
                rkVar.f138765d.f137876w = -2;
            } else if (emVar.f138237a) {
                emVar.f138237a = false;
                rkVar.f138765d.f137876w = -1;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "do select pos: %s", Integer.valueOf(iT0));
                LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI7 = rkVar.f138765d;
                int i19 = luckyMoneyPickEnvelopeUI7.f137876w;
                if (i19 >= 0 && i19 < ((ArrayList) luckyMoneyPickEnvelopeUI7.f137874u).size()) {
                    LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI8 = rkVar.f138765d;
                    ((em) ((ArrayList) luckyMoneyPickEnvelopeUI8.f137874u).get(luckyMoneyPickEnvelopeUI8.f137876w)).f138237a = false;
                    LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI9 = rkVar.f138765d;
                    luckyMoneyPickEnvelopeUI9.d7(luckyMoneyPickEnvelopeUI9.f137876w, false);
                }
                emVar.f138237a = true;
                LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI10 = rkVar.f138765d;
                luckyMoneyPickEnvelopeUI10.f137876w = iT0;
                luckyMoneyPickEnvelopeUI10.d7(iT0, true);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "post run finalSelect : %s lastSelect:%s", Integer.valueOf(iT0), Integer.valueOf(iY));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$10$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
