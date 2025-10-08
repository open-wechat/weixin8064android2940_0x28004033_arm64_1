package com.tencent.mm.plugin.finder.highlight;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.k2;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.convert.l2;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.oj;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes9.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f105596d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLiveHighlightDrawer f105597e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FrameLayout.LayoutParams f105598f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g f105599g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f105600h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.a f105601i;

    public h(View view, FinderLiveHighlightDrawer finderLiveHighlightDrawer, FrameLayout.LayoutParams layoutParams, g gVar, Context context, di5.a aVar) {
        this.f105596d = view;
        this.f105597e = finderLiveHighlightDrawer;
        this.f105598f = layoutParams;
        this.f105599g = gVar;
        this.f105600h = context;
        this.f105601i = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        FrameLayout frameLayout = (FrameLayout) this.f105596d;
        FinderLiveHighlightDrawer finderLiveHighlightDrawer = this.f105597e;
        frameLayout.addView(finderLiveHighlightDrawer, this.f105598f);
        FrameLayout headerLayout = finderLiveHighlightDrawer.getHeaderLayout();
        j jVar = (j) this.f105599g;
        jVar.getClass();
        Context context = this.f105600h;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(headerLayout, "headerLayout");
        View viewInflate = ad.b(context).inflate(R.layout.e3h, headerLayout);
        View viewFindViewById = viewInflate.findViewById(R.id.f41709t91);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        jVar.f105605f = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.f41708t90);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        jVar.f105606g = viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.t8y);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        jVar.f105608i = viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.t8z);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        jVar.f105607h = viewFindViewById4;
        TextView textView = jVar.f105605f;
        if (textView == null) {
            kotlin.jvm.internal.o.o("headerTitleTv");
            throw null;
        }
        oj.o0(textView.getPaint(), 0.8f);
        String string = context.getResources().getString(R.string.ngf);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        TextView textView2 = jVar.f105605f;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("headerTitleTv");
            throw null;
        }
        textView2.setText(string);
        RefreshLoadMoreLayout rlLayout = finderLiveHighlightDrawer.getCenterLayout();
        jVar.getClass();
        kotlin.jvm.internal.o.g(rlLayout, "rlLayout");
        jVar.f105609m = rlLayout;
        rlLayout.setLimitTopRequest(((int) context.getResources().getDimension(R.dimen.f37309zi)) - ((int) context.getResources().getDimension(R.dimen.f36474bu)));
        rlLayout.setDamping(1.85f);
        RecyclerView recyclerView = rlLayout.getRecyclerView();
        recyclerView.setHasFixedSize(true);
        recyclerView.setItemViewCacheSize(4);
        k2 itemAnimator = recyclerView.getItemAnimator();
        if (itemAnimator != null) {
            itemAnimator.f7812f = 0L;
        }
        recyclerView.setLayoutManager(new FinderLinearLayoutManager(context));
        final n nVar = jVar.f105603d;
        nVar.getClass();
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.highlight.FinderLiveHighlightDrawerPresenter$getAdapter$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                if (type == d.class.getName().hashCode()) {
                    return new f(new l(nVar));
                }
                j42.k.a("Finder.FinderLiveHighlightDrawerPresenter", type);
                return new l2();
            }
        }, nVar.f105616c, true);
        nVar.f105618e = wxRecyclerAdapter;
        wxRecyclerAdapter.E = new m(nVar);
        recyclerView.setAdapter(wxRecyclerAdapter);
        rlLayout.setEnableLoadMore(false);
        rlLayout.setEnableRefresh(false);
        i iVar = new i(jVar);
        jVar.f105610n = iVar;
        recyclerView.f(iVar);
        FrameLayout footerLayout = finderLiveHighlightDrawer.getFooterLayout();
        jVar.getClass();
        kotlin.jvm.internal.o.g(footerLayout, "footerLayout");
        RefreshLoadMoreLayout refreshLoadMoreLayoutG = jVar.g();
        View viewInflate2 = ad.b(context).inflate(R.layout.bs5, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate2, "inflate(...)");
        refreshLoadMoreLayoutG.setLoadMoreFooter(viewInflate2);
        jVar.g().H(null);
        di5.a aVar = this.f105601i;
        if (aVar != null) {
            aVar.invoke();
        }
        m2.j("Finder.FinderLiveHighlightDrawer", "attach to window finished", null);
    }
}
