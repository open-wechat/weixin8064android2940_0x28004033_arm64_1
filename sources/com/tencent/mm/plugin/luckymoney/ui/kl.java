package com.tencent.mm.plugin.luckymoney.ui;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class kl extends androidx.recyclerview.widget.t2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyPickEnvelopeUI f138493d;

    public kl(LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI) {
        this.f138493d = luckyMoneyPickEnvelopeUI;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$23", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        if (i16 == 0) {
            LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI = this.f138493d;
            int iY = luckyMoneyPickEnvelopeUI.f137871r.y();
            boolean z16 = luckyMoneyPickEnvelopeUI.f137881z;
            int i17 = luckyMoneyPickEnvelopeUI.A;
            luckyMoneyPickEnvelopeUI.f137872s.getItemCount();
            if (!luckyMoneyPickEnvelopeUI.f137881z && luckyMoneyPickEnvelopeUI.A == 1 && iY == luckyMoneyPickEnvelopeUI.f137872s.getItemCount() - 1) {
                luckyMoneyPickEnvelopeUI.Q6(false);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$23", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$23", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$23", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
