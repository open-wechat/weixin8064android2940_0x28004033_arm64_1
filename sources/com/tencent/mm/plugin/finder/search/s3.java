package com.tencent.mm.plugin.finder.search;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.plugin.finder.view.manager.FinderStaggeredGridLayoutManager;
import com.tencent.mm.plugin.finder.view.refreshloader.FinderLoaderMoreFooter;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class s3 implements k3 {

    /* renamed from: d, reason: collision with root package name */
    public final MMActivity f118406d;

    /* renamed from: e, reason: collision with root package name */
    public final j3 f118407e;

    /* renamed from: f, reason: collision with root package name */
    public final int f118408f;

    /* renamed from: g, reason: collision with root package name */
    public final String f118409g;

    /* renamed from: h, reason: collision with root package name */
    public final FinderRefreshLayout f118410h;

    /* renamed from: i, reason: collision with root package name */
    public final FinderRefreshLayout f118411i;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f118412m;

    /* renamed from: n, reason: collision with root package name */
    public final View f118413n;

    /* renamed from: o, reason: collision with root package name */
    public final View f118414o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f118415p;

    /* renamed from: q, reason: collision with root package name */
    public final View f118416q;

    /* renamed from: r, reason: collision with root package name */
    public final RecyclerView f118417r;

    /* renamed from: s, reason: collision with root package name */
    public final RecyclerView f118418s;

    public s3(MMActivity context, j3 presenter, int i16) throws Resources.NotFoundException {
        float dimension;
        jz jzVar;
        h42.n nVarM3;
        jz jzVar2;
        h42.n nVarM32;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(presenter, "presenter");
        this.f118406d = context;
        this.f118407e = presenter;
        this.f118408f = i16;
        this.f118409g = "Finder.FinderMixSearchViewCallback";
        FinderRefreshLayout finderRefreshLayout = (FinderRefreshLayout) context.findViewById(R.id.m6e);
        this.f118410h = finderRefreshLayout;
        FinderRefreshLayout finderRefreshLayout2 = (FinderRefreshLayout) context.findViewById(R.id.m6f);
        this.f118411i = finderRefreshLayout2;
        this.f118412m = (TextView) context.findViewById(R.id.kcj);
        this.f118413n = context.findViewById(R.id.im7);
        this.f118414o = context.findViewById(R.id.eg9);
        this.f118415p = oh5.h.a(new q3(this));
        this.f118416q = context.findViewById(R.id.j8y);
        RecyclerView recyclerView = finderRefreshLayout.getRecyclerView();
        this.f118417r = recyclerView;
        RecyclerView recyclerView2 = finderRefreshLayout2.getRecyclerView();
        this.f118418s = recyclerView2;
        if (e()) {
            View viewFindViewById = context.findViewById(R.id.j8y);
            kotlin.jvm.internal.o.e(viewFindViewById, "null cannot be cast to non-null type android.view.View");
            finderRefreshLayout.setBackgroundColor(context.getResources().getColor(R.color.f35353u));
            finderRefreshLayout2.setBackgroundColor(context.getResources().getColor(R.color.f35353u));
            viewFindViewById.setBackgroundColor(context.getResources().getColor(R.color.f35353u));
        }
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new FinderStaggeredGridLayoutManager(2, 1));
        }
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new FinderStaggeredGridLayoutManager(2, 1));
        }
        o3 o3Var = new o3(this, e());
        if (recyclerView != null) {
            recyclerView.setAdapter(o3Var);
        }
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(o3Var);
        }
        if (e()) {
            Resources resources = context.getResources();
            kotlin.jvm.internal.o.d(resources);
            dimension = resources.getDimension(R.dimen.f36490c9);
        } else {
            Resources resources2 = context.getResources();
            kotlin.jvm.internal.o.d(resources2);
            dimension = resources2.getDimension(R.dimen.f36462bl);
        }
        p3 p3Var = new p3(this, (int) dimension);
        if (recyclerView != null) {
            recyclerView.N(p3Var);
        }
        if (recyclerView2 != null) {
            recyclerView2.N(p3Var);
        }
        FinderLoaderMoreFooter finderLoaderMoreFooter = new FinderLoaderMoreFooter(context, null);
        boolean zE = e();
        int i17 = R.layout.bsc;
        finderLoaderMoreFooter.j(zE ? R.layout.bsc : R.layout.bs5);
        finderRefreshLayout.D(finderLoaderMoreFooter);
        FinderLoaderMoreFooter finderLoaderMoreFooter2 = new FinderLoaderMoreFooter(context, null);
        finderLoaderMoreFooter2.j(e() ? i17 : R.layout.bs5);
        finderRefreshLayout2.D(finderLoaderMoreFooter2);
        r3 r3Var = new r3(this);
        finderRefreshLayout.setOnSimpleAction(r3Var);
        finderRefreshLayout2.setOnSimpleAction(r3Var);
        if (recyclerView != null && (jzVar2 = (jz) d05.z.f207384a.a(context).a(jz.class)) != null && (nVarM32 = jzVar2.M3(-1)) != null) {
            nVarM32.d(recyclerView);
        }
        if (recyclerView2 == null || (jzVar = (jz) d05.z.f207384a.a(context).a(jz.class)) == null || (nVarM3 = jzVar.M3(-1)) == null) {
            return;
        }
        nVarM3.d(recyclerView2);
    }

    public static final int a(s3 s3Var) {
        FinderMixSearchPresenter finderMixSearchPresenter = (FinderMixSearchPresenter) s3Var.f118407e;
        int size = finderMixSearchPresenter.f118132m.size();
        boolean zE = finderMixSearchPresenter.e();
        if (size > 3 && zE) {
            return 4;
        }
        if (size > 0) {
            return size + 1;
        }
        return 0;
    }

    public final boolean e() {
        return this.f118408f == 13;
    }

    public final void f() {
        View view = this.f118414o;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/search/FinderMixSearchViewCallback", "showSearchResult", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/search/FinderMixSearchViewCallback", "showSearchResult", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f118416q;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/search/FinderMixSearchViewCallback", "showSearchResult", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/search/FinderMixSearchViewCallback", "showSearchResult", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // gj2.c
    public MMFragmentActivity getActivity() {
        return this.f118406d;
    }
}
