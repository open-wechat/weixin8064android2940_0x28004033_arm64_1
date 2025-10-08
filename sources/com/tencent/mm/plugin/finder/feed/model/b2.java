package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes2.dex */
public final class b2 extends com.tencent.mm.plugin.finder.feed.model.internal.h {

    /* renamed from: a, reason: collision with root package name */
    public int f101849a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FinderFeedShareRelativeListLoader f101850b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(FinderFeedShareRelativeListLoader finderFeedShareRelativeListLoader) {
        super(finderFeedShareRelativeListLoader, false, 1, null);
        this.f101850b = finderFeedShareRelativeListLoader;
        this.f101849a = 1000;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.h, com.tencent.mm.plugin.finder.feed.model.internal.a0
    public com.tencent.mm.plugin.finder.feed.model.internal.x0 mergeDataAndNotify(int i16, List list, boolean z16, Object obj) {
        com.tencent.mm.plugin.finder.feed.model.internal.x0 x0Var;
        int i17;
        FinderFeedShareRelativeListLoader finderFeedShareRelativeListLoader = this.f101850b;
        com.tencent.mm.sdk.platformtools.m2.j(finderFeedShareRelativeListLoader.getF116508d(), "mergeDataAndNotify originPullType:" + this.f101849a, null);
        int i18 = this.f101849a;
        int i19 = 0;
        if (i18 == 0) {
            this.f101849a = 1000;
            List arrayList = list == null ? new ArrayList() : list;
            printList("newList", i16, arrayList);
            sf2.j5 j5Var = (sf2.j5) ph5.n0.X(finderFeedShareRelativeListLoader.getDataList());
            if (j5Var != null) {
                Iterator<com.tencent.mm.plugin.finder.feed.model.internal.r0> it = arrayList.iterator();
                int i26 = 0;
                while (true) {
                    i17 = -1;
                    if (!it.hasNext()) {
                        i26 = -1;
                        break;
                    }
                    if (((sf2.j5) it.next()).getItemId() == j5Var.getItemId()) {
                        break;
                    }
                    i26++;
                }
                LinkedList linkedList = new LinkedList();
                LinkedList linkedList2 = new LinkedList();
                int i27 = 0;
                for (Object obj2 : arrayList) {
                    int i28 = i27 + 1;
                    if (i27 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    sf2.j5 j5Var2 = (sf2.j5) obj2;
                    if (i27 < i26) {
                        linkedList.add(j5Var2);
                    }
                    i27 = i28;
                }
                com.tencent.mm.sdk.platformtools.m2.j(finderFeedShareRelativeListLoader.getF116508d(), "headSize %d ", Integer.valueOf(linkedList.size()));
                if (linkedList.size() > 0) {
                    finderFeedShareRelativeListLoader.getDataList().addAll(0, linkedList);
                    finderFeedShareRelativeListLoader.getDispatcher().d(0, linkedList.size());
                }
                sf2.j5 j5Var3 = finderFeedShareRelativeListLoader.f101585z;
                if (j5Var3 != null) {
                    j5Var = j5Var3;
                }
                Iterator it5 = finderFeedShareRelativeListLoader.getDataList().iterator();
                int i29 = 0;
                while (true) {
                    if (!it5.hasNext()) {
                        i29 = -1;
                        break;
                    }
                    if (((sf2.j5) it5.next()).getItemId() == j5Var.getItemId()) {
                        break;
                    }
                    i29++;
                }
                if (i29 == -1) {
                    i29 = 0;
                }
                int size = finderFeedShareRelativeListLoader.getDataList().size();
                String f116508d = finderFeedShareRelativeListLoader.getF116508d();
                Object[] objArr = new Object[3];
                objArr[0] = Integer.valueOf(i29);
                objArr[1] = Integer.valueOf(size);
                objArr[2] = Boolean.valueOf(finderFeedShareRelativeListLoader.f101585z != null);
                com.tencent.mm.sdk.platformtools.m2.j(f116508d, "centerIndex %d oldSize %d useLast %b", objArr);
                int i36 = i29 + 1;
                if (i36 < size) {
                    finderFeedShareRelativeListLoader.getDataList().subList(i36, finderFeedShareRelativeListLoader.getDataList().size()).clear();
                }
                Iterator<com.tencent.mm.plugin.finder.feed.model.internal.r0> it6 = arrayList.iterator();
                int i37 = 0;
                while (true) {
                    if (!it6.hasNext()) {
                        break;
                    }
                    if (((sf2.j5) it6.next()).getItemId() == j5Var.getItemId()) {
                        i17 = i37;
                        break;
                    }
                    i37++;
                }
                if (i17 >= i26) {
                    i26 = i17;
                }
                for (Object obj3 : arrayList) {
                    int i38 = i19 + 1;
                    if (i19 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    sf2.j5 j5Var4 = (sf2.j5) obj3;
                    if (i19 > i26) {
                        linkedList2.add(j5Var4);
                    }
                    i19 = i38;
                }
                com.tencent.mm.sdk.platformtools.m2.j(finderFeedShareRelativeListLoader.getF116508d(), "tailSize %d dataSize %d", Integer.valueOf(linkedList2.size()), Integer.valueOf(finderFeedShareRelativeListLoader.getDataList().size()));
                finderFeedShareRelativeListLoader.getDataList().addAll(linkedList2);
                if (finderFeedShareRelativeListLoader.getDataList().size() > size) {
                    finderFeedShareRelativeListLoader.getDispatcher().d(size, finderFeedShareRelativeListLoader.getDataList().size() - size);
                } else if (finderFeedShareRelativeListLoader.getDataList().size() < size) {
                    finderFeedShareRelativeListLoader.getDispatcher().e(finderFeedShareRelativeListLoader.getDataList().size(), size - finderFeedShareRelativeListLoader.getDataList().size());
                }
                if (i36 < size) {
                    finderFeedShareRelativeListLoader.getDispatcher().b(i36, linkedList2.size());
                }
                return new com.tencent.mm.plugin.finder.feed.model.internal.x0(0, arrayList.size(), new LinkedList(), false, false, 24, null);
            }
            LinkedList linkedList3 = new LinkedList();
            linkedList3.addAll(arrayList);
            LinkedList linkedList4 = new LinkedList();
            linkedList4.add(0);
            x0Var = new com.tencent.mm.plugin.finder.feed.model.internal.x0(0, 0, linkedList4, false, false, 24, null);
            finderFeedShareRelativeListLoader.getDataList().addAll(linkedList3);
            finderFeedShareRelativeListLoader.getDispatcher().a();
            printList("dataList", i16, finderFeedShareRelativeListLoader.getDataList());
        } else {
            if (i18 != 19 || !finderFeedShareRelativeListLoader.f101576q) {
                return super.mergeDataAndNotify(i16, list, z16, obj);
            }
            List arrayList2 = list == null ? new ArrayList() : list;
            x0Var = new com.tencent.mm.plugin.finder.feed.model.internal.x0(0, arrayList2.size(), new LinkedList(), false, false, 24, null);
            finderFeedShareRelativeListLoader.getDataList().addAll(0, arrayList2);
            finderFeedShareRelativeListLoader.getDispatcher().d(0, arrayList2.size());
        }
        return x0Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.h, com.tencent.mm.plugin.finder.feed.model.internal.a0
    public void mergeLoadMore(IResponse response, di5.l lVar) {
        kotlin.jvm.internal.o.g(response, "response");
        FinderFeedShareRelativeListLoader finderFeedShareRelativeListLoader = this.f101850b;
        if (finderFeedShareRelativeListLoader.f101575p) {
            z1 z1Var = response instanceof z1 ? (z1) response : null;
            this.f101849a = z1Var != null ? z1Var.f102627b : 1000;
        }
        com.tencent.mm.sdk.platformtools.m2.j(finderFeedShareRelativeListLoader.getF116508d(), "originPullType:" + this.f101849a, null);
        super.mergeLoadMore(response, lVar);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.h, com.tencent.mm.plugin.finder.feed.model.internal.a0
    public void mergeRefresh(IResponse response, di5.l lVar) {
        kotlin.jvm.internal.o.g(response, "response");
        if (this.f101850b.f101576q) {
            z1 z1Var = response instanceof z1 ? (z1) response : null;
            this.f101849a = z1Var != null ? z1Var.f102627b : 1000;
        }
        super.mergeRefresh(response, lVar);
    }
}
