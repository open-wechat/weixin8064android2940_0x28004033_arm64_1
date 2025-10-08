package com.tencent.mm.plugin.finder.nearby.video;

import bv4.n0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.a20;
import fk2.f3;
import java.util.LinkedList;
import sf2.c3;
import sf2.r1;
import wq4.w74;

/* loaded from: classes9.dex */
public final class w extends c75.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f115288a;

    public w(d0 d0Var) {
        this.f115288a = d0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0117 A[SYNTHETIC] */
    @Override // c75.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(java.util.Set r18) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.nearby.video.w.b(java.util.Set):void");
    }

    @Override // c75.p
    public void c(c75.j item) {
        kotlin.jvm.internal.o.g(item, "item");
        c75.c cVar = item.f20381a;
        boolean z16 = cVar instanceof r1;
        d0 d0Var = this.f115288a;
        if (z16) {
            w74 w74Var = new w74();
            kotlin.jvm.internal.o.e(cVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.FinderFeedVideo");
            r1 r1Var = (r1) cVar;
            w74Var.set(0, Long.valueOf(r1Var.getItemId()));
            w74Var.set(5, Integer.valueOf((int) item.f20382b));
            c3.f355288d.f(w74Var, d0Var.f115240f.getCommentScene(), -1);
            ((LinkedList) qh2.v.f337103a.a(d0Var.f115240f.getCommentScene())).add(w74Var);
            w74Var.getLong(0);
            r1Var.getFeedObject().getFeedObject().getNickname();
        } else if (cVar instanceof BaseFinderFeed) {
            kotlin.jvm.internal.o.e(cVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.BaseFinderFeed");
            BaseFinderFeed baseFinderFeed = (BaseFinderFeed) cVar;
            d0Var.a().getInteger(5);
            baseFinderFeed.getFeedObject().getFeedObject().getNickname();
            ah0.v.t(baseFinderFeed.getItemId());
            w74 w74Var2 = new w74();
            w74Var2.set(0, Long.valueOf(baseFinderFeed.getItemId()));
            w74Var2.set(6, Integer.valueOf(item.f20385e));
            w74Var2.set(4, ((f3) n0.c(f3.class)).Md(baseFinderFeed.getItemId(), d0Var.a().getInteger(5)));
            w74Var2.set(11, 1);
            c3 c3Var = c3.f355288d;
            LinkedList linkedList = new LinkedList();
            linkedList.add(w74Var2);
            c3Var.d(linkedList);
        }
        if (((Number) a20.f118939a.d0().p()).intValue() == 1) {
            d0Var.f115246o.d(item, d0Var.a());
        }
    }
}
