package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes2.dex */
public final class f4 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveRelatedFeedColumnLoader f101993d;

    public f4(FinderLiveRelatedFeedColumnLoader finderLiveRelatedFeedColumnLoader) {
        this.f101993d = finderLiveRelatedFeedColumnLoader;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Iterable iterable;
        List list;
        List list2;
        DataBuffer dataBuffer = (DataBuffer) obj;
        FinderLiveRelatedFeedColumnLoader finderLiveRelatedFeedColumnLoader = this.f101993d;
        kotlin.jvm.internal.o.d(dataBuffer);
        synchronized (finderLiveRelatedFeedColumnLoader.f101633o) {
            di5.a aVar = finderLiveRelatedFeedColumnLoader.f105846e;
            if (aVar == null || (iterable = (List) aVar.invoke()) == null) {
                iterable = ph5.p0.f327427d;
            }
            ArrayList arrayList = new ArrayList(ph5.d0.q(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(((xd2.m) it.next()).f422690d.f64551s));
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
            List listB = finderLiveRelatedFeedColumnLoader.b(arrayList2);
            com.tencent.mm.sdk.platformtools.m2.j(finderLiveRelatedFeedColumnLoader.getF116508d(), "FinderGlobalVMStore getViewModel mergeExternalData:" + finderLiveRelatedFeedColumnLoader.f101632n, null);
            to2.s sVar = (to2.s) to2.d0.f366182a.a(finderLiveRelatedFeedColumnLoader.f101632n, to2.s.class, null);
            if (sVar != null) {
                boolean z16 = true;
                if (!((ArrayList) listB).isEmpty()) {
                    di5.a aVar2 = finderLiveRelatedFeedColumnLoader.f105846e;
                    if (aVar2 == null || (list = (List) aVar2.invoke()) == null) {
                        list = ph5.p0.f327427d;
                    }
                    int size = list.size();
                    int size2 = ((ArrayList) listB).size();
                    if (sVar.f366364m) {
                        z16 = false;
                    }
                    i4 i4Var = new i4(0, 0, "", false, 8, null);
                    di5.a aVar3 = finderLiveRelatedFeedColumnLoader.f105846e;
                    if (aVar3 == null || (list2 = (List) aVar3.invoke()) == null) {
                        list2 = ph5.p0.f327427d;
                    }
                    i4Var.setIncrementList(new ArrayList(list2.subList(size, size2 + size)));
                    i4Var.setHasMore(z16);
                    finderLiveRelatedFeedColumnLoader.onFetchDone(i4Var);
                } else {
                    i4 i4Var2 = new i4(0, 0, "", false, 8, null);
                    i4Var2.setIncrementList(null);
                    i4Var2.setHasMore(false);
                    finderLiveRelatedFeedColumnLoader.onFetchDone(i4Var2);
                }
            }
        }
    }
}
