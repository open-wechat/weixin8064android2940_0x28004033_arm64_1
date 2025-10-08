package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.FinderMixAllFeedLoader;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderBulletUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.j70;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;
import kotlin.Metadata;
import org.json.JSONException;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderAllTimelineUI;", "Lcom/tencent/mm/plugin/finder/feed/ui/FinderLoaderFeedUI;", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader;", "Lcom/tencent/mm/plugin/finder/feed/m;", "Lcom/tencent/mm/plugin/finder/feed/l;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderAllTimelineUI extends FinderLoaderFeedUI<BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.m, com.tencent.mm.plugin.finder.feed.l> {

    /* renamed from: u, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.feed.l f103357u;

    /* renamed from: v, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.feed.m f103358v;

    /* renamed from: w, reason: collision with root package name */
    public BaseFinderFeedLoader f103359w;

    /* renamed from: x, reason: collision with root package name */
    public final int f103360x;

    /* renamed from: y, reason: collision with root package name */
    public final k0 f103361y;

    public FinderAllTimelineUI() {
        new LinkedList();
        this.f103360x = 2;
        this.f103361y = new k0();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        return CdnLogic.kAppTypeNewLife;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public int P6() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public BaseFinderFeedLoader U6() {
        BaseFinderFeedLoader baseFinderFeedLoader = this.f103359w;
        if (baseFinderFeedLoader != null) {
            return baseFinderFeedLoader;
        }
        kotlin.jvm.internal.o.o("feedLoader");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public com.tencent.mm.plugin.finder.feed.ji V6() {
        com.tencent.mm.plugin.finder.feed.l lVar = this.f103357u;
        if (lVar != null) {
            return lVar;
        }
        kotlin.jvm.internal.o.o("presenter");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public com.tencent.mm.plugin.finder.feed.mi X6() {
        com.tencent.mm.plugin.finder.feed.m mVar = this.f103358v;
        if (mVar != null) {
            return mVar;
        }
        kotlin.jvm.internal.o.o("viewCallback");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public void Y6() {
        int i16 = this.f103360x;
        com.tencent.mm.plugin.finder.feed.l lVar = new com.tencent.mm.plugin.finder.feed.l(this, i16);
        this.f103357u = lVar;
        this.f103358v = new com.tencent.mm.plugin.finder.feed.m(this, lVar, i16, CdnLogic.kAppTypeNewLife);
        FinderMixAllFeedLoader finderMixAllFeedLoader = new FinderMixAllFeedLoader(true, ((jz) d05.z.f207384a.a(this).a(jz.class)).J3(), getIntent().getIntExtra("TabFlag", 7), getIntent().getIntExtra("ItemFlag", 0));
        finderMixAllFeedLoader.initFromCache(getIntent());
        finderMixAllFeedLoader.setInitDone(new i0(this, finderMixAllFeedLoader));
        finderMixAllFeedLoader.f101670i = new j0(finderMixAllFeedLoader, this);
        this.f103359w = finderMixAllFeedLoader;
        com.tencent.mm.plugin.finder.feed.m mVar = this.f103358v;
        if (mVar == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        mVar.getRecyclerView().f(this.f103361y);
        ((WeImageView) findViewById(R.id.f40037aa4)).setIconColor(getResources().getColor(R.color.f36081u4));
        ((kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.FinderFavTimelineUI)).sd(this, qq1.a.Finder);
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public boolean Z6() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cxd;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI, com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        HashSet hashSetO0 = ph5.n0.O0(super.importUIComponents());
        hashSetO0.add(j70.class);
        hashSetO0.add(xo2.f.class);
        hashSetO0.add(com.tencent.mm.plugin.finder.viewmodel.component.f4.class);
        hashSetO0.add(FinderBulletUIC.class);
        return hashSetO0;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        com.tencent.mm.plugin.finder.feed.m mVar = this.f103358v;
        if (mVar == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        mVar.getRecyclerView().U0(this.f103361y);
        super.onDestroy();
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() throws JSONException {
        super.onPause();
        bv4.m mVarC = bv4.n0.c(pp2.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        com.tencent.mm.plugin.finder.feed.m mVar = this.f103358v;
        if (mVar != null) {
            pp2.qa.K3(qaVar, mVar.getRecyclerView(), yc2.u1.f434587g, "280", yc2.w.f434644f, 0, 0L, 0, 112, null);
        } else {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        bv4.m mVarC = bv4.n0.c(pp2.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        com.tencent.mm.plugin.finder.feed.m mVar = this.f103358v;
        if (mVar != null) {
            pp2.qa.K3(qaVar, mVar.getRecyclerView(), yc2.u1.f434587g, "280", yc2.w.f434643e, 0, 0L, 0, 112, null);
        } else {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
    }
}
