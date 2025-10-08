package com.tencent.mm.plugin.finder.profile.uic;

import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.FinderProfileProductLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher;
import com.tencent.mm.plugin.finder.profile.widget.FinderProfileProductConfig$getItemConvertFactory$1;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.plugin.finder.view.refresh.FinderProfileLoaderMoreFooter;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes2.dex */
public final class ld extends d6 {

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f117089i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f117090m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f117091n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f117092o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f117093p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f117094q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f117095r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ld(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f117089i = oh5.h.a(new kd(this));
        this.f117090m = oh5.h.a(new bd(this, fragment));
        this.f117091n = oh5.h.a(new gd(fragment));
        this.f117092o = oh5.h.a(new ad(this));
        this.f117093p = oh5.h.a(new hd(this));
        this.f117094q = oh5.h.a(new jd(this));
        this.f117095r = oh5.h.a(new id(this));
    }

    public final FinderProfileProductLoader B3() {
        return (FinderProfileProductLoader) ((oh5.n) this.f117090m).getValue();
    }

    public final y32.f0 C3() {
        return (y32.f0) ((oh5.n) this.f117089i).getValue();
    }

    @Override // com.tencent.mm.plugin.finder.profile.uic.d6
    public void doRefreshRequest() {
        super.doRefreshRequest();
        d6.handleLoadState$default(this, FinderProfileFeedLoader.State.LOADING, null, 2, null);
        BaseFeedLoader.requestInit$default(B3(), false, 1, null);
        B3().requestRefresh();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.e6x;
    }

    public final FinderRefreshLayout getRlLayout() {
        return (FinderRefreshLayout) ((oh5.n) this.f117094q).getValue();
    }

    @Override // com.tencent.mm.plugin.finder.profile.uic.d6, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        boolean zC = com.tencent.mm.ui.oj.C();
        oh5.g gVar = this.f117093p;
        if (zC) {
            ((FrameLayout) ((oh5.n) gVar).getValue()).setBackground(null);
        } else {
            FrameLayout frameLayout = (FrameLayout) ((oh5.n) gVar).getValue();
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{is4.a.d(getContext(), R.color.f35393an), is4.a.d(getContext(), R.color.f35383ad)});
            gradientDrawable.setShape(0);
            frameLayout.setBackground(gradientDrawable);
        }
        C3().f429144c.setVisibility(8);
        Dispatcher.register$default(B3(), (com.tencent.mm.plugin.finder.view.ph) ((oh5.n) this.f117092o).getValue(), false, 2, null);
        getRlLayout().setOnSimpleAction(new cd(this));
        FinderProfileLoaderMoreFooter finderProfileLoaderMoreFooter = new FinderProfileLoaderMoreFooter(getActivity(), null);
        finderProfileLoaderMoreFooter.j(R.layout.bsd);
        getRlLayout().D(finderProfileLoaderMoreFooter);
        B3().f101728f = new dd(this);
        B3().setRefreshEndCallback(new ed(this));
        oh5.g gVar2 = this.f117095r;
        WxRecyclerView wxRecyclerView = (WxRecyclerView) ((oh5.n) gVar2).getValue();
        oh5.g gVar3 = this.f117091n;
        wxRecyclerView.setLayoutManager(((com.tencent.mm.plugin.finder.profile.widget.b) ((oh5.n) gVar3).getValue()).d(getActivity()));
        WxRecyclerView wxRecyclerView2 = (WxRecyclerView) ((oh5.n) gVar2).getValue();
        ((com.tencent.mm.plugin.finder.profile.widget.b) ((oh5.n) gVar3).getValue()).getClass();
        wxRecyclerView2.N(new com.tencent.mm.plugin.finder.profile.widget.a());
        WxRecyclerView wxRecyclerView3 = (WxRecyclerView) ((oh5.n) gVar2).getValue();
        com.tencent.mm.plugin.finder.profile.widget.b bVar = (com.tencent.mm.plugin.finder.profile.widget.b) ((oh5.n) gVar3).getValue();
        bVar.getClass();
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new FinderProfileProductConfig$getItemConvertFactory$1(bVar), B3().getDataListJustForAdapter(), false);
        wxRecyclerAdapter.f20416o = new fd(this);
        wxRecyclerView3.setAdapter(wxRecyclerAdapter);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        B3().unregister((com.tencent.mm.plugin.finder.view.ph) ((oh5.n) this.f117092o).getValue());
    }
}
