package com.tencent.mm.plugin.fav.ui;

import android.widget.AbsListView;
import android.widget.ListView;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class t0 implements AbsListView.OnScrollListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavCleanUI f95767d;

    public t0(FavCleanUI favCleanUI) {
        this.f95767d = favCleanUI;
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
        ie0.a.b("com/tencent/mm/plugin/fav/ui/FavCleanUI$2", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/FavCleanUI$2", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/FavCleanUI$2", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        if (i16 == 0) {
            FavCleanUI favCleanUI = this.f95767d;
            ListView listView = favCleanUI.f94770h;
            if (listView.getChildAt(listView.getChildCount() - 1) != null && favCleanUI.f94770h.getLastVisiblePosition() == favCleanUI.f94770h.getAdapter().getCount() - 1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavCleanUI", "at bottom call back", null);
                z16 = true;
            } else {
                z16 = false;
            }
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavCleanUI", "force bottom load data", null);
                if (favCleanUI.f94768f.A) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavCleanUI", "has shown all, do not load data", null);
                } else if (favCleanUI.f94769g) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavCleanUI", "onBottomLoadData loading, return", null);
                } else {
                    favCleanUI.f94769g = true;
                    if (favCleanUI.f94770h.getFooterViewsCount() == 0) {
                        favCleanUI.f94770h.addFooterView(favCleanUI.f94776q);
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavCleanUI", "on bottom load data listener", null);
                    com.tencent.mm.sdk.platformtools.q3 q3Var = favCleanUI.f94774o;
                    Runnable runnable = favCleanUI.f94781v;
                    q3Var.removeCallbacks(runnable);
                    favCleanUI.f94774o.post(runnable);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/FavCleanUI$2", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
    }
}
