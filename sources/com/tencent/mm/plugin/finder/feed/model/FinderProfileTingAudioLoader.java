package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.ArrayList;
import kotlin.Metadata;
import wq4.al2;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004\u0003\u0004\u0005\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileTingAudioLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/internal/BaseFeedLoader;", "Lsf2/j5;", "com/tencent/mm/plugin/finder/feed/model/c7", "com/tencent/mm/plugin/finder/feed/model/d7", "com/tencent/mm/plugin/finder/feed/model/e7", "com/tencent/mm/plugin/finder/feed/model/f7", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public abstract class FinderProfileTingAudioLoader extends BaseFeedLoader<sf2.j5> {

    /* renamed from: d */
    public final int f101742d;

    /* renamed from: e */
    public final int f101743e;

    /* renamed from: f */
    public final String f101744f;

    /* renamed from: g */
    public final String f101745g;

    /* renamed from: h */
    public final IResponse f101746h;

    /* renamed from: i */
    public d7 f101747i;

    /* renamed from: m */
    public c7 f101748m;

    /* renamed from: n */
    public di5.q f101749n;

    public FinderProfileTingAudioLoader(int i16, int i17, String str, String str2, al2 al2Var, IResponse iResponse) {
        super(al2Var);
        this.f101742d = i16;
        this.f101743e = i17;
        this.f101744f = str;
        this.f101745g = str2;
        this.f101746h = iResponse;
        this.f101747i = d7.f101917d;
        this.f101748m = c7.f101886d;
    }

    public abstract e7 b(g32.n6 n6Var, int i16, int i17, String str);

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public com.tencent.mm.plugin.finder.feed.model.internal.p0 createDataFetch() {
        return new f7(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public void onAlive() {
        super.onAlive();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public void onDead() {
        super.onDead();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0
    public void onFetchDone(IResponse response) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(response);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/model/FinderProfileTingAudioLoader", "com/tencent/mm/plugin/finder/feed/model/internal/BaseFeedLoader", "onFetchDone", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", this, array);
        kotlin.jvm.internal.o.g(response, "response");
        if (response.getPullType() == 0) {
            getDataList().clear();
        }
        super.onFetchDone(response);
        this.f101748m = getDataListJustForAdapter().size() > 0 ? c7.f101888f : c7.f101887e;
        this.f101748m = getDataListJustForAdapter().size() > 0 ? c7.f101888f : c7.f101887e;
        boolean zIsInitOperation = isInitOperation(response);
        di5.q qVar = this.f101749n;
        if (qVar != null) {
            qVar.invoke(Boolean.valueOf(zIsInitOperation), Boolean.valueOf(response.getHasMore()), response.getIncrementList());
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/model/FinderProfileTingAudioLoader", "com/tencent/mm/plugin/finder/feed/model/internal/BaseFeedLoader", "onFetchDone", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V");
    }
}
