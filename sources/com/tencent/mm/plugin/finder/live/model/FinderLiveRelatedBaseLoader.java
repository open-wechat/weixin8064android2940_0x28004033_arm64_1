package com.tencent.mm.plugin.finder.live.model;

import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import di5.a;
import di5.l;
import java.util.ArrayList;
import kotlin.Metadata;
import wq4.al2;
import xd2.m;
import xd2.q;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/model/FinderLiveRelatedBaseLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/internal/BaseFeedLoader;", "Lxd2/m;", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public abstract class FinderLiveRelatedBaseLoader extends BaseFeedLoader<m> {

    /* renamed from: d */
    public l f105845d;

    /* renamed from: e */
    public a f105846e;

    /* renamed from: f */
    public boolean f105847f;

    /* renamed from: g */
    public boolean f105848g;

    /* renamed from: h */
    public int f105849h;

    /* renamed from: i */
    public volatile boolean f105850i;

    /* renamed from: m */
    public q f105851m;

    public FinderLiveRelatedBaseLoader(al2 al2Var) {
        super(al2Var);
        this.f105847f = true;
        this.f105848g = true;
        this.f105851m = new q(null, 0L, null, null, null, 0, null, 0, 0.0f, 0.0f, 0, 0, null, null, 0, null, 0, null, false, null, 1048575, null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0
    public void onFetchDone(IResponse iResponse) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(iResponse);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/model/FinderLiveRelatedBaseLoader", "com/tencent/mm/plugin/finder/feed/model/internal/BaseFeedLoader", "onFetchDone", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", this, array);
        super.onFetchDone(iResponse);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/model/FinderLiveRelatedBaseLoader", "com/tencent/mm/plugin/finder/feed/model/internal/BaseFeedLoader", "onFetchDone", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V");
    }
}
