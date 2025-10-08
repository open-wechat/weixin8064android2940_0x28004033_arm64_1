package com.tencent.mm.plugin.finder.profile.uic;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.convert.fs;
import com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.FinderProfileQQMusicLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes2.dex */
public final class de extends d6 {

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f116696i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f116697m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f116698n;

    /* renamed from: o, reason: collision with root package name */
    public WxRecyclerAdapter f116699o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f116700p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f116701q;

    /* renamed from: r, reason: collision with root package name */
    public FrameLayout f116702r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public de(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f116696i = oh5.h.a(new ce(this));
        this.f116697m = oh5.h.a(new be(this));
        this.f116698n = oh5.h.a(new ae(this));
        this.f116700p = oh5.h.a(new zd(this));
        this.f116701q = oh5.h.a(new td(this));
    }

    public final FinderProfileQQMusicLoader B3() {
        return (FinderProfileQQMusicLoader) ((oh5.n) this.f116700p).getValue();
    }

    public final RefreshLoadMoreLayout C3() {
        return (RefreshLoadMoreLayout) ((oh5.n) this.f116697m).getValue();
    }

    public final y32.g0 D3() {
        return (y32.g0) ((oh5.n) this.f116696i).getValue();
    }

    @Override // com.tencent.mm.plugin.finder.profile.uic.d6
    public void doRefreshRequest() {
        d6.handleLoadState$default(this, FinderProfileFeedLoader.State.LOADING, null, 2, null);
        B3().onAlive();
        BaseFeedLoader.requestInit$default(B3(), false, 1, null);
        B3().requestRefresh();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.b78;
    }

    @Override // com.tencent.mm.plugin.finder.profile.uic.d6, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Dispatcher.register$default(B3(), (sd) ((oh5.n) this.f116701q).getValue(), false, 2, null);
        C3().setEnableRefresh(false);
        C3().setSuperNestedScroll(true);
        C3().setActionCallback(new ud(this));
        RefreshLoadMoreLayout refreshLoadMoreLayoutC3 = C3();
        View viewInflate = com.tencent.mm.ui.ad.b(getActivity()).inflate(R.layout.bs5, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        refreshLoadMoreLayoutC3.setLoadMoreFooter(viewInflate);
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.profile.uic.FinderProfileQQMusicUIC$initLayout$2
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                if (type != sf2.t4.class.getName().hashCode()) {
                    kotlin.jvm.internal.o.d(null);
                    throw new oh5.d();
                }
                fs fsVar = new fs();
                fsVar.f97806e = this.this$0.isSelfFlag();
                return fsVar;
            }
        }, B3().getDataListJustForAdapter(), true);
        this.f116699o = wxRecyclerAdapter;
        wxRecyclerAdapter.f20416o = new vd(this);
        RecyclerView recyclerView = (RecyclerView) ((oh5.n) this.f116698n).getValue();
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        recyclerView.setAdapter(this.f116699o);
        B3().f101734i = new xd(this);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.l9h);
        this.f116702r = frameLayout;
        if (frameLayout != null) {
            frameLayout.setBackgroundResource(R.drawable.abi);
        }
        FrameLayout frameLayout2 = this.f116702r;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(0);
        }
        B3().setRefreshEndCallback(new yd(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        B3().onDead();
        B3().unregister((sd) ((oh5.n) this.f116701q).getValue());
    }
}
