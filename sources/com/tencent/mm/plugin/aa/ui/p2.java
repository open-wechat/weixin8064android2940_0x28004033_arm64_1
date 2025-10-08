package com.tencent.mm.plugin.aa.ui;

import android.widget.AbsListView;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class p2 implements AbsListView.OnScrollListener {

    /* renamed from: d */
    public final /* synthetic */ LaunchAAByPersonAmountSelectUI f68555d;

    public p2(LaunchAAByPersonAmountSelectUI launchAAByPersonAmountSelectUI) {
        this.f68555d = launchAAByPersonAmountSelectUI;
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
        ie0.a.b("com/tencent/mm/plugin/aa/ui/LaunchAAByPersonAmountSelectUI$7", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/aa/ui/LaunchAAByPersonAmountSelectUI$7", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/aa/ui/LaunchAAByPersonAmountSelectUI$7", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        if (i16 == 1) {
            this.f68555d.hideTenpayKB();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/aa/ui/LaunchAAByPersonAmountSelectUI$7", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
    }
}
