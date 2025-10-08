package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.convert.yr;
import com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.FinderProfilePaidCollectionLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes2.dex */
public final class fc extends d6 {

    /* renamed from: i, reason: collision with root package name */
    public final String f116763i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f116764m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f116765n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f116766o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f116767p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f116768q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fc(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f116763i = "Finder.FinderProfilePaidCollectionUIC";
        this.f116764m = oh5.h.a(new ec(this));
        this.f116765n = oh5.h.a(new dc(this));
        this.f116766o = oh5.h.a(new cc(this));
        this.f116767p = oh5.h.a(new xb(this));
        this.f116768q = oh5.h.a(new wb(this));
    }

    public final FinderProfilePaidCollectionLoader B3() {
        return (FinderProfilePaidCollectionLoader) ((oh5.n) this.f116767p).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.di6;
    }

    public final FinderRefreshLayout getRlLayout() {
        return (FinderRefreshLayout) ((oh5.n) this.f116765n).getValue();
    }

    @Override // com.tencent.mm.plugin.finder.profile.uic.d6, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        String str;
        String str2;
        super.onCreate(bundle);
        ((y32.b0) ((oh5.n) this.f116764m).getValue()).f429103c.setVisibility(8);
        Dispatcher.register$default(B3(), (com.tencent.mm.plugin.finder.view.ph) ((oh5.n) this.f116768q).getValue(), false, 2, null);
        getRlLayout().setOnSimpleAction(new yb(this));
        oh5.g gVar = this.f116766o;
        ((RecyclerView) ((oh5.n) gVar).getValue()).setLayoutManager(new FinderLinearLayoutManager(getActivity()));
        ((RecyclerView) ((oh5.n) gVar).getValue()).N(new com.tencent.mm.plugin.finder.member.preview.a(getContext(), -1, 0, true));
        RecyclerView recyclerView = (RecyclerView) ((oh5.n) gVar).getValue();
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.profile.uic.FinderProfilePaidCollectionUIC$onCreate$2
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                if (type == qi2.m.class.hashCode()) {
                    return new yr(false, null, 2, 0 == true ? 1 : 0);
                }
                j42.k.a(d05.o.TAG, type);
                return new com.tencent.mm.plugin.finder.convert.l2();
            }
        }, B3().getDataListJustForAdapter(), false);
        wxRecyclerAdapter.f20416o = new zb(this);
        recyclerView.setAdapter(wxRecyclerAdapter);
        B3().f101723e = new ac(this);
        B3().setRefreshEndCallback(new bc(this));
        BaseFeedLoader.requestInit$default(B3(), false, 1, null);
        B3().requestRefresh();
        d6.handleLoadState$default(this, FinderProfileFeedLoader.State.LOADING, null, 2, null);
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(getRlLayout(), "paid_collection_tab_module");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(getRlLayout(), 40, 25496);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        FinderRefreshLayout rlLayout = getRlLayout();
        oh5.l[] lVarArr = new oh5.l[4];
        String str3 = "";
        if (jzVar == null || (str = jzVar.f126836q) == null) {
            str = "";
        }
        lVarArr[0] = new oh5.l("finder_tab_context_id", str);
        if (jzVar != null && (str2 = jzVar.f126832o) != null) {
            str3 = str2;
        }
        lVarArr[1] = new oh5.l("finder_context_id", str3);
        lVarArr[2] = new oh5.l("comment_scene", Integer.valueOf(jzVar != null ? jzVar.f126830m : 0));
        lVarArr[3] = new oh5.l("author_finder_username", getUsername());
        ((kq1.a) vVar).Xd(rlLayout, ph5.c1.j(lVarArr));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        B3().unregister((com.tencent.mm.plugin.finder.view.ph) ((oh5.n) this.f116768q).getValue());
    }
}
