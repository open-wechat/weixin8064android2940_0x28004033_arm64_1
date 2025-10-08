package com.tencent.mm.plugin.finder.ui.fav.ui;

import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.feed.model.internal.a0;
import com.tencent.mm.plugin.finder.feed.model.internal.p0;
import com.tencent.mm.plugin.finder.feed.model.s9;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import sf2.j5;
import sl2.a;
import sl2.c;
import sl2.d;
import sl2.f;
import wq4.al2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/fav/ui/FinderLocalFeedLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader;", "sl2/a", "sl2/b", "sl2/c", "sl2/d", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderLocalFeedLoader extends BaseFinderFeedLoader {

    /* renamed from: d, reason: collision with root package name */
    public final List f121535d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f121536e;

    /* renamed from: f, reason: collision with root package name */
    public final int f121537f;

    /* renamed from: g, reason: collision with root package name */
    public int f121538g;

    /* renamed from: h, reason: collision with root package name */
    public int f121539h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f121540i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f121541m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f121542n;

    /* renamed from: o, reason: collision with root package name */
    public d f121543o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLocalFeedLoader(List feedIdList, al2 al2Var, int i16, int i17, long j16, boolean z16, boolean z17) {
        super(al2Var);
        o.g(feedIdList, "feedIdList");
        this.f121535d = feedIdList;
        this.f121536e = z17;
        this.f121537f = 10;
        this.f121538g = i16;
        this.f121539h = i17;
        this.f121540i = true;
        this.f121541m = z16;
        this.f121542n = z16;
        this.f121543o = d.f357221d;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public p0 createDataFetch() {
        return this.f121536e ? new a(this) : new c(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public a0 createDataMerger() {
        return new f(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
    public int getPageName() {
        return this.f121536e ? 24 : 25;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public void onFetchLoadMoreDone(IResponse response) {
        o.g(response, "response");
        super.onFetchLoadMoreDone(response);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public void onFetchRefreshDone(IResponse response) {
        o.g(response, "response");
        super.onFetchRefreshDone(response);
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
            m2.j(getB(), "remove from all index:" + i16, null);
        }
        return super.remove(j16, z16);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public boolean requestLoadMore(boolean z16) {
        if (this.f121541m || this.f121542n) {
            return super.requestLoadMore(z16);
        }
        return false;
    }
}
