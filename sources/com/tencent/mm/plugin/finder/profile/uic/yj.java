package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.FinderProfileTingSongListLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.plugin.finder.view.manager.FinderStaggeredGridLayoutManager;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import wq4.al2;

/* loaded from: classes2.dex */
public final class yj extends d6 {

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f117530i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f117531m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f117532n;

    /* renamed from: o, reason: collision with root package name */
    public FinderProfileTingSongListLoader f117533o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f117534p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yj(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f117530i = oh5.h.a(new xj(this));
        this.f117531m = oh5.h.a(new wj(this));
        this.f117532n = oh5.h.a(new vj(this));
        this.f117534p = oh5.h.a(new qj(this));
    }

    public static final y32.t0 B3(yj yjVar) {
        return (y32.t0) ((oh5.n) yjVar.f117530i).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.b_j;
    }

    @Override // com.tencent.mm.plugin.finder.profile.uic.d6, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        String username;
        super.onCreate(bundle);
        TextView textView = (TextView) findViewById(R.id.dft);
        if (textView != null) {
            textView.setText(getString(R.string.f09));
        }
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        n2 n2Var = (n2) zVar.a((AppCompatActivity) context).e(n2.class);
        if (n2Var == null || (username = n2Var.getUsername()) == null) {
            username = "";
        }
        String str = username;
        int intExtra = getIntent().getIntExtra("key_enter_profile_type", 0);
        String strE = np2.c.e(getContext());
        Activity context2 = getContext();
        kotlin.jvm.internal.o.g(context2, "context");
        jz jzVar = context2 instanceof MMFragmentActivity ? (jz) zVar.a((AppCompatActivity) context2).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        Fragment fragment = getFragment();
        kotlin.jvm.internal.o.e(fragment, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.profile.uic.FinderProfileTingSongListFragment");
        FinderProfileTingSongListLoader finderProfileTingSongListLoader = new FinderProfileTingSongListLoader(3, 3, intExtra, str, strE, al2VarJ3, ((FinderProfileTingSongListFragment) fragment).f116565t);
        finderProfileTingSongListLoader.f101758o = new rj(this, finderProfileTingSongListLoader);
        this.f117533o = finderProfileTingSongListLoader;
        Dispatcher.register$default(finderProfileTingSongListLoader, (pj) ((oh5.n) this.f117534p).getValue(), false, 2, null);
        ((FinderRefreshLayout) ((oh5.n) this.f117531m).getValue()).setOnSimpleAction(new sj(this));
        oh5.g gVar = this.f117532n;
        WxRecyclerView wxRecyclerView = (WxRecyclerView) ((oh5.n) gVar).getValue();
        FinderStaggeredGridLayoutManager finderStaggeredGridLayoutManager = new FinderStaggeredGridLayoutManager(2, 1);
        finderStaggeredGridLayoutManager.setItemPrefetchEnabled(true);
        wxRecyclerView.setLayoutManager(finderStaggeredGridLayoutManager);
        ((WxRecyclerView) ((oh5.n) gVar).getValue()).N(new tj());
        final boolean z16 = isSelf() && isSelfFlag();
        WxRecyclerView wxRecyclerView2 = (WxRecyclerView) ((oh5.n) gVar).getValue();
        c75.s sVar = new c75.s() { // from class: com.tencent.mm.plugin.finder.convert.FinderProfileTingSongListPatchConvert$Companion$buildItemCoverts$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                if (type == nj2.e.class.hashCode()) {
                    return new ys(z16);
                }
                String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                com.tencent.mm.sdk.platformtools.m2.o("Finder.FinderProfileTingSongListPatchConvert", "type invalid", new Object[0]);
                return new l2();
            }
        };
        FinderProfileTingSongListLoader finderProfileTingSongListLoader2 = this.f117533o;
        if (finderProfileTingSongListLoader2 == null) {
            kotlin.jvm.internal.o.o("feedLoader");
            throw null;
        }
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(sVar, finderProfileTingSongListLoader2.getDataList(), false);
        wxRecyclerAdapter.f20416o = new uj();
        wxRecyclerView2.setAdapter(wxRecyclerAdapter);
        FinderProfileTingSongListLoader finderProfileTingSongListLoader3 = this.f117533o;
        if (finderProfileTingSongListLoader3 != null) {
            BaseFeedLoader.requestInit$default(finderProfileTingSongListLoader3, false, 1, null);
        } else {
            kotlin.jvm.internal.o.o("feedLoader");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        FinderProfileTingSongListLoader finderProfileTingSongListLoader = this.f117533o;
        if (finderProfileTingSongListLoader != null) {
            finderProfileTingSongListLoader.unregister((pj) ((oh5.n) this.f117534p).getValue());
        } else {
            kotlin.jvm.internal.o.o("feedLoader");
            throw null;
        }
    }
}
