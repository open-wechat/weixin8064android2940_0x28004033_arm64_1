package com.tencent.mm.plugin.finder.ui.fav;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.jd0;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import sf2.j5;
import wq4.al2;

/* loaded from: classes2.dex */
public class u {

    /* renamed from: a, reason: collision with root package name */
    public final Activity f121521a;

    /* renamed from: b, reason: collision with root package name */
    public final FinderGlobalFavFeedFragment f121522b;

    /* renamed from: c, reason: collision with root package name */
    public final a f121523c;

    /* renamed from: d, reason: collision with root package name */
    public final View f121524d;

    /* renamed from: e, reason: collision with root package name */
    public FinderRefreshLayout f121525e;

    /* renamed from: f, reason: collision with root package name */
    public WxRecyclerAdapter f121526f;

    /* renamed from: g, reason: collision with root package name */
    public WxRecyclerView f121527g;

    /* renamed from: h, reason: collision with root package name */
    public FrameLayout f121528h;

    /* renamed from: i, reason: collision with root package name */
    public View f121529i;

    /* renamed from: j, reason: collision with root package name */
    public View f121530j;

    /* renamed from: k, reason: collision with root package name */
    public View f121531k;

    /* renamed from: l, reason: collision with root package name */
    public final di5.r f121532l;

    /* renamed from: m, reason: collision with root package name */
    public final jd0 f121533m;

    /* renamed from: n, reason: collision with root package name */
    public FinderGlobalFavLoaderMoreFooter f121534n;

