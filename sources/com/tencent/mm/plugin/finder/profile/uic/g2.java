package com.tencent.mm.plugin.finder.profile.uic;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.convert.yr;
import com.tencent.mm.plugin.finder.feed.model.FinderProfileCourseLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.plugin.finder.view.refresh.FinderProfileLoaderMoreFooter;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes2.dex */
public final class g2 extends d6 {

    /* renamed from: i, reason: collision with root package name */
    public final String f116783i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f116784m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f116785n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f116786o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f116787p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f116788q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f116783i = "Finder.FinderProfileCourseUIC";
        this.f116784m = oh5.h.a(new f2(this));
        this.f116785n = oh5.h.a(new e2(this));
        this.f116786o = oh5.h.a(new d2(this));
        this.f116787p = oh5.h.a(new z1(this));
        this.f116788q = oh5.h.a(new y1(this));
    }

    public final FinderProfileCourseLoader B3() {
        return (FinderProfileCourseLoader) ((oh5.n) this.f116787p).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.di6;
    }

    public final FinderRefreshLayout getRlLayout() {
        return (FinderRefreshLayout) ((oh5.n) this.f116785n).getValue();
    }

    @Override // com.tencent.mm.plugin.finder.profile.uic.d6, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((y32.b0) ((oh5.n) this.f116784m).getValue()).f429103c.setVisibility(8);
        Dispatcher.register$default(B3(), (com.tencent.mm.plugin.finder.view.ph) ((oh5.n) this.f116788q).getValue(), false, 2, null);
        FinderProfileLoaderMoreFooter finderProfileLoaderMoreFooter = new FinderProfileLoaderMoreFooter(getActivity(), null);
        finderProfileLoaderMoreFooter.j(R.layout.bsd);
        getRlLayout().D(finderProfileLoaderMoreFooter);
        getRlLayout().setOnSimpleAction(new a2(this));
        oh5.g gVar = this.f116786o;
        ((RecyclerView) ((oh5.n) gVar).getValue()).setLayoutManager(new FinderLinearLayoutManager(getActivity()));
        ((RecyclerView) ((oh5.n) gVar).getValue()).N(new com.tencent.mm.plugin.finder.member.preview.a(getContext(), -1, 0, true));
        RecyclerView recyclerView = (RecyclerView) ((oh5.n) gVar).getValue();
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.profile.uic.FinderProfileCourseUIC$onCreate$2
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                if (type == qi2.m.class.hashCode()) {
                    return new yr(false, null, 2, 0 == true ? 1 : 0);
                }
                j42.k.a(d05.o.TAG, type);
                return new com.tencent.mm.plugin.finder.convert.l2();
            }
        }, B3().getDataListJustForAdapter(), false);
        wxRecyclerAdapter.f20416o = new b2(this);
        recyclerView.setAdapter(wxRecyclerAdapter);
        B3().f101700e = new c2(this);
        BaseFeedLoader.requestInit$default(B3(), false, 1, null);
        B3().requestRefresh();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        B3().unregister((com.tencent.mm.plugin.finder.view.ph) ((oh5.n) this.f116788q).getValue());
    }
}
