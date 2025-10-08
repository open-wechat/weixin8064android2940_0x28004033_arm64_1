package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.FinderRecommendReasonLoader;
import com.tencent.mm.plugin.finder.feed.xp;
import com.tencent.mm.plugin.finder.feed.yp;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderBulletUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.j70;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;
import org.json.JSONException;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderRecommendReasonTimelineUI;", "Lcom/tencent/mm/plugin/finder/feed/ui/FinderLoaderFeedUI;", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader;", "Lcom/tencent/mm/plugin/finder/feed/yp;", "Lcom/tencent/mm/plugin/finder/feed/xp;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderRecommendReasonTimelineUI extends FinderLoaderFeedUI<BaseFinderFeedLoader, yp, xp> {

    /* renamed from: u, reason: collision with root package name */
    public xp f103747u;

    /* renamed from: v, reason: collision with root package name */
    public yp f103748v;

    /* renamed from: w, reason: collision with root package name */
    public BaseFinderFeedLoader f103749w;

    /* renamed from: x, reason: collision with root package name */
    public final int f103750x = 1;

    /* renamed from: y, reason: collision with root package name */
    public final kh f103751y = new kh();

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        return 337;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public int P6() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public BaseFinderFeedLoader U6() {
        BaseFinderFeedLoader baseFinderFeedLoader = this.f103749w;
        if (baseFinderFeedLoader != null) {
            return baseFinderFeedLoader;
        }
        kotlin.jvm.internal.o.o("feedLoader");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public com.tencent.mm.plugin.finder.feed.ji V6() {
        xp xpVar = this.f103747u;
        if (xpVar != null) {
            return xpVar;
        }
        kotlin.jvm.internal.o.o("presenter");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public com.tencent.mm.plugin.finder.feed.mi X6() {
        yp ypVar = this.f103748v;
        if (ypVar != null) {
            return ypVar;
        }
        kotlin.jvm.internal.o.o("viewCallback");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public void Y6() {
        int i16 = this.f103750x;
        xp xpVar = new xp(this, i16);
        this.f103747u = xpVar;
        this.f103748v = new yp(this, xpVar, i16, 337);
        FinderRecommendReasonLoader finderRecommendReasonLoader = new FinderRecommendReasonLoader(((jz) d05.z.f207384a.a(this).a(jz.class)).J3());
        finderRecommendReasonLoader.initFromCache(getIntent());
        finderRecommendReasonLoader.f101759d = getIntent().getStringExtra("get_by_pass");
        finderRecommendReasonLoader.f101760e = Integer.valueOf(getIntent().getIntExtra("prefetchType", 0));
        finderRecommendReasonLoader.setInitDone(new ih(this, finderRecommendReasonLoader));
        finderRecommendReasonLoader.f101762g = new jh(finderRecommendReasonLoader, this);
        this.f103749w = finderRecommendReasonLoader;
        yp ypVar = this.f103748v;
        if (ypVar == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        ypVar.getRecyclerView().f(this.f103751y);
        ((WeImageView) findViewById(R.id.f40037aa4)).setIconColor(getResources().getColor(R.color.f36081u4));
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public boolean Z6() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.dny;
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
        yp ypVar = this.f103748v;
        if (ypVar == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        ypVar.getRecyclerView().U0(this.f103751y);
        super.onDestroy();
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() throws JSONException {
        super.onPause();
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }
}
