package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.FinderSelfHistoryLoader;
import com.tencent.mm.plugin.finder.presenter.contract.FinderSelfHistoryContract;
import com.tencent.mm.plugin.finder.ui.fragment.FinderBaseGridFeedFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMActivity;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import wq4.al2;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderSelfHistoryContentFragment;", "Lcom/tencent/mm/plugin/finder/ui/fragment/FinderBaseGridFeedFragment;", "Lcom/tencent/mm/plugin/finder/presenter/contract/FinderSelfHistoryContract$PlayHistoryViewCallback;", "Lcom/tencent/mm/plugin/finder/presenter/contract/FinderSelfHistoryContract$PlayHistoryPresenter;", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderSelfHistoryContentFragment extends FinderBaseGridFeedFragment<FinderSelfHistoryContract.PlayHistoryViewCallback, FinderSelfHistoryContract.PlayHistoryPresenter> {

    /* renamed from: y, reason: collision with root package name */
    public static final ConcurrentHashMap f103789y = new ConcurrentHashMap();

    /* renamed from: u, reason: collision with root package name */
    public final int f103790u;

    /* renamed from: v, reason: collision with root package name */
    public FinderSelfHistoryContract.PlayHistoryPresenter f103791v;

    /* renamed from: w, reason: collision with root package name */
    public FinderSelfHistoryContract.PlayHistoryViewCallback f103792w;

    /* renamed from: x, reason: collision with root package name */
    public BaseFinderFeedLoader f103793x;

    public FinderSelfHistoryContentFragment(int i16) {
        this.f103790u = i16;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderBaseGridFeedFragment, com.tencent.mm.ui.component.UIComponentFragment
    public Set O() {
        return ph5.o1.a(jz.class);
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.MMFinderFragment
    /* renamed from: W */
    public int getF114601s() {
        return com.tencent.mapsdk.internal.km.f31538e;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment
    public int c0() {
        return 3;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderBaseGridFeedFragment
    public com.tencent.mm.plugin.finder.feed.t0 e0() {
        FinderSelfHistoryContract.PlayHistoryPresenter playHistoryPresenter = this.f103791v;
        if (playHistoryPresenter != null) {
            return playHistoryPresenter;
        }
        kotlin.jvm.internal.o.o("presenter");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderBaseGridFeedFragment
    public com.tencent.mm.plugin.finder.feed.j1 f0() {
        FinderSelfHistoryContract.PlayHistoryViewCallback playHistoryViewCallback = this.f103792w;
        if (playHistoryViewCallback != null) {
            return playHistoryViewCallback;
        }
        kotlin.jvm.internal.o.o("viewCallback");
        throw null;
    }

    @Override // com.tencent.mm.ui.component.UIComponentFragment
    public int getLayoutId() {
        return R.layout.f45146dp1;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderBaseGridFeedFragment
    public void h0() {
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderBaseGridFeedFragment
    public void j0(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        f103789y.clear();
        FinderSelfHistoryLoader finderSelfHistoryLoader = new FinderSelfHistoryLoader(this.f103790u, false, ((jz) d05.z.f207384a.b(this).a(jz.class)).J3());
        finderSelfHistoryLoader.setInitDone(new ji(this));
        finderSelfHistoryLoader.f101775g = new ki(this);
        finderSelfHistoryLoader.f101776h = new li(this);
        this.f103793x = finderSelfHistoryLoader;
        MMActivity mMActivityD0 = d0();
        BaseFinderFeedLoader baseFinderFeedLoader = this.f103793x;
        if (baseFinderFeedLoader == null) {
            kotlin.jvm.internal.o.o("feedLoader");
            throw null;
        }
        this.f103791v = new FinderSelfHistoryContract.PlayHistoryPresenter(mMActivityD0, 0, com.tencent.mapsdk.internal.km.f31538e, baseFinderFeedLoader);
        mi miVar = new mi(this, view, this.f103790u, d0(), com.tencent.mapsdk.internal.km.f31538e);
        this.f103792w = miVar;
        FinderSelfHistoryContract.PlayHistoryPresenter playHistoryPresenter = this.f103791v;
        if (playHistoryPresenter == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        miVar.N(playHistoryPresenter);
        FinderSelfHistoryContract.PlayHistoryViewCallback playHistoryViewCallback = this.f103792w;
        if (playHistoryViewCallback == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        playHistoryViewCallback.getRecyclerView().f(playHistoryViewCallback.A);
        MMActivity context = d0();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = (jz) d05.z.f207384a.a(context).a(jz.class);
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar.Wc(this);
        kq1.a aVar2 = (kq1.a) aVar.Ld(this, qq1.c.FinderSelfHistoryUI);
        aVar2.Rd(this, "recently_browse_page");
        oh5.l[] lVarArr = new oh5.l[5];
        lVarArr[0] = new oh5.l("ref_commentscene", al2VarJ3 != null ? Integer.valueOf(al2VarJ3.getInteger(7)) : null);
        lVarArr[1] = new oh5.l("finder_context_id", al2VarJ3 != null ? al2VarJ3.getString(1) : null);
        lVarArr[2] = new oh5.l("finder_tab_context_id", al2VarJ3 != null ? al2VarJ3.getString(2) : null);
        lVarArr[3] = new oh5.l("comment_scene", al2VarJ3 != null ? Integer.valueOf(al2VarJ3.getInteger(5)) : null);
        lVarArr[4] = new oh5.l("finder_username", np2.c.e(d0()));
        aVar2.Xd(this, ph5.c1.j(lVarArr));
        aVar2.xd(this, 12, 1, false);
    }

    @Override // com.tencent.mm.plugin.finder.ui.fragment.FinderBaseGridFeedFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        f103789y.clear();
        FinderSelfHistoryContract.PlayHistoryViewCallback playHistoryViewCallback = this.f103792w;
        if (playHistoryViewCallback != null) {
            playHistoryViewCallback.getRecyclerView().U0(playHistoryViewCallback.A);
        } else {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
    }
}
