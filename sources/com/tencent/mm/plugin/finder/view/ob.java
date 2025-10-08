package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.h10;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class ob implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f124727d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FrameLayout.LayoutParams f124728e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Window f124729f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderLikeDrawer f124730g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f124731h;

    public ob(Context context, FrameLayout.LayoutParams layoutParams, Window window, FinderLikeDrawer finderLikeDrawer, kotlin.jvm.internal.h0 h0Var) {
        this.f124727d = context;
        this.f124728e = layoutParams;
        this.f124729f = window;
        this.f124730g = finderLikeDrawer;
        this.f124731h = h0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.f124727d;
        int iG = com.tencent.mm.ui.nk.g(context);
        FrameLayout.LayoutParams layoutParams = this.f124728e;
        layoutParams.bottomMargin = iG;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLikeDrawer", "[initView] bottomMargin= " + iG, null);
        View decorView = this.f124729f.getDecorView();
        kotlin.jvm.internal.o.e(decorView, "null cannot be cast to non-null type android.widget.FrameLayout");
        FinderLikeDrawer finderLikeDrawer = this.f124730g;
        ((FrameLayout) decorView).addView(finderLikeDrawer, layoutParams);
        kotlin.jvm.internal.h0 h0Var = this.f124731h;
        tn2.f fVar = (tn2.f) h0Var.f292782d;
        FrameLayout headerLayout = finderLikeDrawer.getHeaderLayout();
        fVar.getClass();
        kotlin.jvm.internal.o.g(headerLayout, "headerLayout");
        View viewInflate = com.tencent.mm.ui.ad.b(context).inflate(R.layout.bpv, fVar.k().getHeaderLayout());
        View viewFindViewById = viewInflate.findViewById(R.id.d4v);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        fVar.f365995e = (TextView) viewFindViewById;
        com.tencent.mm.ui.oj.o0(fVar.h().getPaint(), 0.8f);
        View viewFindViewById2 = viewInflate.findViewById(R.id.bzb);
        ViewGroup viewGroup = (ViewGroup) viewInflate.findViewById(R.id.byz);
        View viewFindViewById3 = viewInflate.findViewById(R.id.d4y);
        if (com.tencent.mm.ui.oj.C()) {
            viewFindViewById2.setBackgroundResource(R.drawable.f38608ad5);
        } else {
            viewFindViewById2.setBackgroundResource(R.drawable.ad6);
        }
        viewGroup.setOnClickListener(new tn2.d(fVar));
        fVar.f365994d.d(context, headerLayout);
        FinderLikeDrawer finderLikeDrawerK = fVar.k();
        kotlin.jvm.internal.o.d(viewFindViewById2);
        finderLikeDrawerK.k(viewFindViewById2);
        FinderLikeDrawer finderLikeDrawerK2 = fVar.k();
        kotlin.jvm.internal.o.d(viewFindViewById3);
        finderLikeDrawerK2.k(viewFindViewById3);
        tn2.f fVar2 = (tn2.f) h0Var.f292782d;
        RefreshLoadMoreLayout rlLayout = finderLikeDrawer.getCenterLayout();
        fVar2.getClass();
        kotlin.jvm.internal.o.g(rlLayout, "rlLayout");
        fVar2.f365996f = rlLayout;
        h10 h10Var = fVar2.f365994d;
        h10Var.g(rlLayout);
        View viewInflate2 = com.tencent.mm.ui.ad.b(context).inflate(R.layout.bs5, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate2, "inflate(...)");
        rlLayout.setLoadMoreFooter(viewInflate2);
        RecyclerView recyclerView = rlLayout.getRecyclerView();
        recyclerView.setHasFixedSize(true);
        androidx.recyclerview.widget.k2 itemAnimator = recyclerView.getItemAnimator();
        if (itemAnimator != null) {
            itemAnimator.f7812f = 0L;
        }
        recyclerView.setLayoutManager(h10Var.h(context));
        recyclerView.N(h10Var.b(context));
        recyclerView.setAdapter(h10Var.a(context));
        tn2.f fVar3 = (tn2.f) h0Var.f292782d;
        FrameLayout loadingLayout = finderLikeDrawer.getLoadingLayout();
        fVar3.getClass();
        kotlin.jvm.internal.o.g(loadingLayout, "loadingLayout");
        fVar3.f365998h = loadingLayout;
        View viewInflate3 = LayoutInflater.from(context).inflate(R.layout.ahv, (ViewGroup) loadingLayout, true);
        View viewFindViewById4 = viewInflate3.findViewById(R.id.i1w);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        fVar3.f365999i = viewFindViewById4;
        View viewFindViewById5 = viewInflate3.findViewById(R.id.kc7);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        fVar3.f366000m = (TextView) viewFindViewById5;
        fVar3.l().setText(context.getString(R.string.d1n));
        View viewFindViewById6 = viewInflate3.findViewById(R.id.m2e);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        fVar3.f366001n = viewFindViewById6;
        View view = fVar3.f365999i;
        if (view == null) {
            kotlin.jvm.internal.o.o("loadingView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/builder/FinderLikeDrawerBuilder", "onBuildLoading", "(Landroid/content/Context;Landroid/widget/FrameLayout;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/view/builder/FinderLikeDrawerBuilder", "onBuildLoading", "(Landroid/content/Context;Landroid/widget/FrameLayout;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        fVar3.l().setVisibility(8);
        View viewN = fVar3.n();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewN, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/builder/FinderLikeDrawerBuilder", "onBuildLoading", "(Landroid/content/Context;Landroid/widget/FrameLayout;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewN, "com/tencent/mm/plugin/finder/view/builder/FinderLikeDrawerBuilder", "onBuildLoading", "(Landroid/content/Context;Landroid/widget/FrameLayout;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
