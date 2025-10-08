package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.ArrayList;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderSingleFeedDetailUI;", "Lcom/tencent/mm/plugin/finder/feed/ui/FinderLoaderFeedUI;", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader;", "Lcom/tencent/mm/plugin/finder/ui/bl;", "Lcom/tencent/mm/plugin/finder/ui/al;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderSingleFeedDetailUI extends FinderLoaderFeedUI<BaseFinderFeedLoader, bl, al> {

    /* renamed from: u, reason: collision with root package name */
    public final int f121140u = 1;

    /* renamed from: v, reason: collision with root package name */
    public al f121141v;

    /* renamed from: w, reason: collision with root package name */
    public bl f121142w;

    /* renamed from: x, reason: collision with root package name */
    public BaseFinderFeedLoader f121143x;

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public BaseFinderFeedLoader U6() {
        BaseFinderFeedLoader baseFinderFeedLoader = this.f121143x;
        if (baseFinderFeedLoader != null) {
            return baseFinderFeedLoader;
        }
        kotlin.jvm.internal.o.o("feedLoader");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public com.tencent.mm.plugin.finder.feed.ji V6() {
        al alVar = this.f121141v;
        if (alVar != null) {
            return alVar;
        }
        kotlin.jvm.internal.o.o("presenter");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public com.tencent.mm.plugin.finder.feed.mi X6() {
        bl blVar = this.f121142w;
        if (blVar != null) {
            return blVar;
        }
        kotlin.jvm.internal.o.o("viewCallback");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public void Y6() {
        al alVar = new al(this, 1);
        this.f121141v = alVar;
        this.f121142w = new bl(this, alVar, this.f121140u, 0);
        SingleFeedLoader singleFeedLoader = new SingleFeedLoader(this);
        this.f121143x = singleFeedLoader;
        al alVar2 = this.f121141v;
        if (alVar2 == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        bl blVar = this.f121142w;
        if (blVar == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        alVar2.n0(singleFeedLoader, blVar);
        long longExtra = getIntent().getLongExtra("feed_object_id", 0L);
        FinderItem finderItemF = getIntent().getBooleanExtra("feed_is_local", false) ? dl2.t.f214868a.f(longExtra) : cl2.k.f24702a.h(longExtra);
        if (finderItemF != null) {
            BaseFinderFeed baseFinderFeedP = dl2.t.f214868a.p(finderItemF);
            al alVar3 = this.f121141v;
            if (alVar3 == null) {
                kotlin.jvm.internal.o.o("presenter");
                throw null;
            }
            ArrayList arrayListE = alVar3.e();
            if (arrayListE != null) {
                arrayListE.add(baseFinderFeedP);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f45151b91;
    }
}
