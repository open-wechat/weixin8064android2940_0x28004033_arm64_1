package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.magicbrush.plugin.emoji.ui.MEHolderView;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class q8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f124826d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FrameLayout.LayoutParams f124827e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Window f124828f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderFavDrawer f124829g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f124830h;

    public q8(Context context, FrameLayout.LayoutParams layoutParams, Window window, FinderFavDrawer finderFavDrawer, kotlin.jvm.internal.h0 h0Var) {
        this.f124826d = context;
        this.f124827e = layoutParams;
        this.f124828f = window;
        this.f124829g = finderFavDrawer;
        this.f124830h = h0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.f124826d;
        int iG = com.tencent.mm.ui.nk.g(context);
        FrameLayout.LayoutParams layoutParams = this.f124827e;
        layoutParams.bottomMargin = iG;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFavDrawer", "[initView] bottomMargin= " + iG, null);
        Window window = this.f124828f;
        View decorView = window.getDecorView();
        kotlin.jvm.internal.o.e(decorView, "null cannot be cast to non-null type android.widget.FrameLayout");
        FinderFavDrawer finderFavDrawer = this.f124829g;
        ((FrameLayout) decorView).addView(finderFavDrawer, layoutParams);
        View decorView2 = window.getDecorView();
        kotlin.jvm.internal.o.e(decorView2, "null cannot be cast to non-null type android.widget.FrameLayout");
        MEHolderView mEHolderView = new MEHolderView(context, null);
        mEHolderView.setId(R.id.qyf);
        ((FrameLayout) decorView2).addView(mEHolderView, layoutParams);
        kotlin.jvm.internal.h0 h0Var = this.f124830h;
        tn2.c cVar = (tn2.c) h0Var.f292782d;
        FrameLayout headerLayout = finderFavDrawer.getHeaderLayout();
        cVar.getClass();
        kotlin.jvm.internal.o.g(headerLayout, "headerLayout");
        View viewInflate = com.tencent.mm.ui.ad.b(context).inflate(R.layout.bpv, cVar.h().getHeaderLayout());
        View viewFindViewById = viewInflate.findViewById(R.id.d4v);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        cVar.f365983e = textView;
        com.tencent.mm.ui.oj.o0(textView.getPaint(), 0.8f);
        View viewFindViewById2 = viewInflate.findViewById(R.id.d4r);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        cVar.f365984f = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.bzb);
        ViewGroup viewGroup = (ViewGroup) viewInflate.findViewById(R.id.byz);
        View viewFindViewById4 = viewInflate.findViewById(R.id.d4y);
        if (com.tencent.mm.ui.oj.C()) {
            viewFindViewById3.setBackgroundResource(R.drawable.f38608ad5);
        } else {
            viewFindViewById3.setBackgroundResource(R.drawable.ad6);
        }
        viewGroup.setOnClickListener(new tn2.a(cVar));
        ((com.tencent.mm.plugin.finder.feed.e8) cVar.f365982d).getClass();
        FinderFavDrawer finderFavDrawerH = cVar.h();
        kotlin.jvm.internal.o.d(viewFindViewById3);
        finderFavDrawerH.k(viewFindViewById3);
        FinderFavDrawer finderFavDrawerH2 = cVar.h();
        kotlin.jvm.internal.o.d(viewFindViewById4);
        finderFavDrawerH2.k(viewFindViewById4);
        tn2.c cVar2 = (tn2.c) h0Var.f292782d;
        RefreshLoadMoreLayout rlLayout = finderFavDrawer.getCenterLayout();
        cVar2.getClass();
        kotlin.jvm.internal.o.g(rlLayout, "rlLayout");
        cVar2.f365985g = rlLayout;
        com.tencent.mm.plugin.finder.feed.e8 e8Var = (com.tencent.mm.plugin.finder.feed.e8) cVar2.f365982d;
        e8Var.getClass();
        View viewInflate2 = com.tencent.mm.ui.ad.b(context).inflate(R.layout.bs5, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate2, "inflate(...)");
        rlLayout.setLoadMoreFooter(viewInflate2);
        RecyclerView recyclerView = rlLayout.getRecyclerView();
        recyclerView.setHasFixedSize(true);
        androidx.recyclerview.widget.k2 itemAnimator = recyclerView.getItemAnimator();
        if (itemAnimator != null) {
            itemAnimator.f7812f = 0L;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 1, false));
        recyclerView.N(new com.tencent.mm.plugin.finder.feed.o7());
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.feed.FinderFavListDrawerPresenter$getItemConvertFactory$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                return new com.tencent.mm.plugin.finder.convert.p7();
            }
        }, e8Var.f100778p, true);
        wxRecyclerAdapter.setHasStableIds(false);
        wxRecyclerAdapter.f20416o = e8Var;
        wxRecyclerAdapter.f20415n = e8Var;
        recyclerView.setAdapter(wxRecyclerAdapter);
        tn2.c cVar3 = (tn2.c) h0Var.f292782d;
        FrameLayout loadingLayout = finderFavDrawer.getLoadingLayout();
        cVar3.getClass();
        kotlin.jvm.internal.o.g(loadingLayout, "loadingLayout");
        cVar3.f365987i = loadingLayout;
        View viewInflate3 = LayoutInflater.from(context).inflate(R.layout.ahv, (ViewGroup) loadingLayout, true);
        View viewFindViewById5 = viewInflate3.findViewById(R.id.i1w);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        cVar3.f365988m = viewFindViewById5;
        View viewFindViewById6 = viewInflate3.findViewById(R.id.kc7);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        cVar3.f365989n = (TextView) viewFindViewById6;
        cVar3.k().setText(context.getString(R.string.cuv));
        View viewFindViewById7 = viewInflate3.findViewById(R.id.m2e);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        cVar3.f365990o = viewFindViewById7;
        View view = cVar3.f365988m;
        if (view == null) {
            kotlin.jvm.internal.o.o("loadingView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/builder/FinderFavDrawerBuilder", "onBuildLoading", "(Landroid/content/Context;Landroid/widget/FrameLayout;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/view/builder/FinderFavDrawerBuilder", "onBuildLoading", "(Landroid/content/Context;Landroid/widget/FrameLayout;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        cVar3.k().setVisibility(8);
        View viewL = cVar3.l();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewL, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/builder/FinderFavDrawerBuilder", "onBuildLoading", "(Landroid/content/Context;Landroid/widget/FrameLayout;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewL.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewL, "com/tencent/mm/plugin/finder/view/builder/FinderFavDrawerBuilder", "onBuildLoading", "(Landroid/content/Context;Landroid/widget/FrameLayout;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
