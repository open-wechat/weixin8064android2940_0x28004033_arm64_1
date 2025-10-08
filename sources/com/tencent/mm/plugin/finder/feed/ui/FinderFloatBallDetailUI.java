package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.FinderFloatBallDetailLoader;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderFloatBallDetailUI;", "Lcom/tencent/mm/plugin/finder/feed/ui/FinderLoaderFeedUI;", "Lcom/tencent/mm/plugin/finder/feed/model/FinderFloatBallDetailLoader;", "Lcom/tencent/mm/plugin/finder/feed/w9;", "Lcom/tencent/mm/plugin/finder/feed/v9;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public class FinderFloatBallDetailUI extends FinderLoaderFeedUI<FinderFloatBallDetailLoader, com.tencent.mm.plugin.finder.feed.w9, com.tencent.mm.plugin.finder.feed.v9> {

    /* renamed from: u */
    public com.tencent.mm.plugin.finder.feed.v9 f103414u;

    /* renamed from: v */
    public com.tencent.mm.plugin.finder.feed.w9 f103415v;

    /* renamed from: w */
    public FinderFloatBallDetailLoader f103416w;

    /* renamed from: x */
    public boolean f103417x;

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        return 113;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public int P6() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public BaseFinderFeedLoader U6() {
        FinderFloatBallDetailLoader finderFloatBallDetailLoader = this.f103416w;
        if (finderFloatBallDetailLoader != null) {
            return finderFloatBallDetailLoader;
        }
        kotlin.jvm.internal.o.o("feedLoader");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public com.tencent.mm.plugin.finder.feed.ji V6() {
        com.tencent.mm.plugin.finder.feed.v9 v9Var = this.f103414u;
        if (v9Var != null) {
            return v9Var;
        }
        kotlin.jvm.internal.o.o("presenter");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public com.tencent.mm.plugin.finder.feed.mi X6() {
        com.tencent.mm.plugin.finder.feed.w9 w9Var = this.f103415v;
        if (w9Var != null) {
            return w9Var;
        }
        kotlin.jvm.internal.o.o("viewCallback");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public void Y6() {
        this.f103417x = getIntent().getByteArrayExtra("KEY_FLOAT_BALL_INFO") != null;
        com.tencent.mm.plugin.finder.feed.v9 v9Var = new com.tencent.mm.plugin.finder.feed.v9(this);
        this.f103414u = v9Var;
        this.f103415v = new com.tencent.mm.plugin.finder.feed.w9(this, v9Var, 2, getA());
        FinderFloatBallDetailLoader finderFloatBallDetailLoader = new FinderFloatBallDetailLoader(((jz) d05.z.f207384a.a(this).a(jz.class)).J3());
        finderFloatBallDetailLoader.f101586d = getIntent().getLongExtra("KEY_CACHE_OBJECT_ID", 0L);
        String stringExtra = getIntent().getStringExtra("KEY_CACHE_OBJECT_NONCE_ID");
        if (stringExtra == null) {
            stringExtra = "";
        }
        finderFloatBallDetailLoader.f101587e = stringExtra;
        finderFloatBallDetailLoader.initFromCache(getIntent());
        finderFloatBallDetailLoader.setInitDone(new c3(this, finderFloatBallDetailLoader));
        this.f103416w = finderFloatBallDetailLoader;
        ((com.tencent.mm.plugin.finder.viewmodel.component.n2) d05.z.f207384a.a(this).a(com.tencent.mm.plugin.finder.viewmodel.component.n2.class)).f127153i = this.f103417x;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public boolean Z6() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.acp;
    }
}
