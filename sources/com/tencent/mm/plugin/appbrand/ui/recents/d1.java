package com.tencent.mm.plugin.appbrand.ui.recents;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.plugin.appbrand.appusage.AppBrandRecentTaskInfo;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class d1 extends t2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandLauncherRecentsList f84835d;

    public d1(AppBrandLauncherRecentsList appBrandLauncherRecentsList, b0 b0Var) {
        this.f84835d = appBrandLauncherRecentsList;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsList$RecentsListScrollListener", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        boolean z16 = i16 == 2;
        AppBrandLauncherRecentsList appBrandLauncherRecentsList = this.f84835d;
        appBrandLauncherRecentsList.L = z16;
        if (i16 == 0) {
            appBrandLauncherRecentsList.P(this);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsList$RecentsListScrollListener", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsList$RecentsListScrollListener", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        AppBrandLauncherRecentsList.Z(this.f84835d);
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsList$RecentsListScrollListener", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }

    @Override // java.lang.Runnable
    public void run() {
        LinearLayoutManager linearLayoutManager;
        c1 c1Var;
        AppBrandRecentTaskInfo appBrandRecentTaskInfoH;
        AppBrandLauncherRecentsList appBrandLauncherRecentsList = this.f84835d;
        if (appBrandLauncherRecentsList.f84784w == null || (linearLayoutManager = appBrandLauncherRecentsList.f84785x) == null || appBrandLauncherRecentsList.f84787y == null || appBrandLauncherRecentsList.D == null) {
            return;
        }
        int iY = appBrandLauncherRecentsList.f84785x.y();
        for (int iW = linearLayoutManager.w(); iW <= iY; iW++) {
            h3 h3VarO0 = appBrandLauncherRecentsList.f84784w.o0(iW);
            if ((h3VarO0 instanceof c1) && (appBrandRecentTaskInfoH = (c1Var = (c1) h3VarO0).h()) != null) {
                appBrandLauncherRecentsList.D.b(c1Var, appBrandRecentTaskInfoH.f71950y);
            }
        }
    }
}
