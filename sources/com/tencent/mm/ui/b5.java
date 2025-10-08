package com.tencent.mm.ui;

import android.graphics.Rect;
import android.view.View;
import android.widget.AbsListView;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class b5 implements AbsListView.OnScrollListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameIconViewTipPreference f185613d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FindMoreFriendsUI f185614e;

    public b5(FindMoreFriendsUI findMoreFriendsUI, GameIconViewTipPreference gameIconViewTipPreference) {
        this.f185614e = findMoreFriendsUI;
        this.f185613d = gameIconViewTipPreference;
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
        ie0.a.b("com/tencent/mm/ui/FindMoreFriendsUI$32", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        ie0.a.h(this, "com/tencent/mm/ui/FindMoreFriendsUI$32", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/FindMoreFriendsUI$32", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        if (i16 == 0) {
            FindMoreFriendsUI findMoreFriendsUI = this.f185614e;
            int firstVisiblePosition = findMoreFriendsUI.f185066w.f186229u.getFirstVisiblePosition();
            int lastVisiblePosition = findMoreFriendsUI.f185066w.f186229u.getLastVisiblePosition();
            View view = this.f185613d.O1;
            if (view == null || (findMoreFriendsUI.f185066w.o("more_tab_game_recommend") > lastVisiblePosition && findMoreFriendsUI.f185066w.o("more_tab_game_recommend") < firstVisiblePosition)) {
                ie0.a.h(this, "com/tencent/mm/ui/FindMoreFriendsUI$32", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
                return;
            } else if (view.getLocalVisibleRect(new Rect())) {
                findMoreFriendsUI.a1();
            }
        }
        ie0.a.h(this, "com/tencent/mm/ui/FindMoreFriendsUI$32", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
    }
}
