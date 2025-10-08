package bg2;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.nearby.live.NearbyLiveFeedLoader;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import fk2.f3;
import java.util.LinkedList;
import sf2.j5;
import to2.l2;
import to2.q2;
import wq4.al2;
import wq4.i52;

/* loaded from: classes2.dex */
public final class k extends com.tencent.mm.plugin.finder.feed.model.internal.p0 {

    /* renamed from: d */
    public pj0.t f15543d;

    /* renamed from: e */
    public f f15544e;

    /* renamed from: f */
    public final /* synthetic */ NearbyLiveFeedLoader f15545f;

    public k(NearbyLiveFeedLoader nearbyLiveFeedLoader) {
        this.f15545f = nearbyLiveFeedLoader;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void alive() {
        super.alive();
        this.f15544e = new f(this.f15545f.getContextObj());
        pj0.t tVar = new pj0.t("FinderFollowTlSingleExecutor");
        tVar.e();
        this.f15543d = tVar;
    }

    public final void b(String invokeSource) {
        kotlin.jvm.internal.o.g(invokeSource, "invokeSource");
        pj0.t tVar = this.f15543d;
        String strValueOf = String.valueOf(tVar != null ? Integer.valueOf(tVar.f327770f) : null);
        pj0.t tVar2 = this.f15543d;
        if (tVar2 != null) {
            tVar2.reset();
        }
        String tag = getTAG();
        StringBuilder sb6 = new StringBuilder("reset ");
        sb6.append(invokeSource);
        sb6.append(" before toke:");
        sb6.append(strValueOf);
        sb6.append(" after toke:");
        pj0.t tVar3 = this.f15543d;
        sb6.append(tVar3 != null ? Integer.valueOf(tVar3.f327770f) : null);
        m2.j(tag, sb6.toString(), null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void dead() {
        c65.c cVar;
        super.dead();
        f fVar = this.f15544e;
        if (fVar != null && (cVar = fVar.f15510h) != null) {
            cVar.dead();
        }
        f fVar2 = this.f15544e;
        if (fVar2 != null) {
            fVar2.f15511i = null;
        }
        pj0.t tVar = this.f15543d;
        if (tVar != null) {
            tVar.reset();
        }
        this.f15543d = null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetch(Object obj, com.tencent.mm.plugin.finder.feed.model.internal.n0 callback, boolean z16) {
        pj0.t tVar;
        kotlin.jvm.internal.o.g(callback, "callback");
        if (!(obj instanceof l) || (tVar = this.f15543d) == null) {
            return;
        }
        tVar.b(new pj0.r(new i(this, obj, this.f15545f, callback), null, 2, null));
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetchInit(com.tencent.mm.plugin.finder.feed.model.internal.n0 callback) {
        al2 contextObj;
        NearbyLiveFeedLoader nearbyLiveFeedLoader = this.f15545f;
        kotlin.jvm.internal.o.g(callback, "callback");
        LinkedList<j5> linkedList = new LinkedList();
        try {
            l2 l2VarB3 = ((q2) d05.u.f207372a.e(w6.class).a(q2.class)).B3(nearbyLiveFeedLoader.f114557o);
            if (l2VarB3.f366287b.isEmpty()) {
                linkedList.addAll(cl2.d0.i(cl2.e0.f24667a, nearbyLiveFeedLoader.f114558p, null, 2, null));
                m2.j(getTAG(), "load init data from FirstPage, size:" + linkedList.size() + ", memoryCacheFlag:" + nearbyLiveFeedLoader.f114557o + ", fileCacheFlag:" + nearbyLiveFeedLoader.f114558p, null);
            } else {
                nearbyLiveFeedLoader.f114559q = l2VarB3.f366292g;
                linkedList.addAll(l2VarB3.f366287b);
                if (l2VarB3.f366293h) {
                    new g32.s(2, l2VarB3.f366292g).j();
                }
                m2.j(getTAG(), "load init data from cache, size:" + linkedList.size() + ", memoryCacheFlag:" + nearbyLiveFeedLoader.f114557o + ", fileCacheFlag:" + nearbyLiveFeedLoader.f114558p + " lastBuffer:" + nearbyLiveFeedLoader.f114559q, null);
            }
        } catch (Throwable th6) {
            m2.n(getTAG(), th6, "load init data exception", new Object[0]);
        }
        for (j5 j5Var : linkedList) {
            if ((j5Var instanceof BaseFinderFeed) && (contextObj = nearbyLiveFeedLoader.getContextObj()) != null) {
                bv4.m mVarC = bv4.n0.c(f3.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                ((f3) mVarC).se(((BaseFinderFeed) j5Var).getFeedObject().getFeedObject(), contextObj.getInteger(5), null);
            }
        }
        m mVar = new m(0, 0, "", null, null, 0, 56, null);
        mVar.setPullType(1000);
        mVar.setIncrementList(linkedList);
        mVar.setLastBuffer(nearbyLiveFeedLoader.f114559q);
        callback.onFetchDone(mVar);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetchLoadMore(com.tencent.mm.plugin.finder.feed.model.internal.n0 callback, boolean z16) {
        kotlin.jvm.internal.o.g(callback, "callback");
        NearbyLiveFeedLoader nearbyLiveFeedLoader = this.f15545f;
        i52 i52Var = nearbyLiveFeedLoader.f114556n;
        com.tencent.mm.protobuf.g gVar = nearbyLiveFeedLoader.f114559q;
        int i16 = nearbyLiveFeedLoader.f114557o;
        int i17 = nearbyLiveFeedLoader.f114550e;
        int i18 = nearbyLiveFeedLoader.f114549d;
        String str = nearbyLiveFeedLoader.f114551f;
        String str2 = nearbyLiveFeedLoader.f114552g;
        di5.a aVar = nearbyLiveFeedLoader.f114553h;
        com.tencent.mm.plugin.finder.feed.model.internal.p0.fetch$default(this, new l(2, i52Var, gVar, i16, i17, i18, str, 0, 0L, str2, aVar != null ? ((Number) aVar.invoke()).intValue() : -1, 384, null), callback, false, 4, null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetchRefresh(com.tencent.mm.plugin.finder.feed.model.internal.n0 callback) {
        i52 i52Var;
        qp2.x xVarE;
        kotlin.jvm.internal.o.g(callback, "callback");
        NearbyLiveFeedLoader nearbyLiveFeedLoader = this.f15545f;
        int i16 = nearbyLiveFeedLoader.f114555m;
        i52 i52Var2 = nearbyLiveFeedLoader.f114556n;
        com.tencent.mm.protobuf.g gVar = nearbyLiveFeedLoader.f114560r;
        com.tencent.mm.protobuf.g lastBuffer = (gVar == null || !((nearbyLiveFeedLoader.f114561s && i16 == 0) || i16 == 16)) ? i16 != 2 ? null : nearbyLiveFeedLoader.getLastBuffer() : gVar;
        NearbyLiveFeedLoader nearbyLiveFeedLoader2 = this.f15545f;
        int i17 = nearbyLiveFeedLoader2.f114557o;
        int i18 = nearbyLiveFeedLoader2.f114550e;
        int i19 = nearbyLiveFeedLoader2.f114549d;
        String str = nearbyLiveFeedLoader2.f114551f;
        long j16 = nearbyLiveFeedLoader2.f114565w;
        String str2 = nearbyLiveFeedLoader2.f114552g;
        di5.a aVar = nearbyLiveFeedLoader2.f114553h;
        l lVar = new l(i16, i52Var2, lastBuffer, i17, i18, i19, str, 0, j16, str2, aVar != null ? ((Number) aVar.invoke()).intValue() : -1, 128, null);
        NearbyLiveFeedLoader nearbyLiveFeedLoader3 = this.f15545f;
        if (nearbyLiveFeedLoader3.f114555m == 0 && (i52Var = nearbyLiveFeedLoader3.f114556n) != null && !nearbyLiveFeedLoader3.f114561s) {
            mh2.d dVar = mh2.d.f304978a;
            kotlin.jvm.internal.o.d(i52Var);
            oh2.e eVarC = dVar.c(i52Var);
            if (eVarC != null) {
                NearbyLiveFeedLoader nearbyLiveFeedLoader4 = this.f15545f;
                int iOrdinal = eVarC.f319598n.ordinal();
                if (iOrdinal == 1) {
                    eVarC.f(new j(this, lVar, callback, nearbyLiveFeedLoader4));
                    return;
                } else if (iOrdinal == 5 && (xVarE = eVarC.e()) != null) {
                    nearbyLiveFeedLoader4.f114559q = ((IResponse) xVarE.f338777d).getLastBuffer();
                    callback.onFetchDone((IResponse) xVarE.f338777d);
                    return;
                }
            }
        }
        NearbyLiveFeedLoader nearbyLiveFeedLoader5 = this.f15545f;
        nearbyLiveFeedLoader5.f114559q = null;
        nearbyLiveFeedLoader5.f114561s = false;
        com.tencent.mm.plugin.finder.feed.model.internal.p0.fetch$default(this, lVar, callback, false, 4, null);
    }
}
