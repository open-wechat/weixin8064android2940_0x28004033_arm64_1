package com.tencent.mm.plugin.finder.service;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import pp2.q8;
import pp2.r8;
import wq4.q04;

/* loaded from: classes2.dex */
public final class c2 implements r8 {

    /* renamed from: b */
    public q8 f118573b;

    /* renamed from: a */
    public final oh5.g f118572a = oh5.h.a(new b2(this));

    /* renamed from: c */
    public final ConcurrentHashMap f118574c = new ConcurrentHashMap();

    public void a(int i16, List feeds, int i17) {
        String string;
        kotlin.jvm.internal.o.g(feeds, "feeds");
        ArrayList arrayList = new ArrayList(ph5.d0.q(feeds, 10));
        Iterator it = feeds.iterator();
        while (it.hasNext()) {
            FinderItem finderItemA = FinderItem.Companion.a((FinderObject) it.next(), 0);
            sf2.r1 r1Var = new sf2.r1(finderItemA);
            ConcurrentHashMap concurrentHashMap = this.f118574c;
            Long lValueOf = Long.valueOf(r1Var.getItemId());
            q04 q04Var = (q04) ph5.n0.X(finderItemA.getMediaList());
            if (q04Var == null || (string = q04Var.getString(9)) == null) {
                string = "";
            }
            concurrentHashMap.put(lValueOf, string);
            arrayList.add(new oh5.l(r1Var, r1Var.getFeedObject().getMediaList()));
        }
        oh5.l lVar = (oh5.l) ph5.n0.X(arrayList);
        if (lVar != null) {
            ((z1) ((oh5.n) this.f118572a).getValue()).f(new s64.b(1, -1, i16, 4, 0L, null, i17, 48, null), FeedData.Companion.a((BaseFinderFeed) lVar.f319907d), ph5.n0.T0(arrayList), 0);
        }
    }
}
