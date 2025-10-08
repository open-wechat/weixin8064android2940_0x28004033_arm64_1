package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import android.widget.AbsListView;
import android.widget.ListView;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class x9 implements AbsListView.OnScrollListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveFansListUI f104882d;

    public x9(FinderLiveFansListUI finderLiveFansListUI) {
        this.f104882d = finderLiveFansListUI;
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
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderLiveFansListUI$initView$2", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveFansListUI$initView$2", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderLiveFansListUI$initView$2", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        if (i16 == 0 && absListView != null && !absListView.canScrollVertically(1)) {
            FinderLiveFansListUI finderLiveFansListUI = this.f104882d;
            if (finderLiveFansListUI.f103578x) {
                finderLiveFansListUI.U6();
            } else {
                ListView listView = finderLiveFansListUI.f103574t;
                if (listView == null) {
                    kotlin.jvm.internal.o.o("listView");
                    throw null;
                }
                if (listView.getFooterViewsCount() == 0) {
                    ListView listView2 = finderLiveFansListUI.f103574t;
                    if (listView2 == null) {
                        kotlin.jvm.internal.o.o("listView");
                        throw null;
                    }
                    listView2.addFooterView(View.inflate(finderLiveFansListUI, R.layout.b26, null));
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveFansListUI$initView$2", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
    }
}
