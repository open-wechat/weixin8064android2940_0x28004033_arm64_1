package com.tencent.mm.plugin.fav.ui;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ListView;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class g0 implements AbsListView.OnScrollListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavBaseUI f95296d;

    public g0(FavBaseUI favBaseUI) {
        this.f95296d = favBaseUI;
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
        ie0.a.b("com/tencent/mm/plugin/fav/ui/FavBaseUI$4", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/FavBaseUI$4", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/FavBaseUI$4", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        if (i16 == 0) {
            vz1.r3 r3VarTa = ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta();
            FavBaseUI favBaseUI = this.f95296d;
            if (r3VarTa.l1(favBaseUI.T6().f94908d, favBaseUI.T6().f94909e)) {
                long j16 = favBaseUI.T6().f94908d;
                if (favBaseUI.f94743w == null) {
                    favBaseUI.f94743w = LayoutInflater.from(com.tencent.mm.sdk.platformtools.a3.f181960a).inflate(R.layout.f44853ab4, (ViewGroup) null);
                }
                if (!favBaseUI.f94744x) {
                    favBaseUI.f94732i.addFooterView(favBaseUI.f94743w);
                    favBaseUI.f94744x = true;
                }
                ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/FavBaseUI$4", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
                return;
            }
            ListView listView = favBaseUI.f94732i;
            if (listView.getChildAt(listView.getChildCount() - 1) != null && favBaseUI.f94732i.getLastVisiblePosition() == favBaseUI.f94732i.getAdapter().getCount() - 1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteBaseUI", "at bottom call back", null);
                z16 = true;
            } else {
                z16 = false;
            }
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteBaseUI", "force bottom load data", null);
                if (!((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta().l1(favBaseUI.T6().f94908d, favBaseUI.T6().f94909e)) {
                    com.tencent.mm.sdk.platformtools.r4 r4Var = vz1.o1.f387406a;
                    if (vz1.k4.f387368m.get() > 0) {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavoriteBaseUI", "doing batchget, do not load data", null);
                    } else if (favBaseUI.f94728e) {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavoriteBaseUI", "onBottomLoadData loading, return", null);
                    } else {
                        favBaseUI.f94728e = true;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteBaseUI", "on bottom load data listener", null);
                        com.tencent.mm.sdk.platformtools.q3 q3Var = favBaseUI.f94736p;
                        Runnable runnable = favBaseUI.H;
                        q3Var.removeCallbacks(runnable);
                        favBaseUI.f94736p.post(runnable);
                    }
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/FavBaseUI$4", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
    }
}
