package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.convert.ms;
import com.tencent.mm.plugin.finder.feed.FinderProfileTemplateLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher;
import com.tencent.mm.plugin.finder.view.manager.FinderStaggeredGridLayoutManager;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes2.dex */
public final class hi extends d6 {

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f116871i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f116872m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f116873n;

    /* renamed from: o, reason: collision with root package name */
    public WxRecyclerAdapter f116874o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f116875p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f116876q;

    /* renamed from: r, reason: collision with root package name */
    public FrameLayout f116877r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hi(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f116871i = oh5.h.a(new gi(this));
        this.f116872m = oh5.h.a(new ei(this));
        this.f116873n = oh5.h.a(new di(this));
        this.f116875p = oh5.h.a(new fi(this));
        this.f116876q = oh5.h.a(new zh(this));
    }

    public final RefreshLoadMoreLayout B3() {
        return (RefreshLoadMoreLayout) ((oh5.n) this.f116872m).getValue();
    }

    public final FinderProfileTemplateLoader C3() {
        return (FinderProfileTemplateLoader) ((oh5.n) this.f116875p).getValue();
    }

    public final y32.h0 D3() {
        return (y32.h0) ((oh5.n) this.f116871i).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.b7d;
    }

    @Override // com.tencent.mm.plugin.finder.profile.uic.d6, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        View viewFindViewById;
        View viewFindViewById2;
        super.onCreate(bundle);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.l9h);
        this.f116877r = frameLayout;
        if (frameLayout != null) {
            frameLayout.setBackgroundResource(R.drawable.abi);
        }
        FrameLayout frameLayout2 = this.f116877r;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(0);
        }
        C3().initFromCache(getIntent());
        Dispatcher.register$default(C3(), (yh) ((oh5.n) this.f116876q).getValue(), false, 2, null);
        B3().setEnableRefresh(false);
        B3().setSuperNestedScroll(true);
        B3().setActionCallback(new ai(this));
        View viewInflate = com.tencent.mm.ui.ad.b(getActivity()).inflate(R.layout.bs5, (ViewGroup) null);
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (((FinderProfileUiStyleUIC) zVar.a((AppCompatActivity) context).a(FinderProfileUiStyleUIC.class)).o1()) {
            if (viewInflate != null && (viewFindViewById2 = viewInflate.findViewById(R.id.ilg)) != null) {
                viewFindViewById2.setBackgroundColor(getResources().getColor(R.color.a9e));
            }
        } else if (viewInflate != null && (viewFindViewById = viewInflate.findViewById(R.id.ilg)) != null) {
            viewFindViewById.setBackgroundColor(getResources().getColor(R.color.aaw));
        }
        RefreshLoadMoreLayout refreshLoadMoreLayoutB3 = B3();
        kotlin.jvm.internal.o.d(viewInflate);
        refreshLoadMoreLayoutB3.setLoadMoreFooter(viewInflate);
        this.f116874o = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.profile.uic.FinderProfileTemplateUIC$initLayout$2
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                if (type != sf2.c5.class.getName().hashCode()) {
                    kotlin.jvm.internal.o.d(null);
                    throw new oh5.d();
                }
                ms msVar = new ms();
                this.this$0.isSelfFlag();
                return msVar;
            }
        }, C3().getDataListJustForAdapter(), true);
        oh5.g gVar = this.f116873n;
        RecyclerView recyclerView = (RecyclerView) ((oh5.n) gVar).getValue();
        recyclerView.setLayoutManager(new FinderStaggeredGridLayoutManager(2, 1));
        recyclerView.setAdapter(this.f116874o);
        recyclerView.f(new t42.d8("Finder.ProfileTemplateUIC", new bi(this)));
        C3().f100302g = new ci(this);
        BaseFeedLoader.requestInit$default(C3(), false, 1, null);
        Fragment fragment = getFragment();
        if (fragment != null) {
            androidx.lifecycle.c1 c1VarA = zVar.b(fragment).a(jz.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            h42.n nVarM3 = ((jz) c1VarA).M3(-1);
            if (nVarM3 != null) {
                nVarM3.d((RecyclerView) ((oh5.n) gVar).getValue());
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        C3().unregister((yh) ((oh5.n) this.f116876q).getValue());
    }
}
