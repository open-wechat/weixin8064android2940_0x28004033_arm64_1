package com.tencent.mm.plugin.finder.member.mine;

import ah0.v;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.feed.model.internal.a0;
import com.tencent.mm.plugin.finder.feed.model.internal.p0;
import di5.l;
import ie0.a;
import java.util.ArrayList;
import jf2.b;
import jf2.e;
import jf2.f;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import sf2.j5;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0005\u0006B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0007"}, d2 = {"com/tencent/mm/plugin/finder/member/mine/FinderMemberCardListContract$FinderMemberCardListLoader", "Lcom/tencent/mm/plugin/finder/feed/model/internal/BaseFeedLoader;", "Lsf2/j5;", "<init>", "()V", "jf2/b", "jf2/c", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderMemberCardListContract$FinderMemberCardListLoader extends BaseFeedLoader<j5> {

    /* renamed from: d, reason: collision with root package name */
    public l f114233d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f114234e;

    public FinderMemberCardListContract$FinderMemberCardListLoader() {
        super(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public p0 createDataFetch() {
        return new b(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public a0 createDataMerger() {
        return new e(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0
    public void onFetchDone(IResponse response) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(response);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/finder/member/mine/FinderMemberCardListContract$FinderMemberCardListLoader", "com/tencent/mm/plugin/finder/feed/model/internal/BaseFeedLoader", "onFetchDone", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V", this, array);
        o.g(response, "response");
        super.onFetchDone(response);
        v.V(new f(this, response));
        a.h(this, "com/tencent/mm/plugin/finder/member/mine/FinderMemberCardListContract$FinderMemberCardListLoader", "com/tencent/mm/plugin/finder/feed/model/internal/BaseFeedLoader", "onFetchDone", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V");
    }
}
