package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FeedStickyEvent;
import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher;
import com.tencent.mm.plugin.finder.live.loader.FinderProfileLiveUserPageLoader;
import com.tencent.mm.plugin.finder.profile.FinderProfileLayoutConfig$getItemConvertFactory$1;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.plugin.finder.view.refresh.FinderProfileLoaderMoreFooter;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes2.dex */
public final class FinderProfileReplayLiveUIC extends d6 {

    /* renamed from: i, reason: collision with root package name */
    public final String f116529i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f116530m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f116531n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f116532o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f116533p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f116534q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f116535r;

    /* renamed from: s, reason: collision with root package name */
    public int f116536s;

    /* renamed from: t, reason: collision with root package name */
    public final FinderProfileReplayLiveUIC$feedChangeListener$1 f116537t;

    /* renamed from: u, reason: collision with root package name */
    public final FinderProfileReplayLiveUIC$feedStickyListener$1 f116538u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.tencent.mm.plugin.finder.profile.uic.FinderProfileReplayLiveUIC$feedChangeListener$1] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.tencent.mm.plugin.finder.profile.uic.FinderProfileReplayLiveUIC$feedStickyListener$1] */
    public FinderProfileReplayLiveUIC(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f116529i = "FinderProfileReplayLiveUIC";
        this.f116530m = oh5.h.a(new se(this));
        this.f116531n = oh5.h.a(new re(this));
        this.f116532o = oh5.h.a(new qe(this));
        this.f116533p = oh5.h.a(new ge(this));
        this.f116534q = oh5.h.a(new je(this));
        this.f116535r = oh5.h.a(new ee(this));
        this.f116536s = 1;
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f116537t = new IListener<FeedUpdateEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.profile.uic.FinderProfileReplayLiveUIC$feedChangeListener$1
            {
                this.__eventId = 439877283;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedUpdateEvent event = (FeedUpdateEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                dl.ka kaVar = event.f51600g;
                int i16 = kaVar.f213390b;
                FinderProfileReplayLiveUIC finderProfileReplayLiveUIC = this.f116539d;
                if (i16 != 24) {
                    if (i16 != 27) {
                        return false;
                    }
                    finderProfileReplayLiveUIC.B3().requestRefresh();
                    return false;
                }
                long j16 = kaVar.f213389a;
                finderProfileReplayLiveUIC.C3().post(new fe(finderProfileReplayLiveUIC.B3().getDataListJustForAdapter(), finderProfileReplayLiveUIC, j16));
                return false;
            }
        };
        this.f116538u = new IListener<FeedStickyEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.profile.uic.FinderProfileReplayLiveUIC$feedStickyListener$1
            {
                this.__eventId = -1128941181;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedStickyEvent event = (FeedStickyEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                if (event.f51599g.f213265a != 1000) {
                    return false;
                }
                FinderProfileReplayLiveUIC finderProfileReplayLiveUIC = this.f116540d;
                finderProfileReplayLiveUIC.B3().getStore().f102649f.clear();
                finderProfileReplayLiveUIC.B3().requestRefresh();
                return false;
            }
        };
    }

    public final FinderProfileLiveUserPageLoader B3() {
        return (FinderProfileLiveUserPageLoader) ((oh5.n) this.f116533p).getValue();
    }

    public final RecyclerView C3() {
        return (RecyclerView) ((oh5.n) this.f116532o).getValue();
    }

    @Override // com.tencent.mm.plugin.finder.profile.uic.d6
    public void doRefreshRequest() {
        d6.handleLoadState$default(this, FinderProfileFeedLoader.State.LOADING, null, 2, null);
        B3().requestRefresh();
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        n2 n2Var = (n2) zVar.a((AppCompatActivity) context).e(n2.class);
        if (n2Var != null) {
            n2Var.B3(5870, 6, 4);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.b6m;
    }

    public final FinderRefreshLayout getRlLayout() {
        return (FinderRefreshLayout) ((oh5.n) this.f116531n).getValue();
    }

    @Override // com.tencent.mm.plugin.finder.profile.uic.d6, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        jz jzVar;
        h42.n nVarM3;
        super.onCreate(bundle);
        NestedScrollView nestedScrollView = ((y32.d0) ((oh5.n) this.f116530m).getValue()).f429121e;
        if (nestedScrollView != null) {
            nestedScrollView.setVisibility(8);
        }
        Dispatcher.register$default(B3(), (com.tencent.mm.plugin.finder.view.ph) ((oh5.n) this.f116535r).getValue(), false, 2, null);
        alive();
        alive();
        FinderProfileLoaderMoreFooter finderProfileLoaderMoreFooter = new FinderProfileLoaderMoreFooter(getActivity(), null);
        finderProfileLoaderMoreFooter.j(R.layout.bsd);
        getRlLayout().D(finderProfileLoaderMoreFooter);
        getRlLayout().setOnSimpleAction(new le(this));
        RecyclerView recyclerViewC3 = C3();
        oh5.g gVar = this.f116534q;
        recyclerViewC3.setLayoutManager(((com.tencent.mm.plugin.finder.profile.h) ((oh5.n) gVar).getValue()).d(getActivity()));
        C3().N(((com.tencent.mm.plugin.finder.profile.h) ((oh5.n) gVar).getValue()).c());
        RecyclerView recyclerViewC32 = C3();
        com.tencent.mm.plugin.finder.profile.h hVar = (com.tencent.mm.plugin.finder.profile.h) ((oh5.n) gVar).getValue();
        hVar.getClass();
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new FinderProfileLayoutConfig$getItemConvertFactory$1(hVar, null), B3().getDataListJustForAdapter(), false);
        wxRecyclerAdapter.f20416o = new me(this, wxRecyclerAdapter);
        recyclerViewC32.setAdapter(wxRecyclerAdapter);
        s65.a1.g(C3(), new ne());
        B3().f105816g = new oe(this);
        B3().f105817h = new pe(this);
        Fragment fragment = getFragment();
        if (fragment == null || (jzVar = (jz) d05.z.f207384a.b(fragment).e(jz.class)) == null || (nVarM3 = jzVar.M3(-1)) == null) {
            return;
        }
        nVarM3.d(C3());
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        dead();
        dead();
        B3().unregister((com.tencent.mm.plugin.finder.view.ph) ((oh5.n) this.f116535r).getValue());
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        if (isSelf() && isSelfFlag()) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f116529i, "#onResume anchor refresh", null);
            B3().requestRefresh();
        }
    }
}
