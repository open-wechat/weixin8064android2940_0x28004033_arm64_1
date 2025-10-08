package com.tencent.mm.plugin.finder.biz;

import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.feed.model.internal.p0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.protocal.protobuf.FinderObject;
import d32.a0;
import d32.y;
import di5.l;
import dl2.t;
import j42.i0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.h2;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import o32.g;
import oh5.n;
import ph5.c0;
import ph5.d0;
import sf2.j5;
import wq4.al2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/biz/FinderBizProfileLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader;", "d32/y", "d32/z", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderBizProfileLoader extends BaseFinderFeedLoader {

    /* renamed from: d */
    public final String f97277d;

    /* renamed from: e */
    public final boolean f97278e;

    /* renamed from: f */
    public final boolean f97279f;

    /* renamed from: g */
    public long f97280g;

    /* renamed from: h */
    public l f97281h;

    /* renamed from: i */
    public int f97282i;

    /* renamed from: m */
    public int f97283m;

    /* renamed from: n */
    public boolean f97284n;

    /* renamed from: o */
    public boolean f97285o;

    /* renamed from: p */
    public final LinkedList f97286p;

    /* renamed from: q */
    public l f97287q;

    /* renamed from: r */
    public boolean f97288r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderBizProfileLoader(String bizUsername, al2 al2Var, boolean z16, boolean z17, int i16, i iVar) {
        super(al2Var);
        z16 = (i16 & 4) != 0 ? false : z16;
        z17 = (i16 & 8) != 0 ? false : z17;
        o.g(bizUsername, "bizUsername");
        this.f97277d = bizUsername;
        this.f97278e = z16;
        this.f97279f = z17;
        this.f97286p = new LinkedList();
    }

    public final List c(LinkedList list) {
        o.g(list, "list");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (i0.x((FinderObject) obj)) {
                arrayList.add(obj);
            }
        }
        List listJ = t.f214868a.j(arrayList, 2, getContextObj());
        ArrayList arrayList2 = new ArrayList(d0.q(listJ, 10));
        Iterator it = listJ.iterator();
        while (it.hasNext()) {
            arrayList2.add(t.f214868a.p((FinderItem) it.next()));
        }
        return arrayList2;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public p0 createDataFetch() {
        return new y(this);
    }

    public final void d() {
        if (this.f97284n) {
            return;
        }
        this.f97284n = true;
        f0 f0Var = new f0();
        a20 a20Var = a20.f118939a;
        f0Var.f292775d = ((Number) ((g) ((n) a20.f119045h0).getValue()).p()).intValue();
        h2 h2Var = h2.f293122d;
        o0 o0Var = p1.f293214a;
        kotlinx.coroutines.l.d(h2Var, b0.f293133a, null, new a0(this, f0Var, null), 2, null);
    }

    public final long getLastItem() {
        int size = getDataList().size();
        while (true) {
            size--;
            if (-1 >= size) {
                return 0L;
            }
            j5 j5Var = (j5) getDataList().get(size);
            if (j5Var instanceof BaseFinderFeed) {
                BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
                if (baseFinderFeed.getFeedObject().getId() != 0) {
                    return baseFinderFeed.getFeedObject().getId();
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
    public int getPageName() {
        return 21;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0
    public void onFetchDone(IResponse response) {
        List incrementList;
        o.g(response, "response");
        super.onFetchDone(response);
        long j16 = this.f97280g;
        if (j16 != 0 && (incrementList = response.getIncrementList()) != null) {
            int i16 = 0;
            for (Object obj : incrementList) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    c0.p();
                    throw null;
                }
                j5 j5Var = (j5) obj;
                if (j5Var instanceof BaseFinderFeed) {
                    BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
                    if (baseFinderFeed.getFeedObject().getId() == j16) {
                        if (isRefreshOperation(response) && i16 <= 7) {
                            this.f97282i = 0;
                        }
                        baseFinderFeed.i1(true);
                        getDispatcher().a();
                    }
                }
                i16 = i17;
            }
        }
        if (isInitOperation(response)) {
            if (this.f97283m == 1) {
                d();
                return;
            }
            return;
        }
        if (2 == response.getPullType()) {
            this.f97285o = false;
        }
        response.getHasMore();
        l lVar = this.f97281h;
        if (lVar != null) {
            lVar.invoke(response);
        }
        LinkedList linkedList = this.f97286p;
        LinkedList linkedList2 = new LinkedList(linkedList);
        linkedList.clear();
        Iterator it = linkedList2.iterator();
        o.f(it, "iterator(...)");
        while (it.hasNext()) {
            ((l) it.next()).invoke(response);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public void onFetchLoadMoreDone(IResponse response) {
        o.g(response, "response");
        super.onFetchLoadMoreDone(response);
        if (this.f97284n) {
            int i16 = 0;
            for (Object obj : getDataList()) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    c0.p();
                    throw null;
                }
                j5 j5Var = (j5) obj;
                if (j5Var instanceof BaseFinderFeed) {
                    BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
                    if (baseFinderFeed.getFeedObject().getId() == this.f97280g) {
                        baseFinderFeed.i1(true);
                        getDispatcher().b(i16, 1);
                        this.f97284n = false;
                        l lVar = this.f97287q;
                        if (lVar != null) {
                            lVar.invoke(Integer.valueOf(i16));
                            return;
                        }
                        return;
                    }
                }
                i16 = i17;
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public boolean requestLoadMore(boolean z16) {
        if (this.f97284n && this.f97285o) {
            return false;
        }
        this.f97285o = true;
        return super.requestLoadMore(z16);
    }
}
