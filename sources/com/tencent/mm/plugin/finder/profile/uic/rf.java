package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.FinderProfileShopLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher;
import com.tencent.mm.plugin.finder.profile.FinderProfileLayoutConfig$getItemConvertFactory$1;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import wq4.hj0;

/* loaded from: classes2.dex */
public final class rf extends d6 {

    /* renamed from: i, reason: collision with root package name */
    public final String f117287i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f117288m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f117289n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f117290o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f117291p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f117292q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f117293r;

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f117294s;

    /* renamed from: t, reason: collision with root package name */
    public final oh5.g f117295t;

    /* renamed from: u, reason: collision with root package name */
    public final Set f117296u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rf(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f117287i = "Finder.FinderProfileShopUIC";
        this.f117288m = oh5.h.a(new ff(this));
        this.f117289n = oh5.h.a(new ef(this));
        this.f117290o = oh5.h.a(new qf(this));
        this.f117291p = oh5.h.a(new pf(this));
        this.f117292q = oh5.h.a(new of(this));
        this.f117293r = oh5.h.a(new df(this));
        this.f117294s = oh5.h.a(new gf(this));
        this.f117295t = oh5.h.a(new cf(this));
        this.f117296u = new LinkedHashSet();
    }

    public final FinderProfileShopLoader B3() {
        return (FinderProfileShopLoader) ((oh5.n) this.f117293r).getValue();
    }

    public final RecyclerView C3() {
        return (RecyclerView) ((oh5.n) this.f117292q).getValue();
    }

    public final RefreshLoadMoreLayout D3() {
        return (RefreshLoadMoreLayout) ((oh5.n) this.f117291p).getValue();
    }

    public final void E3(String str) {
        hj0 hj0Var = new hj0();
        hj0Var.set(0, Long.valueOf(getFromFeedId()));
        String strMd = ((fk2.f3) bv4.n0.c(fk2.f3.class)).Md(getFromFeedId(), getContextObj().getInteger(7));
        hj0Var.set(2, strMd);
        hj0Var.set(3, str);
        com.tencent.mm.sdk.platformtools.m2.j(this.f117287i, "reportExtStats json=" + str + ", sessionBuffer=" + strMd, null);
        rg0.j1.d().g(new g32.u4(getContextObj(), 18054, hj0Var, strMd));
    }

    @Override // com.tencent.mm.plugin.finder.profile.uic.d6
    public void doRefreshRequest() {
        d6.handleLoadState$default(this, FinderProfileFeedLoader.State.LOADING, null, 2, null);
        BaseFeedLoader.requestInit$default(B3(), false, 1, null);
        B3().requestRefresh();
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        n2 n2Var = (n2) zVar.a((AppCompatActivity) context).e(n2.class);
        if (n2Var != null) {
            n2Var.B3(5244, 5, 12);
        }
    }

    public final long getFromFeedId() {
        return ((Number) ((oh5.n) this.f117288m).getValue()).longValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.b6l;
    }

    @Override // com.tencent.mm.plugin.finder.profile.uic.d6, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((y32.c0) ((oh5.n) this.f117290o).getValue()).f429109c.setVisibility(8);
        Dispatcher.register$default(B3(), (s65.u) ((oh5.n) this.f117295t).getValue(), false, 2, null);
        D3().setEnableRefresh(false);
        D3().setSuperNestedScroll(true);
        D3().setActionCallback(new hf(this));
        RefreshLoadMoreLayout refreshLoadMoreLayoutD3 = D3();
        View viewInflate = com.tencent.mm.ui.ad.b(getActivity()).inflate(R.layout.bs5, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        refreshLoadMoreLayoutD3.setLoadMoreFooter(viewInflate);
        RecyclerView recyclerViewC3 = C3();
        oh5.g gVar = this.f117294s;
        recyclerViewC3.setLayoutManager(((com.tencent.mm.plugin.finder.profile.h) ((oh5.n) gVar).getValue()).d(getActivity()));
        C3().N(((com.tencent.mm.plugin.finder.profile.h) ((oh5.n) gVar).getValue()).c());
        RecyclerView recyclerViewC32 = C3();
        com.tencent.mm.plugin.finder.profile.h hVar = (com.tencent.mm.plugin.finder.profile.h) ((oh5.n) gVar).getValue();
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        recyclerViewC32.setRecycledViewPool(hVar.e((MMActivity) activity));
        RecyclerView recyclerViewC33 = C3();
        com.tencent.mm.plugin.finder.profile.h hVar2 = (com.tencent.mm.plugin.finder.profile.h) ((oh5.n) gVar).getValue();
        hVar2.getClass();
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new FinderProfileLayoutConfig$getItemConvertFactory$1(hVar2, null), B3().getDataListJustForAdapter(), false);
        wxRecyclerAdapter.f20416o = new kf(this);
        recyclerViewC33.setAdapter(wxRecyclerAdapter);
        s65.a1.g(C3(), new lf(this));
        B3().f101741h = new mf(this);
        B3().setRefreshEndCallback(new nf(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        B3().unregister((s65.u) ((oh5.n) this.f117295t).getValue());
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleFocused() {
        super.onUserVisibleFocused();
        this.f117296u.clear();
        if (getFromFeedId() == 0) {
            return;
        }
        HashMap map = new HashMap();
        map.put("feedActionType", 72);
        E3(j42.j.a(map));
    }
}
