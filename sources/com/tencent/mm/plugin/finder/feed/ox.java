package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.Collection;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class ox implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yx f102821d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f102822e;

    public ox(yx yxVar, long j16) {
        this.f102821d = yxVar;
        this.f102822e = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Collection listOfType = this.f102821d.C.getListOfType(BaseFinderFeed.class);
        LinkedList<oh5.l> linkedList = new LinkedList();
        long j16 = this.f102822e;
        synchronized (listOfType) {
            int i16 = 0;
            for (Object obj : listOfType) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                BaseFinderFeed baseFinderFeed = (BaseFinderFeed) obj;
                if ((baseFinderFeed instanceof BaseFinderFeed) && baseFinderFeed.getFeedObject().getId() == j16) {
                    linkedList.add(0, new oh5.l(Integer.valueOf(i16), baseFinderFeed));
                }
                i16 = i17;
            }
        }
        yx yxVar = this.f102821d;
        for (oh5.l lVar : linkedList) {
            yxVar.C.getDataListJustForAdapter().remove(lVar.f319908e);
            ((qu) yxVar.G).onItemRangeRemoved(((Number) lVar.f319907d).intValue(), 1);
        }
    }
}
