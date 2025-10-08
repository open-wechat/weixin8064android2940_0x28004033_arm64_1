package com.tencent.mm.plugin.finder.feed.model.internal;

import androidx.recyclerview.widget.o1;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import s65.q3;
import sf2.e3;

/* loaded from: classes2.dex */
public class h extends a0 {
    private final boolean runUiThread;
    final /* synthetic */ BaseFeedLoader<r0> this$0;

    public h(BaseFeedLoader baseFeedLoader, boolean z16) {
        this.this$0 = baseFeedLoader;
        this.runUiThread = z16;
    }

    public static /* synthetic */ x0 merge$default(h hVar, List list, int i16, Object obj, int i17, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: merge");
        }
        if ((i17 & 4) != 0) {
            obj = null;
        }
        return hVar.merge(list, i16, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int calculateIndex(com.tencent.mm.plugin.finder.feed.model.internal.w0 r12) {
        /*
            r11 = this;
            java.lang.String r0 = "data"
            kotlin.jvm.internal.o.g(r12, r0)
            com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader<com.tencent.mm.plugin.finder.feed.model.internal.r0> r0 = r11.this$0
            com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer r0 = r0.getDataList()
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
            r2 = r1
        L11:
            boolean r3 = r0.hasNext()
            r4 = 2
            r5 = -1
            r6 = 1
            if (r3 == 0) goto L56
            java.lang.Object r3 = r0.next()
            com.tencent.mm.plugin.finder.feed.model.internal.r0 r3 = (com.tencent.mm.plugin.finder.feed.model.internal.r0) r3
            boolean r7 = r3 instanceof sf2.f1
            if (r7 == 0) goto L4f
            sf2.f1 r3 = (sf2.f1) r3
            com.tencent.mm.plugin.finder.storage.FinderItem r7 = r3.getFeedObject()
            wq4.jp1 r7 = r7.getLiveInfo()
            if (r7 == 0) goto L38
            int r7 = r7.getInteger(r4)
            if (r7 != r6) goto L38
            r7 = r6
            goto L39
        L38:
            r7 = r1
        L39:
            if (r7 == 0) goto L4f
            com.tencent.mm.plugin.finder.storage.FinderItem r3 = r3.getFeedObject()
            com.tencent.mm.protocal.protobuf.FinderObject r3 = r3.getFeedObject()
            long r7 = r3.getId()
            long r9 = r12.f102196a
            int r3 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r3 != 0) goto L4f
            r3 = r6
            goto L50
        L4f:
            r3 = r1
        L50:
            if (r3 == 0) goto L53
            goto L57
        L53:
            int r2 = r2 + 1
            goto L11
        L56:
            r2 = r5
        L57:
            if (r2 != r5) goto L5a
            return r5
        L5a:
            if (r2 < 0) goto L73
            r12 = r1
            r0 = r12
        L5e:
            com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader<com.tencent.mm.plugin.finder.feed.model.internal.r0> r3 = r11.this$0
            com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer r3 = r3.getDataList()
            java.lang.Object r3 = r3.get(r12)
            boolean r3 = r3 instanceof sf2.f1
            if (r3 != 0) goto L6e
            int r0 = r0 + 1
        L6e:
            if (r12 == r2) goto L74
            int r12 = r12 + 1
            goto L5e
        L73:
            r0 = r1
        L74:
            int r0 = r0 % r4
            if (r0 != 0) goto L78
            goto L79
        L78:
            r1 = r6
        L79:
            int r12 = r2 % 2
            if (r12 != 0) goto L80
            if (r1 != 0) goto L82
            goto L83
        L80:
            if (r1 != 0) goto L83
        L82:
            r4 = r6
        L83:
            int r2 = r2 + r4
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.model.internal.h.calculateIndex(com.tencent.mm.plugin.finder.feed.model.internal.w0):int");
    }

    public boolean canFinallyHandleMergeList(int i16) {
        return false;
    }

    public void cleanDataList(DataBuffer<r0> dataList) {
        kotlin.jvm.internal.o.g(dataList, "dataList");
        dataList.clear();
    }

    public final void convertOpToReason(b1 op5, q3 reason) {
        kotlin.jvm.internal.o.g(op5, "op");
        kotlin.jvm.internal.o.g(reason, "reason");
        Object obj = op5.f102098d;
        int i16 = op5.f102095a;
        x0 x0VarMergeDataAndNotify = mergeDataAndNotify(i16, op5.f102096b, op5.f102097c, obj);
        reason.f352591d = x0VarMergeDataAndNotify;
        reason.f352595h = x0VarMergeDataAndNotify.f102199b;
        reason.f352599l = i16;
    }

    public boolean filterSameFeed() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.a0
    public int findMergeIndex(ArrayList<r0> srcList, List<r0> newList, int i16, Object obj) {
        kotlin.jvm.internal.o.g(srcList, "srcList");
        kotlin.jvm.internal.o.g(newList, "newList");
        if (i16 == 1 || i16 == 5 || i16 == 9 || i16 == 13) {
            return this.this$0.getDataList().size();
        }
        if (i16 == 2 || i16 == 4 || i16 == 6 || i16 == 10 || i16 != 11) {
            return 0;
        }
        return this.this$0.getDataList().size();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.a0
    public o1 getListUpdateCallback() {
        return new b(this.this$0);
    }

    public x0 merge(List<r0> newList, int i16, Object obj) {
        boolean z16;
        int i17;
        boolean z17;
        kotlin.jvm.internal.o.g(newList, "newList");
        printList("newList", i16, newList);
        ArrayList<r0> dataList = this.this$0.getDataList();
        LinkedList<r0> linkedList = new LinkedList<>();
        LinkedList linkedList2 = new LinkedList();
        BaseFeedLoader<r0> baseFeedLoader = this.this$0;
        Iterator<T> it = newList.iterator();
        boolean zOnDataReplace = false;
        while (true) {
            z16 = true;
            if (!it.hasNext()) {
                break;
            }
            r0 r0Var = (r0) it.next();
            Iterator<r0> it5 = dataList.iterator();
            int i18 = 0;
            while (true) {
                if (!it5.hasNext()) {
                    i18 = -1;
                    break;
                }
                r0 next = it5.next();
                if (((next instanceof BaseFinderFeed) && (r0Var instanceof BaseFinderFeed) && next.d(r0Var) == 0) || ((next instanceof e3) && (r0Var instanceof e3) && next.d(r0Var) == 0) || sameFeed(next, r0Var)) {
                    break;
                }
                i18++;
            }
            Iterator<r0> it6 = linkedList.iterator();
            int i19 = 0;
            while (true) {
                if (!it6.hasNext()) {
                    i19 = -1;
                    break;
                }
                if (it6.next().d(r0Var) == 0) {
                    break;
                }
                i19++;
            }
            if ((i18 == -1 && i19 == -1) || !filterSameFeed()) {
                linkedList.add(r0Var);
            } else if (i18 != -1) {
                dataList.set(i18, r0Var);
                zOnDataReplace = onDataReplace(r0Var, i18);
                linkedList2.add(Integer.valueOf(i18));
            } else {
                m2.s(baseFeedLoader.getF113903f(), "newList exist a same feed[" + linkedList.get(i19) + "], just ignore this feed=" + r0Var + " existIndex=" + i18 + " existIndexInIncrementList=" + i19, null);
            }
        }
        printList("incrementList", i16, linkedList);
        if (linkedList.size() <= 0 && !canFinallyHandleMergeList(i16)) {
            z16 = false;
        }
        if ((z16 ? linkedList : null) != null) {
            BaseFeedLoader<r0> baseFeedLoader2 = this.this$0;
            int iFindMergeIndex = findMergeIndex(dataList, linkedList, i16, obj);
            boolean zFinallyHandleMergeList = finallyHandleMergeList(dataList, linkedList, iFindMergeIndex, i16, obj);
            m2.j(baseFeedLoader2.getF113903f(), "merge list index " + iFindMergeIndex + " incrementList:" + linkedList.size() + " cmd=" + i16, null);
            dataList.addAll(iFindMergeIndex, linkedList);
            z17 = zFinallyHandleMergeList;
            i17 = iFindMergeIndex;
        } else {
            i17 = 0;
            z17 = false;
        }
        x0 x0Var = new x0(i17, linkedList.size(), linkedList2, z17, zOnDataReplace);
        printList("dataList", i16, this.this$0.getDataList());
        return x0Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.a0
    public x0 mergeDataAndNotify(int i16, List list, boolean z16, Object obj) {
        Integer num;
        if (list == null) {
            return new x0(-1, 0, new LinkedList(), false, false, 24, null);
        }
        if (!z16) {
            m2.j(this.this$0.getF113903f(), "nothing need to notify, just return. cmd=" + i16 + " size =" + list.size(), null);
            return new x0(-1, 0, new LinkedList(), false, false, 24, null);
        }
        int size = this.this$0.getDataList().size();
        if ((i16 == 4 || i16 == 10 || i16 == 3 || i16 == 7) && needCleanWhenRefresh(list) && ((!list.isEmpty()) || i16 == 7)) {
            cleanDataList(this.this$0.getDataList());
            if (i16 == 4 || i16 == 10) {
                this.this$0.getDispatcher().e(0, size);
            }
        }
        x0 x0VarMerge = merge(list, i16, obj);
        String f113903f = this.this$0.getF113903f();
        StringBuilder sb6 = new StringBuilder("mergeDataAndNotify insertIndex=");
        sb6.append(x0VarMerge.f102198a);
        sb6.append(" insertCount=");
        sb6.append(x0VarMerge.f102199b);
        sb6.append(" changeIndex=");
        LinkedList linkedList = x0VarMerge.f102200c;
        sb6.append(linkedList);
        sb6.append(" size: ");
        sb6.append(this.this$0.getDataList().size());
        sb6.append(" isRemoveBeforeInsert=");
        boolean z17 = x0VarMerge.f102201d;
        sb6.append(z17);
        sb6.append(" loader:");
        sb6.append(getClass().getSimpleName());
        sb6.append(" cmd:");
        sb6.append(b1.f102094e.a(i16));
        sb6.append('}');
        m2.j(f113903f, sb6.toString(), null);
        if ((!linkedList.isEmpty()) && x0VarMerge.f102199b <= 0 && i16 != 9) {
            m2.j(this.this$0.getF113903f(), "just change all. cmd=" + i16, null);
            this.this$0.getDispatcher().a();
            return x0VarMerge;
        }
        if (i16 == 2 || i16 == 3 || i16 == 6 || i16 == 7) {
            this.this$0.getDispatcher().a();
        } else {
            int i17 = x0VarMerge.f102198a;
            if (z17) {
                this.this$0.getDispatcher().e(i17, size - i17);
            }
            if (i16 == 9 && (num = (Integer) ph5.n0.X(linkedList)) != null) {
                BaseFeedLoader<r0> baseFeedLoader = this.this$0;
                if (num.intValue() == 0) {
                    baseFeedLoader.getDispatcher().c(0, 1, 1);
                }
            }
            if (x0VarMerge.f102199b > 0) {
                this.this$0.getDispatcher().d(i17, x0VarMerge.f102199b);
            }
        }
        return x0VarMerge;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.a0
    public void mergeInit(IResponse<r0> response, di5.l lVar) {
        kotlin.jvm.internal.o.g(response, "response");
        if (response.getIncrementList() == null) {
            response.setIncrementList(ph5.p0.f327427d);
        }
        String f113903f = this.this$0.getF113903f();
        StringBuilder sb6 = new StringBuilder("initData dataFetch.initData ");
        List<T> incrementList = response.getIncrementList();
        sb6.append(incrementList != 0 ? Integer.valueOf(incrementList.size()) : null);
        m2.j(f113903f, sb6.toString(), null);
        BaseFeedLoader<r0> baseFeedLoader = this.this$0;
        baseFeedLoader.checkIsNeedUiThread(this.runUiThread, new c(baseFeedLoader, response, lVar));
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.a0
    public void mergeInsert(IResponse<r0> response, di5.l lVar) {
        kotlin.jvm.internal.o.g(response, "response");
        q3 q3Var = new q3(2);
        q3Var.f352594g = true;
        q3Var.f352593f = true;
        b1 b1Var = new b1(8, response.getIncrementList(), false, null, 12, null);
        b1Var.f102098d = response.getRequest();
        this.this$0.checkIsNeedUiThread(this.runUiThread, new d(this, b1Var, q3Var, lVar, response));
    }

    public final x0 mergeInsertData(List<r0> newList, int i16) {
        kotlin.jvm.internal.o.g(newList, "newList");
        LinkedList linkedList = new LinkedList();
        BaseFeedLoader<r0> baseFeedLoader = this.this$0;
        Iterator<T> it = newList.iterator();
        while (true) {
            if (!it.hasNext()) {
                m2.j(this.this$0.getF113903f(), "mergeInsertData startIndex = " + i16 + ", incrementSize: " + linkedList.size(), null);
                this.this$0.getDataList().addAll(i16, linkedList);
                return new x0(i16, linkedList.size(), new LinkedList(), true, false);
            }
            r0 r0Var = (r0) it.next();
            Iterator<r0> it5 = baseFeedLoader.getDataList().iterator();
            int i17 = 0;
            while (true) {
                if (!it5.hasNext()) {
                    i17 = -1;
                    break;
                }
                if (it5.next().d(r0Var) == 0) {
                    break;
                }
                i17++;
            }
            Integer numValueOf = Integer.valueOf(i17);
            Integer num = numValueOf.intValue() == -1 ? numValueOf : null;
            if (num != null) {
                num.intValue();
                linkedList.add(r0Var);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.a0
    public void mergeInsertSpecifiedLocation(IResponse<r0> response, w0 data, di5.l lVar) {
        kotlin.jvm.internal.o.g(response, "response");
        kotlin.jvm.internal.o.g(data, "data");
        q3 q3Var = new q3(2);
        q3Var.f352594g = true;
        q3Var.f352593f = true;
        List<T> incrementList = response.getIncrementList();
        if (incrementList != 0) {
            ah0.v.V(new e(this, data, incrementList, this.this$0, q3Var, lVar, response));
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.a0
    public void mergeLoadMore(IResponse response, di5.l lVar) {
        kotlin.jvm.internal.o.g(response, "response");
        q3 q3Var = new q3(1);
        List incrementList = response.getIncrementList();
        q3Var.f352594g = incrementList != null ? incrementList.isEmpty() : true;
        q3Var.f352593f = response.getHasMore();
        b1 b1Var = new b1(response.getHasMore() ? 1 : 5, response.getIncrementList(), false, null, 12, null);
        BaseFeedLoader<r0> baseFeedLoader = this.this$0;
        baseFeedLoader.checkIsNeedUiThread(this.runUiThread, new f(this, b1Var, q3Var, baseFeedLoader, lVar, response));
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.a0
    public void mergeRefresh(IResponse response, di5.l lVar) {
        kotlin.jvm.internal.o.g(response, "response");
        q3 q3Var = new q3(0);
        b1 b1Var = new b1(response.getHasMore() ? 2 : 6, response.getIncrementList(), false, null, 12, null);
        BaseFeedLoader<r0> baseFeedLoader = this.this$0;
        baseFeedLoader.checkIsNeedUiThread(this.runUiThread, new g(this, b1Var, q3Var, lVar, response, baseFeedLoader));
    }

    public boolean onDataReplace(r0 feed, int i16) {
        kotlin.jvm.internal.o.g(feed, "feed");
        return false;
    }

    public final void printList(String tag, int i16, List<r0> mmlist) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(mmlist, "mmlist");
        if (getDEBUG()) {
            BaseFeedLoader<r0> baseFeedLoader = this.this$0;
            int i17 = 0;
            for (Object obj : mmlist) {
                int i18 = i17 + 1;
                if (i17 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                m2.j(baseFeedLoader.getF113903f(), tag + " index " + i17 + " cmd:" + b1.f102094e.a(i16) + ' ' + ((r0) obj), null);
                i17 = i18;
            }
        }
    }

    public boolean sameFeed(r0 existFeed, r0 compareFeed) {
        kotlin.jvm.internal.o.g(existFeed, "existFeed");
        kotlin.jvm.internal.o.g(compareFeed, "compareFeed");
        return false;
    }

    public /* synthetic */ h(BaseFeedLoader baseFeedLoader, boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        this(baseFeedLoader, (i16 & 1) != 0 ? true : z16);
    }
}
