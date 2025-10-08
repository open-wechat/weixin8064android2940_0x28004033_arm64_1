package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.FinderAllPostFeedLoader;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderBulletUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.j70;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderAllPostFeedTimeLineUI;", "Lcom/tencent/mm/plugin/finder/feed/ui/FinderLoaderFeedUI;", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader;", "Lcom/tencent/mm/plugin/finder/feed/g;", "Lcom/tencent/mm/plugin/finder/feed/f;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderAllPostFeedTimeLineUI extends FinderLoaderFeedUI<BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.g, com.tencent.mm.plugin.finder.feed.f> {

    /* renamed from: u, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.feed.f f103344u;

    /* renamed from: v, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.feed.g f103345v;

    /* renamed from: w, reason: collision with root package name */
    public BaseFinderFeedLoader f103346w;

    /* renamed from: x, reason: collision with root package name */
    public final int f103347x = 2;

    /* renamed from: y, reason: collision with root package name */
    public final oh5.g f103348y = oh5.h.a(new f0(this));

    /* renamed from: z, reason: collision with root package name */
    public final oh5.g f103349z = oh5.h.a(new e0(this));

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        return 331;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public int P6() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public BaseFinderFeedLoader U6() {
        BaseFinderFeedLoader baseFinderFeedLoader = this.f103346w;
        if (baseFinderFeedLoader != null) {
            return baseFinderFeedLoader;
        }
        kotlin.jvm.internal.o.o("feedLoader");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public com.tencent.mm.plugin.finder.feed.ji V6() {
        com.tencent.mm.plugin.finder.feed.f fVar = this.f103344u;
        if (fVar != null) {
            return fVar;
        }
        kotlin.jvm.internal.o.o("presenter");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public com.tencent.mm.plugin.finder.feed.mi X6() {
        com.tencent.mm.plugin.finder.feed.g gVar = this.f103345v;
        if (gVar != null) {
            return gVar;
        }
        kotlin.jvm.internal.o.o("viewCallback");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI
    public void Y6() {
        int i16 = this.f103347x;
        com.tencent.mm.plugin.finder.feed.f fVar = new com.tencent.mm.plugin.finder.feed.f(this, i16);
        this.f103344u = fVar;
        this.f103345v = new com.tencent.mm.plugin.finder.feed.g(this, fVar, i16, 331);
        FinderAllPostFeedLoader finderAllPostFeedLoader = new FinderAllPostFeedLoader(((Number) ((oh5.n) this.f103348y).getValue()).intValue(), (com.tencent.mm.protobuf.g) ((oh5.n) this.f103349z).getValue(), ((jz) d05.z.f207384a.a(this).a(jz.class)).J3());
        finderAllPostFeedLoader.initFromCache(getIntent());
        finderAllPostFeedLoader.setInitDone(new c0(this, finderAllPostFeedLoader));
        finderAllPostFeedLoader.f101525f = new d0(this);
        this.f103346w = finderAllPostFeedLoader;
        ((WeImageView) findViewById(R.id.f40037aa4)).setIconColor(getResources().getColor(R.color.f36081u4));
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
}
