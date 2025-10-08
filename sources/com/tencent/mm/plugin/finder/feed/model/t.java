package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes2.dex */
public final class t implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ FinderColumnFeedListLoader f102471d;

    public t(FinderColumnFeedListLoader finderColumnFeedListLoader) {
        this.f102471d = finderColumnFeedListLoader;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        DataBuffer dataBuffer = (DataBuffer) obj;
        FinderColumnFeedListLoader finderColumnFeedListLoader = this.f102471d;
        kotlin.jvm.internal.o.d(dataBuffer);
        synchronized (finderColumnFeedListLoader.f101529e) {
            ArrayList dataList = finderColumnFeedListLoader.getDataList();
            ArrayList arrayList = new ArrayList(ph5.d0.q(dataList, 10));
            Iterator it = dataList.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(((sf2.j5) it.next()).getItemId()));
            }
            Set setV0 = ph5.n0.V0(arrayList);
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it5 = dataBuffer.iterator();
            while (it5.hasNext()) {
                Object next = it5.next();
                if (!setV0.contains(Long.valueOf(((sf2.j5) next).getItemId()))) {
                    arrayList2.add(next);
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j(finderColumnFeedListLoader.getF116508d(), "FinderGlobalVMStore getViewModel mergeExternalData:" + finderColumnFeedListLoader.f101528d, null);
            to2.s sVar = (to2.s) to2.d0.f366182a.a(finderColumnFeedListLoader.f101528d, to2.s.class, null);
            if (sVar != null) {
                if (sVar.f366364m) {
                    v vVar = new v(0, 0, "", false, 8, null);
                    vVar.setIncrementList(null);
                    vVar.setHasMore(false);
                    finderColumnFeedListLoader.onFetchDone(vVar);
                } else if (!arrayList2.isEmpty()) {
                    int size = finderColumnFeedListLoader.getDataList().size();
                    finderColumnFeedListLoader.getDataList().addAll(arrayList2);
                    int size2 = arrayList2.size();
                    v vVar2 = new v(0, 0, "", false, 8, null);
                    vVar2.setIncrementList(finderColumnFeedListLoader.getDataList().subList(size, size2 + size));
                    vVar2.setHasMore(true);
                    finderColumnFeedListLoader.onFetchDone(vVar2);
                }
            }
        }
    }
}
