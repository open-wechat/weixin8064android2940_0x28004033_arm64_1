package com.tencent.mm.plugin.finder.feed.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.FinderTimelineFeedLoader;
import com.tencent.mm.plugin.finder.viewmodel.component.bu;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.HashSet;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderFollowTimelineUI;", "Lcom/tencent/mm/plugin/finder/feed/ui/FinderLoaderFeedUI;", "Lcom/tencent/mm/plugin/finder/feed/model/FinderTimelineFeedLoader;", "Lcom/tencent/mm/plugin/finder/feed/za;", "Lcom/tencent/mm/plugin/finder/feed/ya;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderFollowTimelineUI extends FinderLoaderFeedUI<FinderTimelineFeedLoader, com.tencent.mm.plugin.finder.feed.za, com.tencent.mm.plugin.finder.feed.ya> {

    /* renamed from: u */
    public com.tencent.mm.plugin.finder.feed.ya f103418u;

    /* renamed from: v */
    public com.tencent.mm.plugin.finder.feed.za f103419v;

    /* renamed from: w */
    public FinderTimelineFeedLoader f103420w;

    /* renamed from: x */
    public final int f103421x = 2;

    /* renamed from: y */
    public final int f103422y = 3;

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        return 156;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public int P6() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public BaseFinderFeedLoader U6() {
        FinderTimelineFeedLoader finderTimelineFeedLoader = this.f103420w;
        if (finderTimelineFeedLoader != null) {
            return finderTimelineFeedLoader;
        }
        kotlin.jvm.internal.o.o("feedLoader");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public com.tencent.mm.plugin.finder.feed.ji V6() {
        com.tencent.mm.plugin.finder.feed.ya yaVar = this.f103418u;
        if (yaVar != null) {
            return yaVar;
        }
        kotlin.jvm.internal.o.o("presenter");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public com.tencent.mm.plugin.finder.feed.mi X6() {
        com.tencent.mm.plugin.finder.feed.za zaVar = this.f103419v;
        if (zaVar != null) {
            return zaVar;
        }
        kotlin.jvm.internal.o.o("viewCallback");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public void Y6() {
        int i16 = getResources().getConfiguration().orientation;
        int i17 = this.f103421x;
        com.tencent.mm.plugin.finder.feed.ya yaVar = new com.tencent.mm.plugin.finder.feed.ya(this, i17);
        this.f103418u = yaVar;
        this.f103419v = new com.tencent.mm.plugin.finder.feed.za(this, yaVar, i17, 156);
        com.tencent.mm.plugin.finder.feed.model.internal.m0 m0VarA = com.tencent.mm.plugin.finder.feed.model.internal.m0.f102154e.a(3);
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        FinderTimelineFeedLoader finderTimelineFeedLoader = new FinderTimelineFeedLoader(m0VarA, 1, ((jz) d05.z.f207384a.a(context).a(jz.class)).K3(this.f103422y), null, null, 24, null);
        finderTimelineFeedLoader.initFromCache(getIntent());
        finderTimelineFeedLoader.setInitDone(new d3(this, finderTimelineFeedLoader));
        finderTimelineFeedLoader.f101788r = new f3(this);
        this.f103420w = finderTimelineFeedLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public boolean Z6() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.aj0;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderFeedDetailUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(bu.class);
    }
}
