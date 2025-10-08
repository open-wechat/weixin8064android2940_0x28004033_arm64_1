package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.List;
import kotlin.Metadata;
import wq4.al2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/FinderHotWordFeedLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader;", "com/tencent/mm/plugin/finder/feed/model/n2", "com/tencent/mm/plugin/finder/feed/model/o2", "com/tencent/mm/plugin/finder/feed/model/p2", "com/tencent/mm/plugin/finder/feed/model/q2", "com/tencent/mm/plugin/finder/feed/model/r2", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public class FinderHotWordFeedLoader extends BaseFinderFeedLoader {

    /* renamed from: d */
    public volatile q2 f101597d;

    /* renamed from: e */
    public final n2 f101598e;

    /* renamed from: f */
    public boolean f101599f;

    /* renamed from: g */
    public int f101600g;

    /* renamed from: h */
    public String f101601h;

    public FinderHotWordFeedLoader(int i16, al2 al2Var) {
        super(al2Var);
        this.f101598e = new n2(this);
        this.f101600g = -1;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public com.tencent.mm.plugin.finder.feed.model.internal.p0 createDataFetch() {
        return this.f101598e;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public com.tencent.mm.plugin.finder.feed.model.internal.a0 createDataMerger() {
        return new u2(this);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0
    public void onFetchDone(IResponse response) {
        String strB;
        kotlin.jvm.internal.o.g(response, "response");
        String f113903f = getF113903f();
        Object[] objArr = new Object[1];
        List incrementList = response.getIncrementList();
        objArr[0] = incrementList != null ? Integer.valueOf(incrementList.size()) : null;
        com.tencent.mm.sdk.platformtools.m2.j(f113903f, "onFetchDone %d feeds", objArr);
        if (response instanceof r2) {
            String f113903f2 = getF113903f();
            StringBuilder sb6 = new StringBuilder("incrementCount ");
            List incrementList2 = response.getIncrementList();
            sb6.append(incrementList2 != null ? Integer.valueOf(incrementList2.size()) : null);
            sb6.append("lastBuffer ");
            String strB2 = "null";
            if (getLastBuffer() == null) {
                strB = "null";
            } else {
                com.tencent.mm.protobuf.g lastBuffer = getLastBuffer();
                strB = com.tencent.mm.sdk.platformtools.z2.b(lastBuffer != null ? lastBuffer.f181696a : null);
            }
            sb6.append(strB);
            sb6.append(", resp buffer ");
            if (response.getLastBuffer() != null) {
                com.tencent.mm.protobuf.g lastBuffer2 = response.getLastBuffer();
                strB2 = com.tencent.mm.sdk.platformtools.z2.b(lastBuffer2 != null ? lastBuffer2.f181696a : null);
            }
            sb6.append(strB2);
            com.tencent.mm.sdk.platformtools.m2.j(f113903f2, sb6.toString(), null);
            if ((this.f101597d instanceof p2) || (this.f101597d instanceof o2)) {
                setLastBuffer(response.getLastBuffer());
            }
            if (this.f101597d instanceof p2) {
                response.setPullType(1);
            } else {
                response.setPullType(2);
                this.f101599f = false;
            }
            boolean z16 = this.f101597d instanceof p2;
        }
        super.onFetchDone(response);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public void onSaveLastBuffer(IResponse response) {
        kotlin.jvm.internal.o.g(response, "response");
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public boolean requestLoadMore(boolean z16) {
        com.tencent.mm.protobuf.g gVar;
        byte[] bytes;
        if (this.f101599f) {
            com.tencent.mm.sdk.platformtools.m2.j(getF113903f(), "already load more,return", null);
            return false;
        }
        this.f101599f = true;
        com.tencent.mm.protobuf.g lastBuffer = getLastBuffer();
        com.tencent.mm.sdk.platformtools.m2.j(getF113903f(), "requestLoadMore tag", null);
        String str = this.f101601h;
        if (str == null || str.length() == 0) {
            gVar = null;
        } else {
            String str2 = this.f101601h;
            if (str2 != null) {
                bytes = str2.getBytes(wk5.c.f393260a);
                kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            } else {
                bytes = null;
            }
            gVar = new com.tencent.mm.protobuf.g(bytes);
        }
        o2 o2Var = new o2(this.f101600g, gVar, lastBuffer, getContextObj());
        com.tencent.mm.sdk.platformtools.m2.j(o2Var.f102410a, o2Var.toString(), null);
        BaseFeedLoader.request$default(this, o2Var, null, 2, null);
        this.f101597d = o2Var;
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public void requestRefresh() {
    }
}
