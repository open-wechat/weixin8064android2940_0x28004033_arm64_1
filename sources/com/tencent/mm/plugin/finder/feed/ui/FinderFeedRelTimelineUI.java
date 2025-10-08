package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.FinderFeedRelTimelineLoader;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderFeedRelTimelineUI;", "Lcom/tencent/mm/plugin/finder/feed/ui/FinderLoaderFeedUI;", "Lcom/tencent/mm/plugin/finder/feed/model/FinderFeedRelTimelineLoader;", "Lcom/tencent/mm/plugin/finder/feed/i9;", "Lcom/tencent/mm/plugin/finder/feed/h9;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderFeedRelTimelineUI extends FinderLoaderFeedUI<FinderFeedRelTimelineLoader, com.tencent.mm.plugin.finder.feed.i9, com.tencent.mm.plugin.finder.feed.h9> {

    /* renamed from: u, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.feed.h9 f103402u;

    /* renamed from: v, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.feed.i9 f103403v;

    /* renamed from: w, reason: collision with root package name */
    public FinderFeedRelTimelineLoader f103404w;

    /* renamed from: x, reason: collision with root package name */
    public final int f103405x = 2;

    /* renamed from: y, reason: collision with root package name */
    public long f103406y;

    /* renamed from: z, reason: collision with root package name */
    public int f103407z;

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        return 20;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public int P6() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public BaseFinderFeedLoader U6() {
        FinderFeedRelTimelineLoader finderFeedRelTimelineLoader = this.f103404w;
        if (finderFeedRelTimelineLoader != null) {
            return finderFeedRelTimelineLoader;
        }
        kotlin.jvm.internal.o.o("feedLoader");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public com.tencent.mm.plugin.finder.feed.ji V6() {
        com.tencent.mm.plugin.finder.feed.h9 h9Var = this.f103402u;
        if (h9Var != null) {
            return h9Var;
        }
        kotlin.jvm.internal.o.o("mPresenter");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public com.tencent.mm.plugin.finder.feed.mi X6() {
        com.tencent.mm.plugin.finder.feed.i9 i9Var = this.f103403v;
        if (i9Var != null) {
            return i9Var;
        }
        kotlin.jvm.internal.o.o("mViewCallback");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public void Y6() {
        this.f103406y = getIntent().getLongExtra("FEED_ID", 0L);
        this.f103407z = getIntent().getIntExtra("TAB_TYPE", 0);
        setMMTitle("");
        long j16 = this.f103406y;
        int i16 = this.f103405x;
        com.tencent.mm.plugin.finder.feed.h9 h9Var = new com.tencent.mm.plugin.finder.feed.h9(this, j16, i16);
        this.f103402u = h9Var;
        this.f103403v = new com.tencent.mm.plugin.finder.feed.i9(this, h9Var, i16, 20);
        FinderFeedRelTimelineLoader finderFeedRelTimelineLoader = new FinderFeedRelTimelineLoader(this.f103406y, "", this.f103407z, null, 0, false, null, null, null, null, 0, null, ((jz) d05.z.f207384a.a(this).a(jz.class)).J3(), 0.0f, 0.0f, 28664, null);
        finderFeedRelTimelineLoader.f101562t = new s2(this);
        this.f103404w = finderFeedRelTimelineLoader;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ai7;
    }
}
