package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import wq4.al2;
import wq4.w74;

/* loaded from: classes2.dex */
public final class z1 extends c75.p {

    /* renamed from: a */
    public final /* synthetic */ al2 f105352a;

    /* renamed from: b */
    public final /* synthetic */ di5.l f105353b;

    /* renamed from: c */
    public final /* synthetic */ di5.l f105354c;

    public z1(al2 al2Var, di5.l lVar, di5.l lVar2) {
        this.f105352a = al2Var;
        this.f105353b = lVar;
        this.f105354c = lVar2;
    }

    @Override // c75.p
    public void b(Set recordsSet) {
        kotlin.jvm.internal.o.g(recordsSet, "recordsSet");
        StringBuilder sb6 = new StringBuilder("onExposeTimeRecorded: size = ");
        sb6.append(recordsSet.size());
        sb6.append(", commentScene=");
        al2 al2Var = this.f105352a;
        sb6.append(al2Var.getInteger(5));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderBaseGridFeedUIContract.ViewCallback", sb6.toString(), null);
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        Iterator it = recordsSet.iterator();
        while (it.hasNext()) {
            c75.j jVar = (c75.j) it.next();
            if (jVar.f20381a instanceof BaseFinderFeed) {
                w74 w74Var = new w74();
                c75.c cVar = jVar.f20381a;
                kotlin.jvm.internal.o.e(cVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.BaseFinderFeed");
                BaseFinderFeed baseFinderFeed = (BaseFinderFeed) cVar;
                linkedList2.add(baseFinderFeed);
                w74Var.set(0, Long.valueOf(baseFinderFeed.getItemId()));
                w74Var.set(6, Integer.valueOf(jVar.f20385e));
                sf2.c3.f355288d.f(w74Var, al2Var.getInteger(5), al2Var.getInteger(7));
                w74Var.set(5, Integer.valueOf((int) jVar.f20384d));
                w74Var.set(4, ((fk2.f3) bv4.n0.c(fk2.f3.class)).Md(baseFinderFeed.getItemId(), al2Var.getInteger(5)));
                linkedList.add(w74Var);
                di5.l lVar = this.f105353b;
                if (lVar != null) {
                    lVar.invoke(jVar);
                }
                al2Var.getInteger(5);
                baseFinderFeed.getFeedObject().getFeedObject().getNickname();
                ah0.v.t(baseFinderFeed.getItemId());
            }
        }
        sf2.c3.f355288d.e(linkedList, linkedList2, al2Var, -1);
    }

    @Override // c75.p
    public void c(c75.j item) {
        kotlin.jvm.internal.o.g(item, "item");
        c75.c cVar = item.f20381a;
        if (cVar instanceof BaseFinderFeed) {
            kotlin.jvm.internal.o.e(cVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.BaseFinderFeed");
            BaseFinderFeed baseFinderFeed = (BaseFinderFeed) cVar;
            al2 al2Var = this.f105352a;
            al2Var.getInteger(5);
            baseFinderFeed.getFeedObject().getFeedObject().getNickname();
            ah0.v.t(baseFinderFeed.getItemId());
            w74 w74Var = new w74();
            w74Var.set(0, Long.valueOf(baseFinderFeed.getItemId()));
            w74Var.set(6, Integer.valueOf(item.f20385e));
            w74Var.set(4, ((fk2.f3) bv4.n0.c(fk2.f3.class)).Md(baseFinderFeed.getItemId(), al2Var.getInteger(5)));
            w74Var.set(11, 1);
            di5.l lVar = this.f105354c;
            if (lVar != null) {
                lVar.invoke(item);
            }
            sf2.c3 c3Var = sf2.c3.f355288d;
            LinkedList linkedList = new LinkedList();
            linkedList.add(w74Var);
            c3Var.d(linkedList);
        }
    }
}