    public u(Activity context, FinderGlobalFavFeedFragment fragment, a presenter, View view) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(fragment, "fragment");
        kotlin.jvm.internal.o.g(presenter, "presenter");
        this.f121521a = context;
        this.f121522b = fragment;
        this.f121523c = presenter;
        this.f121524d = view;
        t tVar = new t(this);
        this.f121532l = tVar;
        this.f121533m = new p(tVar);
    }

    public final View a(int i16) {
        View view = this.f121524d;
        View viewFindViewById = view != null ? view.findViewById(i16) : null;
        if (viewFindViewById != null) {
            return viewFindViewById;
        }
        View viewFindViewById2 = this.f121521a.findViewById(i16);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        return viewFindViewById2;
    }

    public jd0 b() {
        return this.f121533m;
    }

    public FinderGlobalFavLoaderMoreFooter c(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return new FinderGlobalFavLoaderMoreFooter(context, null);
    }

    public final WxRecyclerView d() {
        WxRecyclerView wxRecyclerView = this.f121527g;
        if (wxRecyclerView != null) {
            return wxRecyclerView;
        }
        kotlin.jvm.internal.o.o("recyclerView");
        throw null;
    }

    public final FinderRefreshLayout e() {
        FinderRefreshLayout finderRefreshLayout = this.f121525e;
        if (finderRefreshLayout != null) {
            return finderRefreshLayout;
        }
        kotlin.jvm.internal.o.o("rlLayout");
        throw null;
    }

    public final void f() {
        FrameLayout frameLayout = this.f121528h;
        if (frameLayout == null) {
            kotlin.jvm.internal.o.o("loadingLayout");
            throw null;
        }
        frameLayout.setVisibility(8);
        View view = this.f121531k;
        if (view != null) {
            view.setOnClickListener(null);
        } else {
            kotlin.jvm.internal.o.o("retryView");
            throw null;
        }
    }

    public final void g() {
        h42.n nVarM3;
        this.f121528h = (FrameLayout) a(R.id.f40819dg3);
        this.f121529i = a(R.id.lbi);
        this.f121530j = a(R.id.dft);
        this.f121531k = a(R.id.m2g);
        this.f121525e = (FinderRefreshLayout) a(R.id.m6e);
        Activity activity = this.f121521a;
        FinderGlobalFavLoaderMoreFooter finderGlobalFavLoaderMoreFooterC = c(activity);
        a aVar = this.f121523c;
        finderGlobalFavLoaderMoreFooterC.setDataList(aVar.c());
        finderGlobalFavLoaderMoreFooterC.removeAllViews();
        View.inflate(finderGlobalFavLoaderMoreFooterC.getContext(), R.layout.bsa, finderGlobalFavLoaderMoreFooterC);
        this.f121534n = finderGlobalFavLoaderMoreFooterC;
        FinderRefreshLayout finderRefreshLayoutE = e();
        FinderGlobalFavLoaderMoreFooter finderGlobalFavLoaderMoreFooter = this.f121534n;
        kotlin.jvm.internal.o.d(finderGlobalFavLoaderMoreFooter);
        finderRefreshLayoutE.D(finderGlobalFavLoaderMoreFooter);
        RecyclerView recyclerView = e().getRecyclerView();
        kotlin.jvm.internal.o.e(recyclerView, "null cannot be cast to non-null type com.tencent.mm.view.recyclerview.WxRecyclerView");
        this.f121527g = (WxRecyclerView) recyclerView;
        d().setLayoutManager(b().d(activity));
        d().setItemAnimator(null);
        this.f121526f = new WxRecyclerAdapter(b().a(), aVar.c(), false, 4, null);
        d().N(b().c());
        WxRecyclerView wxRecyclerViewD = d();
        WxRecyclerAdapter wxRecyclerAdapter = this.f121526f;
        if (wxRecyclerAdapter == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        wxRecyclerViewD.setAdapter(wxRecyclerAdapter);
        FinderGlobalFavFeedFragment fragment = this.f121522b;
        kotlin.jvm.internal.o.g(fragment, "fragment");
        jz jzVar = (jz) d05.z.f207384a.b(fragment).e(jz.class);
        if (jzVar != null && (nVarM3 = jzVar.M3(-1)) != null) {
            nVarM3.d(d());
        }
        WxRecyclerAdapter wxRecyclerAdapter2 = this.f121526f;
        if (wxRecyclerAdapter2 == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        wxRecyclerAdapter2.f20416o = new q(this);
        if (wxRecyclerAdapter2 == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        wxRecyclerAdapter2.f20415n = new r(this);
        e().setOnSimpleAction(new s(this));
    }

    public boolean h(al2 al2Var, View view, int i16, j5 feed) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(feed, "feed");
        return false;
    }

    public final void i(List positionList) {
        kotlin.jvm.internal.o.g(positionList, "positionList");
        ArrayList<j5> arrayList = new ArrayList();
        a aVar = this.f121523c;
        int i16 = 0;
        for (Object obj : aVar.c()) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            j5 j5Var = (j5) obj;
            if (positionList.contains(Integer.valueOf(i16))) {
                arrayList.add(j5Var);
            }
            i16 = i17;
        }
        Collections.reverse(arrayList);
        for (j5 j5Var2 : arrayList) {
            int iIndexOf = aVar.c().indexOf(j5Var2);
            aVar.c().remove(j5Var2);
            c2 adapter = d().getAdapter();
            if (adapter != null) {
                adapter.notifyItemRemoved(iIndexOf);
            }
            c2 adapter2 = d().getAdapter();
            if (adapter2 != null) {
                adapter2.notifyItemRangeChanged(iIndexOf, aVar.c().size() - iIndexOf);
            }
        }
        FinderGlobalFavLoaderMoreFooter finderGlobalFavLoaderMoreFooter = this.f121534n;
        if (finderGlobalFavLoaderMoreFooter != null) {
            finderGlobalFavLoaderMoreFooter.k();
        }
    }

    public final void j() {
        FrameLayout frameLayout = this.f121528h;
        if (frameLayout == null) {
            kotlin.jvm.internal.o.o("loadingLayout");
            throw null;
        }
        frameLayout.setVisibility(0);
        View view = this.f121529i;
        if (view == null) {
            kotlin.jvm.internal.o.o("loadingView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/fav/FinderGlobalFavViewCallback", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/ui/fav/FinderGlobalFavViewCallback", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f121530j;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("nothingView");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/ui/fav/FinderGlobalFavViewCallback", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/ui/fav/FinderGlobalFavViewCallback", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.f121531k;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("retryView");
            throw null;
        }
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/ui/fav/FinderGlobalFavViewCallback", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/ui/fav/FinderGlobalFavViewCallback", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void k() {
        FrameLayout frameLayout = this.f121528h;
        if (frameLayout == null) {
            kotlin.jvm.internal.o.o("loadingLayout");
            throw null;
        }
        frameLayout.setVisibility(0);
        View view = this.f121529i;
        if (view == null) {
            kotlin.jvm.internal.o.o("loadingView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/fav/FinderGlobalFavViewCallback", "showNothingTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/ui/fav/FinderGlobalFavViewCallback", "showNothingTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f121530j;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("nothingView");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/ui/fav/FinderGlobalFavViewCallback", "showNothingTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/ui/fav/FinderGlobalFavViewCallback", "showNothingTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.f121531k;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("retryView");
            throw null;
        }
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/ui/fav/FinderGlobalFavViewCallback", "showNothingTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/ui/fav/FinderGlobalFavViewCallback", "showNothingTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
