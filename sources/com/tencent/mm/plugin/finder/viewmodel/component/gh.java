package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class gh extends androidx.recyclerview.widget.t2 {

    /* renamed from: d, reason: collision with root package name */
    public float f126463d = 100.0f;

    /* renamed from: e, reason: collision with root package name */
    public boolean f126464e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ hh f126465f;

    public gh(hh hhVar) {
        this.f126465f = hhVar;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        View view;
        List data;
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderFullFeedGuideUIC$setRecyclerView$1$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        hh hhVar = this.f126465f;
        if (i16 == 0) {
            int i17 = -1;
            if (hhVar.f126562e == null && !hhVar.f126564g && hhVar.f126567m != null) {
                androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
                WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
                if (wxRecyclerAdapter != null && (data = wxRecyclerAdapter.getData()) != null) {
                    Iterator it = data.iterator();
                    int i18 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        c75.c cVar = (c75.c) it.next();
                        BaseFinderFeed baseFinderFeed = hhVar.f126567m;
                        if (baseFinderFeed != null && cVar.getItemId() == baseFinderFeed.getItemId()) {
                            i17 = i18;
                            break;
                        }
                        i18++;
                    }
                }
                if (i17 >= 0) {
                    androidx.recyclerview.widget.h3 h3VarO0 = recyclerView.o0(i17);
                    hhVar.f126562e = (h3VarO0 == null || (view = h3VarO0.itemView) == null) ? null : view.findViewById(R.id.gvs);
                    View view2 = hhVar.f126562e;
                    if (view2 != null) {
                        ArrayList arrayList2 = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList2.add(0);
                        Collections.reverse(arrayList2);
                        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderFullFeedGuideUIC$setRecyclerView$1$1", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(view2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderFullFeedGuideUIC$setRecyclerView$1$1", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                }
            } else if (hhVar.f126566i) {
                BaseFinderFeed baseFinderFeed2 = hhVar.f126567m;
                if (baseFinderFeed2 != null && baseFinderFeed2.getIsShowGuideTips() == 1) {
                    View view3 = hhVar.f126562e;
                    if (view3 != null) {
                        ArrayList arrayList3 = new ArrayList();
                        ThreadLocal threadLocal2 = je0.c.f279565a;
                        arrayList3.add(8);
                        Collections.reverse(arrayList3);
                        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderFullFeedGuideUIC$setRecyclerView$1$1", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                        ie0.a.f(view3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderFullFeedGuideUIC$setRecyclerView$1$1", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    hhVar.getClass();
                    RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                    if ((layoutManager instanceof LinearLayoutManager) && ((LinearLayoutManager) layoutManager).t() == 1) {
                        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_FULL_FEED_GUIDE_BOOLEAN, Boolean.TRUE);
                    }
                }
                BaseFinderFeed baseFinderFeed3 = hhVar.f126567m;
                if (baseFinderFeed3 != null) {
                    baseFinderFeed3.C1(-1);
                }
            }
            this.f126464e = false;
        } else if (hhVar.f126562e != null && i16 == 1) {
            hhVar.f126566i = true;
            this.f126464e = true;
        }
        if (i16 == 1) {
            hhVar.f126568n.removeCallbacksAndMessages(null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderFullFeedGuideUIC$setRecyclerView$1$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        View view;
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderFullFeedGuideUIC$setRecyclerView$1$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        if (this.f126464e && (view = this.f126465f.f126562e) != null) {
            float f16 = this.f126463d - (i17 / 5.0f);
            this.f126463d = f16;
            float fA = a4.a.a(f16, 0.0f, 100.0f);
            this.f126463d = fA;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(Float.valueOf(fA / 100.0f));
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderFullFeedGuideUIC$setRecyclerView$1$1", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/viewmodel/component/FinderFullFeedGuideUIC$setRecyclerView$1$1", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderFullFeedGuideUIC$setRecyclerView$1$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
