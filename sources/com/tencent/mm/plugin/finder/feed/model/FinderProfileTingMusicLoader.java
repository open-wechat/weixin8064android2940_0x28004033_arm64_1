package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.ArrayList;
import kotlin.Metadata;
import wq4.al2;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004\u0003\u0004\u0005\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/FinderProfileTingMusicLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/internal/BaseFeedLoader;", "Lsf2/j5;", "com/tencent/mm/plugin/finder/feed/model/g7", "com/tencent/mm/plugin/finder/feed/model/h7", "com/tencent/mm/plugin/finder/feed/model/i7", "com/tencent/mm/plugin/finder/feed/model/j7", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public abstract class FinderProfileTingMusicLoader extends BaseFeedLoader<sf2.j5> {

    /* renamed from: d */
    public final int f101750d;

    /* renamed from: e */
    public final int f101751e;

    /* renamed from: f */
    public final int f101752f;

    /* renamed from: g */
    public final String f101753g;

    /* renamed from: h */
    public final String f101754h;

    /* renamed from: i */
    public final IResponse f101755i;

    /* renamed from: m */
    public h7 f101756m;

    /* renamed from: n */
    public g7 f101757n;

    /* renamed from: o */
    public di5.q f101758o;

    public FinderProfileTingMusicLoader(int i16, int i17, int i18, String str, String str2, al2 al2Var, IResponse iResponse) {
        super(al2Var);
        this.f101750d = i16;
        this.f101751e = i17;
        this.f101752f = i18;
        this.f101753g = str;
        this.f101754h = str2;
        this.f101755i = iResponse;
        this.f101756m = h7.f102054d;
        this.f101757n = g7.f102019d;
    }

    public abstract j7 b(g32.o6 o6Var, int i16, int i17, String str);

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public com.tencent.mm.plugin.finder.feed.model.internal.p0 createDataFetch() {
        return new i7(this);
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
        ie0.a.b("com/tencent/mm/plugin/finder/feed/model/FinderProfileTingMusicLoader", "com/tencent/mm/plugin/finder/feed/model/internal/BaseFeedLoader", "onFetchDone", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", this, array);
        kotlin.jvm.internal.o.g(response, "response");
        super.onFetchDone(response);
        this.f101757n = getDataListJustForAdapter().size() > 0 ? g7.f102021f : g7.f102020e;
        this.f101757n = getDataListJustForAdapter().size() > 0 ? g7.f102021f : g7.f102020e;
        boolean zIsInitOperation = isInitOperation(response);
        di5.q qVar = this.f101758o;
        if (qVar != null) {
            qVar.invoke(Boolean.valueOf(zIsInitOperation), Boolean.valueOf(response.getHasMore()), response.getIncrementList());
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/model/FinderProfileTingMusicLoader", "com/tencent/mm/plugin/finder/feed/model/internal/BaseFeedLoader", "onFetchDone", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V");
    }
}
