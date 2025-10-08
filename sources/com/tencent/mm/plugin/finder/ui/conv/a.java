package com.tencent.mm.plugin.finder.ui.conv;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.k0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.plugin.finder.assist.r7;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.view.manager.FinderStaggeredGridLayoutManager;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl2.t;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.c0;
import ph5.z;
import wq4.ll2;
import wq4.um2;

/* loaded from: classes9.dex */
public final class a implements k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderConvSearchFeedFragment f121334d;

    public a(FinderConvSearchFeedFragment finderConvSearchFeedFragment) {
        this.f121334d = finderConvSearchFeedFragment;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        int i16;
        Iterator it;
        List list = (List) obj;
        FinderConvSearchFeedFragment finderConvSearchFeedFragment = this.f121334d;
        b bVar = finderConvSearchFeedFragment.f121332y;
        if (bVar == null) {
            o.o("presenter");
            throw null;
        }
        String query = finderConvSearchFeedFragment.f121331x;
        o.d(list);
        o.g(query, "query");
        m2.j("FinderConvSearchFeedPresenter", "onSearchResult size=" + list.size(), null);
        ArrayList arrayList = bVar.f121335d;
        arrayList.size();
        arrayList.clear();
        Iterator it5 = list.iterator();
        long j16 = -1;
        while (true) {
            i16 = 0;
            if (!it5.hasNext()) {
                break;
            }
            ll2 ll2Var = (ll2) it5.next();
            long j17 = ll2Var.getLong(0);
            String string = ll2Var.getString(3);
            um2 um2Var = (um2) ll2Var.getCustom(2);
            long j18 = ll2Var.getLong(1);
            if (j17 == 0 || um2Var == null || j18 == 0) {
                it = it5;
            } else {
                long jA = com.tencent.mm.ui.gridviewheaders.a.e().a(new Date(j18));
                it = it5;
                FinderItem finderItemA = FinderItem.Companion.a(r7.f97042a.c(um2Var), 16);
                finderItemA.setMsgId(j17);
                finderItemA.setMsgTalker(string);
                BaseFinderFeed baseFinderFeedP = t.f214868a.p(finderItemA);
                if (jA != j16) {
                    arrayList.add(new m(j18));
                    j16 = jA;
                }
                arrayList.add(baseFinderFeedP);
            }
            it5 = it;
        }
        bVar.c().f121350f = query;
        c2 adapter = bVar.c().b().getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        k kVarC = bVar.c();
        FrameLayout frameLayout = kVarC.f121354j;
        if (frameLayout == null) {
            o.o("loadingLayout");
            throw null;
        }
        frameLayout.setVisibility(8);
        View view = kVarC.f121357m;
        if (view == null) {
            o.o("retryView");
            throw null;
        }
        view.setOnClickListener(null);
        bVar.c().c().k(true);
        bVar.c().c().E(true);
        if (arrayList.isEmpty()) {
            k kVarC2 = bVar.c();
            FrameLayout frameLayout2 = kVarC2.f121354j;
            if (frameLayout2 == null) {
                o.o("loadingLayout");
                throw null;
            }
            frameLayout2.setVisibility(0);
            View view2 = kVarC2.f121355k;
            if (view2 == null) {
                o.o("loadingView");
                throw null;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/ui/conv/FinderConvSearchFeedViewCallback", "showNothingTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/ui/conv/FinderConvSearchFeedViewCallback", "showNothingTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = kVarC2.f121356l;
            if (view3 == null) {
                o.o("nothingView");
                throw null;
            }
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/ui/conv/FinderConvSearchFeedViewCallback", "showNothingTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/ui/conv/FinderConvSearchFeedViewCallback", "showNothingTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view4 = kVarC2.f121357m;
            if (view4 == null) {
                o.o("retryView");
                throw null;
            }
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/ui/conv/FinderConvSearchFeedViewCallback", "showNothingTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/finder/ui/conv/FinderConvSearchFeedViewCallback", "showNothingTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            i75.c loadMoreFooter = bVar.c().c().getLoadMoreFooter();
            View view5 = loadMoreFooter != null ? loadMoreFooter.getView() : null;
            if (view5 != null) {
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(8);
                Collections.reverse(arrayList5);
                View view6 = view5;
                ie0.a.d(view6, arrayList5.toArray(), "com/tencent/mm/plugin/finder/ui/conv/FinderConvSearchFeedPresenter", "onSearchResult", "(Ljava/lang/String;Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(view6, "com/tencent/mm/plugin/finder/ui/conv/FinderConvSearchFeedPresenter", "onSearchResult", "(Ljava/lang/String;Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            i75.c loadMoreFooter2 = bVar.c().c().getLoadMoreFooter();
            View view7 = loadMoreFooter2 != null ? loadMoreFooter2.getView() : null;
            if (view7 != null) {
                ArrayList arrayList6 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList6.add(0);
                Collections.reverse(arrayList6);
                View view8 = view7;
                ie0.a.d(view8, arrayList6.toArray(), "com/tencent/mm/plugin/finder/ui/conv/FinderConvSearchFeedPresenter", "onSearchResult", "(Ljava/lang/String;Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view7.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(view8, "com/tencent/mm/plugin/finder/ui/conv/FinderConvSearchFeedPresenter", "onSearchResult", "(Ljava/lang/String;Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        k kVarC3 = bVar.c();
        b bVar2 = kVarC3.f121347c;
        if (x8.L0(bVar2.f121335d)) {
            View view9 = kVarC3.f121358n;
            if (view9 == null) {
                o.o("dateHeaderContainer");
                throw null;
            }
            ArrayList arrayList7 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList7.add(8);
            Collections.reverse(arrayList7);
            ie0.a.d(view9, arrayList7.toArray(), "com/tencent/mm/plugin/finder/ui/conv/FinderConvSearchFeedViewCallback", "initDateHeader", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view9.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(view9, "com/tencent/mm/plugin/finder/ui/conv/FinderConvSearchFeedViewCallback", "initDateHeader", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view10 = kVarC3.f121358n;
        if (view10 == null) {
            o.o("dateHeaderContainer");
            throw null;
        }
        ArrayList arrayList8 = new ArrayList();
        ThreadLocal threadLocal4 = je0.c.f279565a;
        arrayList8.add(0);
        Collections.reverse(arrayList8);
        ie0.a.d(view10, arrayList8.toArray(), "com/tencent/mm/plugin/finder/ui/conv/FinderConvSearchFeedViewCallback", "initDateHeader", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view10.setVisibility(((Integer) arrayList8.get(0)).intValue());
        ie0.a.f(view10, "com/tencent/mm/plugin/finder/ui/conv/FinderConvSearchFeedViewCallback", "initDateHeader", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int[] iArr = new int[2];
        RecyclerView.LayoutManager layoutManager = kVarC3.b().getLayoutManager();
        FinderStaggeredGridLayoutManager finderStaggeredGridLayoutManager = layoutManager instanceof FinderStaggeredGridLayoutManager ? (FinderStaggeredGridLayoutManager) layoutManager : null;
        if (finderStaggeredGridLayoutManager != null) {
            finderStaggeredGridLayoutManager.u(iArr);
        }
        Integer numE0 = z.e0(iArr);
        int iIntValue = numE0 != null ? numE0.intValue() : 0;
        Iterator it6 = bVar2.f121335d.iterator();
        while (it6.hasNext()) {
            Object next = it6.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            c75.c cVar = (c75.c) next;
            m mVar = cVar instanceof m ? (m) cVar : null;
            if (mVar != null && iIntValue >= i16) {
                TextView textView = kVarC3.f121359o;
                if (textView == null) {
                    o.o("dateHeaderTv");
                    throw null;
                }
                textView.setText(com.tencent.mm.ui.gridviewheaders.a.e().c(new Date(mVar.f121362d), kVarC3.f121345a));
            }
            i16 = i17;
        }
    }
}
