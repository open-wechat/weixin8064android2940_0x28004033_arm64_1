package com.tencent.mm.plugin.finder.nearby.video;

import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.m0;
import com.tencent.mm.plugin.finder.feed.model.internal.p0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import wq4.al2;
import wq4.i52;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/nearby/video/NearbyVideoFeedLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader;", "com/tencent/mm/plugin/finder/nearby/video/j", "com/tencent/mm/plugin/finder/nearby/video/k", "com/tencent/mm/plugin/finder/nearby/video/l", "plugin-finder-nearby_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class NearbyVideoFeedLoader extends BaseFinderFeedLoader {

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f115228g = 0;

    /* renamed from: d, reason: collision with root package name */
    public final m0 f115229d;

    /* renamed from: e, reason: collision with root package name */
    public int f115230e;

    /* renamed from: f, reason: collision with root package name */
    public final f f115231f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyVideoFeedLoader(m0 scene, int i16, al2 al2Var) {
        super(al2Var);
        kotlin.jvm.internal.o.g(scene, "scene");
        this.f115229d = scene;
        this.f115230e = i16;
        this.f115231f = new f(scene.f102173d, al2Var);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
    public List colletExtraPageName() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(4);
        return arrayList;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public p0 createDataFetch() {
        return new j(this, this.f115231f, this.f115229d);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public com.tencent.mm.plugin.finder.feed.model.internal.a0 createDataMerger() {
        return new n(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
    public int getPageName() {
        return j42.y.a(j42.y.d(this.f115229d.f102173d));
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public void onDead() {
        super.onDead();
        this.f115231f.f115253i.dead();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
    public void requestLoadMore(i52 i52Var) {
        requestLoadMore(false);
    }
}
