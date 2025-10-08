package com.tencent.mm.plugin.finder.nearby.video;

import com.tencent.mm.autogen.events.FinderFluentSwitchInterceptEvent;
import com.tencent.mm.plugin.finder.feed.model.internal.n0;
import com.tencent.mm.sdk.platformtools.m2;
import g32.k3;
import j42.i0;
import java.util.LinkedList;
import wq4.al2;

/* loaded from: classes2.dex */
public final class g implements k3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f115255d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f115256e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ NearbyVideoFeedLoader f115257f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ n0 f115258g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ pj0.r f115259h;

    public g(j jVar, Object obj, NearbyVideoFeedLoader nearbyVideoFeedLoader, n0 n0Var, pj0.r rVar) {
        this.f115255d = jVar;
        this.f115256e = obj;
        this.f115257f = nearbyVideoFeedLoader;
        this.f115258g = n0Var;
        this.f115259h = rVar;
    }

    @Override // g32.k3
    public void a(com.tencent.mm.plugin.finder.feed.model.e info, int i16) {
        kotlin.jvm.internal.o.g(info, "info");
        boolean z16 = info.f101930h != 0;
        String tag = this.f115255d.getTAG();
        StringBuilder sb6 = new StringBuilder("[call] onFetchDone... pullType=");
        sb6.append(i16);
        sb6.append(", isPreloadMore=false hasMore:");
        ((k) this.f115256e).getClass();
        sb6.append(z16);
        sb6.append("  list:");
        LinkedList linkedList = info.f101927e;
        sb6.append(i0.o(linkedList));
        m2.j(tag, sb6.toString(), null);
        l lVar = new l(info.f101923a, info.f101924b, info.f101925c, null, 8, null);
        lVar.setIncrementList(linkedList);
        lVar.setPullType(i16);
        lVar.setHasMore(z16);
        lVar.setNeedClear(info.f101931i);
        qh2.v vVar = qh2.v.f337103a;
        NearbyVideoFeedLoader nearbyVideoFeedLoader = this.f115257f;
        al2 contextObj = nearbyVideoFeedLoader.getContextObj();
        vVar.h(contextObj != null ? contextObj.getInteger(5) : -1, linkedList);
        this.f115258g.onFetchDone(lVar);
        this.f115259h.b(pj0.u.f327774f);
        int i17 = NearbyVideoFeedLoader.f115228g;
        nearbyVideoFeedLoader.getClass();
        if (1 == lVar.getPullType() || lVar.getPullType() == 0) {
            FinderFluentSwitchInterceptEvent finderFluentSwitchInterceptEvent = new FinderFluentSwitchInterceptEvent();
            finderFluentSwitchInterceptEvent.f51624g.f213139a = true;
            m2.j("Finder.NearbyLivePresenter", "handleFluentSwitch intercept exit", null);
            finderFluentSwitchInterceptEvent.e();
        }
    }
}
