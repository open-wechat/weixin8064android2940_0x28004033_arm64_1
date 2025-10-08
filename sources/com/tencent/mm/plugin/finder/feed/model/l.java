package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h42.a f102254d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f102255e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n f102256f;

    public l(h42.a aVar, LinkedList linkedList, n nVar) {
        this.f102254d = aVar;
        this.f102255e = linkedList;
        this.f102256f = nVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        boolean z16;
        int i16 = ((h42.s) this.f102254d).f258967f;
        StringBuilder sb6 = new StringBuilder("onScrollEvent:");
        sb6.append(this.f102254d);
        sb6.append(" type: ");
        sb6.append(((h42.s) this.f102254d).f258965d);
        sb6.append(" firstItemPos:");
        sb6.append(i16);
        sb6.append(" lastItemPos:");
        sb6.append(i16 + 5);
        sb6.append(" feeds.size: ");
        LinkedList linkedList = this.f102255e;
        sb6.append(linkedList != null ? Integer.valueOf(linkedList.size()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.AdInfoPreLoader", sb6.toString(), null);
        n nVar = this.f102256f;
        LinkedList linkedList2 = this.f102255e;
        synchronized (nVar) {
            if (linkedList2 != null) {
                try {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : linkedList2) {
                        if (obj instanceof BaseFinderFeed) {
                            arrayList2.add(obj);
                        }
                    }
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        BaseFinderFeed baseFinderFeed = (BaseFinderFeed) next;
                        long expectId = baseFinderFeed.getFeedObject().getExpectId();
                        int adFlag = baseFinderFeed.getFeedObject().getFeedObject().getAdFlag();
                        int i17 = nVar.f102326o;
                        boolean z17 = (adFlag & i17) == i17;
                        boolean zContains = z17 ? nVar.f102325n.contains(Long.valueOf(expectId)) : false;
                        long expectId2 = baseFinderFeed.getFeedObject().getExpectId();
                        String objectNonceId = baseFinderFeed.getFeedObject().getObjectNonceId();
                        if (expectId2 == 0 || com.tencent.mm.sdk.platformtools.x8.K0(objectNonceId)) {
                            com.tencent.mm.sdk.platformtools.m2.j("Finder.AdInfoPreLoader", "requestLoad block", null);
                            z16 = false;
                        } else {
                            z16 = true;
                        }
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.AdInfoPreLoader", "scrollRequest id" + ah0.v.t(expectId) + " adType:" + adFlag + " isAdType:" + z17 + " isFilter: " + z16 + " isInCache:" + zContains, null);
                        if (z17 && z16 && !zContains) {
                            arrayList3.add(next);
                        }
                    }
                    arrayList = new ArrayList(ph5.d0.q(arrayList3, 10));
                    Iterator it5 = arrayList3.iterator();
                    while (it5.hasNext()) {
                        BaseFinderFeed baseFinderFeed2 = (BaseFinderFeed) it5.next();
                        arrayList.add(new oh5.l(Long.valueOf(baseFinderFeed2.getFeedObject().getExpectId()), baseFinderFeed2.getFeedObject().getObjectNonceId()));
                    }
                } catch (Throwable th6) {
                    throw th6;
                }
            } else {
                arrayList = null;
            }
            StringBuilder sb7 = new StringBuilder();
            sb7.append("requestIds ");
            sb7.append(arrayList != null ? Integer.valueOf(arrayList.size()) : null);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.AdInfoPreLoader", sb7.toString(), null);
            if (arrayList != null) {
                if (!(!arrayList.isEmpty())) {
                    arrayList = null;
                }
                if (arrayList != null) {
                    nVar.f().removeMessages(1000);
                    nVar.f().sendMessage(nVar.f().obtainMessage(1000, arrayList));
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.AdInfoPreLoader", "scrollRequest commentScene:" + nVar.e(), null);
            ((y42.i0) ((oh5.n) nVar.f102318d).getValue()).R3(linkedList2, nVar.e());
        }
    }
}
