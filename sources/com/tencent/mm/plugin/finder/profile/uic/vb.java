package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.convert.vr;
import com.tencent.mm.plugin.finder.feed.model.FinderProfileNativeDramaLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher;
import com.tencent.mm.plugin.finder.storage.wc0;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.plugin.finder.view.manager.FinderStaggeredGridLayoutManager;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes2.dex */
public final class vb extends d6 {

    /* renamed from: i, reason: collision with root package name */
    public final String f117413i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f117414m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f117415n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f117416o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f117417p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f117418q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vb(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f117413i = "Finder.FinderProfileNativeDramaUIC";
        this.f117414m = oh5.h.a(new ub(this));
        this.f117415n = oh5.h.a(new tb(this));
        this.f117416o = oh5.h.a(new sb(this));
        this.f117417p = oh5.h.a(new nb(this));
        this.f117418q = oh5.h.a(new mb(this));
    }

    public final FinderProfileNativeDramaLoader B3() {
        return (FinderProfileNativeDramaLoader) ((oh5.n) this.f117417p).getValue();
    }

    public final y32.b0 C3() {
        return (y32.b0) ((oh5.n) this.f117414m).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.di6;
    }

    public final FinderRefreshLayout getRlLayout() {
        return (FinderRefreshLayout) ((oh5.n) this.f117415n).getValue();
    }

    @Override // com.tencent.mm.plugin.finder.profile.uic.d6, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (com.tencent.mm.ui.oj.C()) {
            C3().f429102b.setBackgroundResource(R.drawable.d0s);
        } else {
            C3().f429102b.setBackgroundResource(R.drawable.abi);
        }
        C3().f429103c.setVisibility(8);
        Dispatcher.register$default(B3(), (com.tencent.mm.plugin.finder.view.ph) ((oh5.n) this.f117418q).getValue(), false, 2, null);
        getRlLayout().setOnSimpleAction(new ob(this));
        new ql2.b().f338000a = false;
        oh5.g gVar = this.f117416o;
        RecyclerView recyclerView = (RecyclerView) ((oh5.n) gVar).getValue();
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        FinderStaggeredGridLayoutManager finderStaggeredGridLayoutManager = new FinderStaggeredGridLayoutManager(2, 1);
        finderStaggeredGridLayoutManager.setItemPrefetchEnabled(true);
        recyclerView.setLayoutManager(finderStaggeredGridLayoutManager);
        ((RecyclerView) ((oh5.n) gVar).getValue()).N(new wc0());
        RecyclerView recyclerView2 = (RecyclerView) ((oh5.n) gVar).getValue();
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.profile.uic.FinderProfileNativeDramaUIC$onCreate$2
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                if (type == c42.a.class.hashCode()) {
                    return new vr();
                }
                j42.k.a(d05.o.TAG, type);
                return new com.tencent.mm.plugin.finder.convert.l2();
            }
        }, B3().getDataListJustForAdapter(), false);
        wxRecyclerAdapter.f20416o = new pb(this);
        recyclerView2.setAdapter(wxRecyclerAdapter);
        B3().f101719e = new qb(this);
        B3().setRefreshEndCallback(new rb(this));
        BaseFeedLoader.requestInit$default(B3(), false, 1, null);
        B3().requestRefresh();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        B3().unregister((com.tencent.mm.plugin.finder.view.ph) ((oh5.n) this.f117418q).getValue());
    }
}
