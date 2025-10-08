package com.tencent.mm.plugin.aa.ui;

import android.widget.AbsListView;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class y implements AbsListView.OnScrollListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AAQueryListUI f68667d;

    public y(AAQueryListUI aAQueryListUI) {
        this.f68667d = aAQueryListUI;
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
        ie0.a.b("com/tencent/mm/plugin/aa/ui/AAQueryListUI$2", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        AAQueryListUI aAQueryListUI = this.f68667d;
        if (aAQueryListUI.f68264i.getLastVisiblePosition() == aAQueryListUI.f68264i.getCount() - 1 && aAQueryListUI.f68264i.getCount() > 0 && !aAQueryListUI.f68268p && !aAQueryListUI.f68267o) {
            aAQueryListUI.f68264i.addFooterView(aAQueryListUI.f68269q);
            aAQueryListUI.W6(false, aAQueryListUI.f68272t);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/aa/ui/AAQueryListUI$2", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/aa/ui/AAQueryListUI$2", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/aa/ui/AAQueryListUI$2", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
    }
}
