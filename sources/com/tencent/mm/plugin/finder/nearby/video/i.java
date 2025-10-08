package com.tencent.mm.plugin.finder.nearby.video;

import com.tencent.mm.plugin.finder.feed.model.internal.n0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import g32.d3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import oh5.f0;
import rg0.j1;
import wq4.al2;

/* loaded from: classes2.dex */
public final class i extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f115262d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f115263e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n0 f115264f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ NearbyVideoFeedLoader f115265g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, Object obj, long j16, n0 n0Var, NearbyVideoFeedLoader nearbyVideoFeedLoader) {
        super(1);
        this.f115262d = jVar;
        this.f115263e = obj;
        this.f115264f = n0Var;
        this.f115265g = nearbyVideoFeedLoader;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        pj0.r task = (pj0.r) obj;
        kotlin.jvm.internal.o.g(task, "task");
        String tag = this.f115262d.getTAG();
        StringBuilder sb6 = new StringBuilder("[call] hasPrefetch=false needToRefreshForPrefetch=false pullType=");
        ((k) this.f115263e).getClass();
        ((k) this.f115263e).getClass();
        sb6.append(((k) this.f115263e).f115270a);
        ArrayList arrayList = null;
        m2.j(tag, sb6.toString(), null);
        ((k) this.f115263e).getClass();
        j jVar = this.f115262d;
        f fVar = jVar.f115266d;
        Object obj2 = this.f115263e;
        g gVar = new g(jVar, obj2, this.f115265g, this.f115264f, task);
        int i16 = ((k) obj2).f115270a;
        h hVar = new h(jVar, task);
        List list = ((k) obj2).f115271b;
        fVar.getClass();
        m2.j("Finder.NearbyVideoFeedFetcher", "[fetch] pullType=" + i16 + " tabType=" + fVar.f115251g + " isPreloadMore=false, isGetHistory=" + fVar.f115254m, null);
        c cVar = new c(gVar);
        if (i16 == 0 || i16 == 1) {
            fVar.f115254m = false;
        }
        if (i16 == 0) {
            j1.u().d().x(j42.y.c(fVar.f115251g), null);
        }
        Object objM = j1.u().d().m(j42.y.c(fVar.f115251g), "");
        kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.String");
        com.tencent.mm.protobuf.g gVarB = com.tencent.mm.protobuf.g.b(x8.h((String) objM));
        m2.j("Finder.NearbyVideoFeedFetcher", "[innerFetch] use tabType=" + fVar.f115251g + " lastBuffer:" + gVarB, null);
        int i17 = fVar.f115251g;
        al2 al2Var = fVar.f115252h;
        if (list != null) {
            arrayList = new ArrayList(ph5.d0.q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((BaseFinderFeed) it.next()).getFeedObject().getFeedObject());
            }
        }
        d3 d3Var = new d3(i17, i16, gVarB, al2Var, arrayList, false, false, false, 0, false, null, null, null, 8160, null);
        d3Var.e(new i32.a(), 0);
        d3Var.e(new i32.i(), 1);
        d3Var.e(new i32.e(), 2);
        c65.c keeper = fVar.f115253i;
        kotlin.jvm.internal.o.g(keeper, "keeper");
        d3Var.f235417v = keeper;
        d3Var.f235415t = new d(fVar, hVar);
        d3Var.f235414s = new e(i16, fVar, true, cVar);
        d3Var.i();
        return f0.f319900a;
    }
}
