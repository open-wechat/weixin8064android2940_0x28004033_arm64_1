package com.tencent.mm.plugin.card.ui;

import android.widget.AbsListView;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class x2 implements AbsListView.OnScrollListener {

    /* renamed from: d */
    public final /* synthetic */ CardListSelectedUI f90055d;

    public x2(CardListSelectedUI cardListSelectedUI) {
        this.f90055d = cardListSelectedUI;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i16, int i17, int i18) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i18));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/CardListSelectedUI$4", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        if (absListView.getLastVisiblePosition() == absListView.getCount() - 1) {
            CardListSelectedUI cardListSelectedUI = this.f90055d;
            if (!cardListSelectedUI.f89507r) {
                cardListSelectedUI.K6();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/CardListSelectedUI$4", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/CardListSelectedUI$4", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/CardListSelectedUI$4", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
    }
}
