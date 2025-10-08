package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.FinderFeedShareRelativeListLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class pn extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public long f127427d;

    /* renamed from: e, reason: collision with root package name */
    public int f127428e;

    /* renamed from: f, reason: collision with root package name */
    public String f127429f;

    /* renamed from: g, reason: collision with root package name */
    public String f127430g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.feed.cc f127431h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.feed.dc f127432i;

    /* renamed from: m, reason: collision with root package name */
    public FinderFeedShareRelativeListLoader f127433m;

    /* renamed from: n, reason: collision with root package name */
    public sf2.r1 f127434n;

    /* renamed from: o, reason: collision with root package name */
    public final int f127435o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f127436p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f127437q;

    /* renamed from: r, reason: collision with root package name */
    public WxRecyclerAdapter f127438r;

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f127439s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pn(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f127428e = 1;
        this.f127429f = "";
        this.f127430g = "";
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        this.f127435o = jzVar != null ? jzVar.f126830m : 0;
        this.f127436p = oh5.h.a(new cn(this));
        this.f127437q = oh5.h.a(new nn(this));
        this.f127439s = oh5.h.a(new vm(this));
    }

    public static final void B3(pn pnVar, boolean z16) {
        pnVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("FinderHorizontalVideoNewFormUIC", "showRetryTips ifShow:" + z16, null);
        View viewFindViewById = pnVar.getContext().findViewById(R.id.m2d);
        if (viewFindViewById != null) {
            if (!z16) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalVideoNewFormUIC", "showRetryTips", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalVideoNewFormUIC", "showRetryTips", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalVideoNewFormUIC", "showRetryTips", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalVideoNewFormUIC", "showRetryTips", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setOnClickListener(new on(pnVar, viewFindViewById));
        }
    }

    public final void C3(BaseFinderFeed feed) {
        androidx.recyclerview.widget.c2 adapter;
        AbstractCollection dataList;
        AbstractCollection dataList2;
        kotlin.jvm.internal.o.g(feed, "feed");
        com.tencent.mm.plugin.finder.feed.cc ccVar = this.f127431h;
        if (ccVar == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        BaseFeedLoader baseFeedLoader = ccVar.f101244s;
        if (baseFeedLoader != null && (dataList2 = baseFeedLoader.getDataList()) != null) {
            dataList2.clear();
        }
        com.tencent.mm.plugin.finder.feed.cc ccVar2 = this.f127431h;
        if (ccVar2 == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        BaseFeedLoader baseFeedLoader2 = ccVar2.f101244s;
        if (baseFeedLoader2 != null && (dataList = baseFeedLoader2.getDataList()) != null) {
            dataList.add(feed);
        }
        com.tencent.mm.plugin.finder.feed.dc dcVar = this.f127432i;
        if (dcVar == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        RecyclerView recyclerView = dcVar.getRecyclerView();
        if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
            adapter.notifyDataSetChanged();
        }
        this.f127427d = feed.getItemId();
        F3().f101566d = feed.getFeedObject().getId();
        F3().d(feed.getFeedObject().getObjectNonceId());
        F3().getDataListJustForAdapter().clear();
        androidx.recyclerview.widget.c2 adapter2 = G3().getRecyclerView().getAdapter();
        if (adapter2 != null) {
            adapter2.notifyDataSetChanged();
        }
        F3().requestRefresh();
        J3(true);
    }

    public final View D3() {
        return (View) ((oh5.n) this.f127436p).getValue();
    }

    public final c75.s0 E3() {
        com.tencent.mm.plugin.finder.feed.dc dcVar = this.f127432i;
        if (dcVar == null) {
            return null;
        }
        if (dcVar == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        RecyclerView recyclerView = dcVar.getRecyclerView();
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        FinderLinearLayoutManager finderLinearLayoutManager = layoutManager instanceof FinderLinearLayoutManager ? (FinderLinearLayoutManager) layoutManager : null;
        if (finderLinearLayoutManager == null) {
            return null;
        }
        int iW = finderLinearLayoutManager.w();
        com.tencent.mm.sdk.platformtools.m2.j("FinderHorizontalVideoNewFormUIC", "getCurrentVideoHolder: pos=" + iW, null);
        androidx.recyclerview.widget.h3 h3VarO0 = recyclerView.o0(iW);
        if (h3VarO0 instanceof c75.s0) {
            return (c75.s0) h3VarO0;
        }
        return null;
    }

    public final FinderFeedShareRelativeListLoader F3() {
        FinderFeedShareRelativeListLoader finderFeedShareRelativeListLoader = this.f127433m;
        if (finderFeedShareRelativeListLoader != null) {
            return finderFeedShareRelativeListLoader;
        }
        kotlin.jvm.internal.o.o("recommendFeedLoader");
        throw null;
    }

    public final RefreshLoadMoreLayout G3() {
        Object value = ((oh5.n) this.f127437q).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (RefreshLoadMoreLayout) value;
    }

    public final void I3() {
        ln lnVar = new ln(this);
        mn mnVar = new mn(this);
        if (((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).da() && ((Number) com.tencent.mm.plugin.finder.storage.a20.f118939a.y().p()).intValue() == 1) {
            ah0.v.V(new in(mnVar, this));
            return;
        }
        long j16 = this.f127427d;
        String str = this.f127430g;
        int i16 = this.f127435o;
        String str2 = this.f127429f;
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        ma5.g gVarJ = new g32.w3(j16, str, i16, 2, "", true, null, null, 0L, null, false, false, str2, jzVar != null ? jzVar.J3() : null, 0, null, false, null, null, null, null, null, 0, 0, null, null, 67096512, null).j();
        Activity context2 = getContext();
        kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        gVarJ.m((MMActivity) context2);
        gVarJ.s(new kn(this, mnVar, lnVar));
    }

    public final void J3(boolean z16) {
        View viewFindViewById = getContext().findViewById(R.id.iql);
        if (viewFindViewById != null) {
            int i16 = z16 ? 0 : 8;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalVideoNewFormUIC", "setRelativeListProgressVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalVideoNewFormUIC", "setRelativeListProgressVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public final void K3(boolean z16) {
        View viewFindViewById = getContext().findViewById(R.id.mst);
        if (viewFindViewById == null) {
            return;
        }
        int i16 = z16 ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalVideoNewFormUIC", "showProgress", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalVideoNewFormUIC", "showProgress", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
