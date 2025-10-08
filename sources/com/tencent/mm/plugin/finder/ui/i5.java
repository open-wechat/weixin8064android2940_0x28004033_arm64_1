package com.tencent.mm.plugin.finder.ui;

import android.widget.AbsListView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class i5 implements AbsListView.OnScrollListener {

    /* renamed from: d */
    public final /* synthetic */ FinderFansListUI f121662d;

    public i5(FinderFansListUI finderFansListUI) {
        this.f121662d = finderFansListUI;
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
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderFansListUI$initView$2", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderFansListUI$initView$2", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderFansListUI$initView$2", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        if (i16 == 0 && absListView != null && !absListView.canScrollVertically(1)) {
            FinderFansListUI finderFansListUI = this.f121662d;
            if (finderFansListUI.f120886u) {
                finderFansListUI.U6();
            } else {
                FinderFansListUI.T6(finderFansListUI);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderFansListUI$initView$2", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
    }
}
