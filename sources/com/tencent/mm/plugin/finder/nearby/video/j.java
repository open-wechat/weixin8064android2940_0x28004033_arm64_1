package com.tencent.mm.plugin.finder.nearby.video;

import android.os.SystemClock;
import bv4.n0;
import cl2.e0;
import com.tencent.mm.plugin.finder.feed.model.internal.m0;
import com.tencent.mm.plugin.finder.feed.model.internal.p0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import fk2.f3;
import fk2.l1;
import fk2.p1;
import g32.k3;
import j42.i0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import sf2.j5;
import to2.l2;
import to2.q2;
import to2.w1;
import wq4.al2;

/* loaded from: classes2.dex */
public final class j extends p0 implements c65.b, k3 {

    /* renamed from: d */
    public final f f115266d;

    /* renamed from: e */
    public final m0 f115267e;

    /* renamed from: f */
    public pj0.t f115268f;

    /* renamed from: g */
    public final /* synthetic */ NearbyVideoFeedLoader f115269g;

    public j(NearbyVideoFeedLoader nearbyVideoFeedLoader, f streamFetcher, m0 scene) {
        kotlin.jvm.internal.o.g(streamFetcher, "streamFetcher");
        kotlin.jvm.internal.o.g(scene, "scene");
        this.f115269g = nearbyVideoFeedLoader;
        this.f115266d = streamFetcher;
        this.f115267e = scene;
    }

