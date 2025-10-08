package com.tencent.mm.plugin.finder.ui.fav;

import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.feed.model.internal.p0;
import com.tencent.mm.plugin.finder.feed.model.s9;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import sf2.j5;
import wq4.al2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/fav/FinderGlobalFavLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader;", "com/tencent/mm/plugin/finder/ui/fav/b", "com/tencent/mm/plugin/finder/ui/fav/c", "com/tencent/mm/plugin/finder/ui/fav/d", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderGlobalFavLoader extends BaseFinderFeedLoader {

    /* renamed from: d */
    public final boolean f121456d;

    /* renamed from: e */
    public di5.l f121457e;

    /* renamed from: f */
    public boolean f121458f;

    public FinderGlobalFavLoader(al2 al2Var, boolean z16) {
        super(al2Var);
        this.f121456d = z16;
        d[] dVarArr = d.f121477d;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public p0 createDataFetch() {
        return new b(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public com.tencent.mm.plugin.finder.feed.model.internal.a0 createDataMerger() {
        return new f(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
    public int getPageName() {
        return 23;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public void onDead() {
        super.onDead();
        this.f121457e = null;
        m2.j(getF113903f(), "onDead", null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0
    public void onFetchDone(IResponse response) {
        kotlin.jvm.internal.o.g(response, "response");
        super.onFetchDone(response);
        if (isInitOperation(response)) {
            return;
        }
        this.f121458f = response.getHasMore();
        di5.l lVar = this.f121457e;
        if (lVar != null) {
            lVar.invoke(response);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
    public int remove(long j16, boolean z16) {
        s9 s9VarA = getStore().a("0");
        if (s9VarA != null) {
            ArrayList arrayList = s9VarA.f102466a;
            Iterator it = arrayList.iterator();
            int i16 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i16 = -1;
                    break;
                }
                if (((j5) it.next()).getItemId() == j16) {
                    break;
                }
                i16++;
            }
            if (i16 != -1) {
                arrayList.remove(i16);
            }
            m2.j(getF113903f(), "remove from all index:" + i16, null);
        }
        return super.remove(j16, z16);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public boolean requestLoadMore(boolean z16) {
        m2.j(getF113903f(), "requestLoadMore hasMore:" + this.f121458f, null);
        if (this.f121456d || this.f121458f) {
            return super.requestLoadMore(z16);
        }
        return false;
    }
}