    @Override // g32.k3
    public void a(com.tencent.mm.plugin.finder.feed.model.e info, int i16) {
        kotlin.jvm.internal.o.g(info, "info");
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void alive() {
        super.alive();
        if (this.f115267e == m0.f102156g) {
            pj0.t tVar = (pj0.t) ((oh5.n) ((w6) n0.c(w6.class)).S).getValue();
            this.f115268f = tVar;
            if (tVar != null) {
                tVar.d();
                return;
            }
            return;
        }
        pj0.t tVar2 = new pj0.t("SingleExecutor#TabType=" + this.f115266d.f115251g);
        tVar2.e();
        this.f115268f = tVar2;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void dead() {
        super.dead();
        pj0.t tVar = this.f115268f;
        if (tVar != null) {
            tVar.reset();
        }
        this.f115268f = null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetch(Object obj, com.tencent.mm.plugin.finder.feed.model.internal.n0 callback, boolean z16) {
        kotlin.jvm.internal.o.g(callback, "callback");
        if (obj instanceof k) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            pj0.t tVar = this.f115268f;
            if (tVar != null) {
                tVar.b(new pj0.r(new i(this, obj, jUptimeMillis, callback, this.f115269g), null, 2, null));
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetchInit(com.tencent.mm.plugin.finder.feed.model.internal.n0 callback) {
        Iterator it;
        kotlin.jvm.internal.o.g(callback, "callback");
        LinkedList linkedList = new LinkedList();
        d05.u uVar = d05.u.f207372a;
        q2 q2Var = (q2) uVar.e(w6.class).a(q2.class);
        m0 m0Var = this.f115267e;
        l2 l2VarB3 = q2Var.B3(m0Var.f102173d);
        boolean zIsEmpty = l2VarB3.f366287b.isEmpty();
        NearbyVideoFeedLoader nearbyVideoFeedLoader = this.f115269g;
        if (zIsEmpty) {
            List listI = cl2.d0.i(e0.f24667a, nearbyVideoFeedLoader.getPageName(), null, 2, null);
            Iterator it5 = listI.iterator();
            while (it5.hasNext()) {
                j5 j5Var = (j5) it5.next();
                if (j5Var instanceof BaseFinderFeed) {
                    al2 contextObj = nearbyVideoFeedLoader.getContextObj();
                    if (contextObj != null) {
                        bv4.m mVarC = n0.c(f3.class);
                        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                        it = it5;
                        ((f3) mVarC).se(((BaseFinderFeed) j5Var).getFeedObject().getFeedObject(), contextObj.getInteger(5), null);
                    } else {
                        it = it5;
                    }
                    for (BaseFinderFeed baseFinderFeed : ((BaseFinderFeed) j5Var).getFeedObject().getFoldedFeedList()) {
                        bv4.m mVarC2 = n0.c(f3.class);
                        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                        ((f3) mVarC2).se(baseFinderFeed.getFeedObject().getFeedObject(), 14, null);
                    }
                } else {
                    it = it5;
                }
                it5 = it;
            }
            al2 contextObj2 = nearbyVideoFeedLoader.getContextObj();
            if (contextObj2 != null) {
                cl2.k kVar = cl2.k.f24702a;
                int integer = contextObj2.getInteger(5);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listI) {
                    if (((j5) obj) instanceof BaseFinderFeed) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
                Iterator it6 = arrayList.iterator();
                while (it6.hasNext()) {
                    j5 j5Var2 = (j5) it6.next();
                    kotlin.jvm.internal.o.e(j5Var2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.BaseFinderFeed");
                    arrayList2.add(((BaseFinderFeed) j5Var2).getFeedObject().getFeedObject());
                }
                kVar.a(integer, arrayList2);
            }
            linkedList.addAll(listI);
            al2 contextObj3 = nearbyVideoFeedLoader.getContextObj();
            if (contextObj3 != null) {
                ((w1) uVar.e(w6.class).a(w1.class)).A3(contextObj3.getInteger(5), j42.a0.d(linkedList, BaseFinderFeed.class));
            }
        } else {
            linkedList.addAll(l2VarB3.f366287b);
        }
        p1 p1Var = p1.f230543a;
        f fVar = this.f115266d;
        int i16 = fVar.f115251g;
        int i17 = !linkedList.isEmpty() ? 1 : 0;
        l1 l1VarE = p1Var.e(i16);
        if (l1VarE != null) {
            l1VarE.V = i17;
        }
        j5 j5Var3 = (j5) ph5.n0.X(linkedList);
        String tag = getTAG();
        StringBuilder sb6 = new StringBuilder("fetchInit tabType=");
        sb6.append(fVar.f115251g);
        sb6.append(" callInitData scene=");
        sb6.append(m0Var);
        sb6.append(", contextObj=");
        sb6.append(nearbyVideoFeedLoader.getContextObj() == null);
        sb6.append(" list first=");
        sb6.append(j5Var3 instanceof BaseFinderFeed ? ((BaseFinderFeed) j5Var3).getFeedObject().getNickName() : "");
        sb6.append(" => ");
        j5 j5Var4 = (j5) ph5.n0.X(linkedList);
        sb6.append(ah0.v.t(j5Var4 != null ? j5Var4.getItemId() : 0L));
        m2.j(tag, sb6.toString(), null);
        l lVar = new l(0, 0, "", null, 8, null);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : linkedList) {
            j5 j5Var5 = (j5) obj2;
            if (j5Var5 instanceof BaseFinderFeed ? i0.x(((BaseFinderFeed) j5Var5).getFeedObject().getFeedObject()) : true) {
                arrayList3.add(obj2);
            }
        }
        lVar.setIncrementList(arrayList3);
        lVar.setPullType(1000);
        callback.onFetchDone(lVar);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetchLoadMore(com.tencent.mm.plugin.finder.feed.model.internal.n0 callback, boolean z16) {
        kotlin.jvm.internal.o.g(callback, "callback");
        fetch(new k(2, null, 2, null), callback, z16);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetchRefresh(com.tencent.mm.plugin.finder.feed.model.internal.n0 callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        NearbyVideoFeedLoader nearbyVideoFeedLoader = this.f115269g;
        int i16 = nearbyVideoFeedLoader.f115230e;
        k kVar = new k(i16, null, 2, null);
        kVar.f115270a = i16;
        if (i16 == 0) {
            nearbyVideoFeedLoader.f115230e = 1;
        }
        m2.j(getTAG(), "[requestRefresh] pullType=" + kVar.f115270a + "  hasPrefetch=false needToRefreshForPrefetch=false", null);
        p0.fetch$default(this, kVar, callback, false, 4, null);
    }

    @Override // c65.b
    public void keep(c65.a aVar) {
    }
}
