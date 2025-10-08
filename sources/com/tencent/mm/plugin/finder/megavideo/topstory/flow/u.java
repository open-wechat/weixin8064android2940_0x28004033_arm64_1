package com.tencent.mm.plugin.finder.megavideo.topstory.flow;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import oe2.t3;
import oe2.v3;
import sf2.j5;
import urgen.ur_54A4.UR_720C;
import wq4.pr2;

/* loaded from: classes2.dex */
public final class u extends com.tencent.mm.plugin.finder.feed.model.internal.p0 {

    /* renamed from: d, reason: collision with root package name */
    public c65.c f114092d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MegaVideoFlowLoader f114093e;

    public u(MegaVideoFlowLoader megaVideoFlowLoader) {
        this.f114093e = megaVideoFlowLoader;
    }

    public static final void b(u uVar, long j16, pr2 pr2Var, c cVar) {
        uVar.getClass();
        boolean z16 = cVar.getErrType() == 0 && cVar.getErrCode() == 0;
        long jCurrentTimeMillis = System.currentTimeMillis() - j16;
        a1 a1Var = uVar.f114093e.f113961f;
        if (a1Var != null) {
            int integer = pr2Var.getInteger(5);
            int iCurrentTimeMillis = (int) jCurrentTimeMillis;
            ye2.p0 p0Var = ((ye2.r) a1Var).f435208a;
            if (iCurrentTimeMillis == 0) {
                iCurrentTimeMillis = (int) (System.currentTimeMillis() - ((Number) ((oh5.n) p0Var.f435183d).getValue()).longValue());
            }
            int i16 = iCurrentTimeMillis;
            bf2.a aVarK = p0Var.k();
            aVarK.getClass();
            n53.w wVar = aVarK.f15055l;
            if (wVar != null) {
                UR_720C.UR_0403(((n53.x) wVar).getCppPointer(), "CgiMainFeedList", z16, i16, integer);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void alive() {
        super.alive();
        this.f114093e.f113960e = new v3(getTAG());
        this.f114092d = new c65.c();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void dead() {
        super.dead();
        MegaVideoFlowLoader megaVideoFlowLoader = this.f114093e;
        pj0.b bVar = megaVideoFlowLoader.f113960e;
        if (bVar != null) {
            bVar.reset();
        }
        megaVideoFlowLoader.f113960e = null;
        c65.c cVar = this.f114092d;
        if (cVar != null) {
            cVar.dead();
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetch(Object obj, com.tencent.mm.plugin.finder.feed.model.internal.n0 callback, boolean z16) {
        oh5.f0 f0Var;
        d dVar;
        oh5.f0 f0Var2;
        boolean z17;
        kotlin.jvm.internal.o.g(callback, "callback");
        List list = obj instanceof List ? (List) obj : null;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (obj2 instanceof c) {
                    arrayList.add(obj2);
                }
            }
            String tag = getTAG();
            this.f114093e.getClass();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                c cVar = (c) next;
                if (cVar.getErrType() == 0 && cVar.getErrCode() == 0) {
                    arrayList2.add(next);
                }
            }
            List listT0 = ph5.n0.T0(arrayList2);
            ArrayList arrayList3 = new ArrayList();
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                Object next2 = it5.next();
                if (((c) next2).f113980a.getInteger(10) == 24) {
                    arrayList3.add(next2);
                }
            }
            int size = arrayList3.size();
            ArrayList arrayList4 = new ArrayList();
            Iterator it6 = arrayList.iterator();
            while (it6.hasNext()) {
                Object next3 = it6.next();
                if (((c) next3).f113980a.getInteger(10) == 23) {
                    arrayList4.add(next3);
                }
            }
            int size2 = arrayList4.size();
            ArrayList arrayList5 = new ArrayList();
            Iterator it7 = arrayList.iterator();
            while (it7.hasNext()) {
                Object next4 = it7.next();
                if (((c) next4).f113980a.getInteger(10) == 28) {
                    arrayList5.add(next4);
                }
            }
            int size3 = arrayList5.size();
            we2.u0.f391426a.m(tag, "fetch result seeLaterSize=" + size + ",megaVideoSize=" + size2 + ",reddotVideoSize=" + size3 + ",validRespList=" + listT0);
            ArrayList arrayList6 = (ArrayList) listT0;
            if (!arrayList6.isEmpty()) {
                dVar = new d(listT0);
                ArrayList arrayList7 = new ArrayList();
                Iterator it8 = arrayList6.iterator();
                while (it8.hasNext()) {
                    List incrementList = ((c) it8.next()).getIncrementList();
                    if (incrementList != null && (!incrementList.isEmpty())) {
                        j5 j5Var = (j5) ph5.n0.X(incrementList);
                        if (j5Var instanceof cf2.c) {
                            arrayList7.add(dl2.t.f214868a.o(((cf2.c) j5Var).getFeedObject(), 11001));
                            ArrayList arrayList8 = new ArrayList();
                            for (Object obj3 : incrementList) {
                                if (obj3 instanceof cf2.c) {
                                    arrayList8.add(obj3);
                                }
                            }
                            dVar.f113991b = arrayList8;
                        } else {
                            arrayList7.addAll(incrementList);
                        }
                    }
                }
                dVar.setIncrementList(arrayList7);
                c cVar2 = (c) ph5.n0.X(listT0);
                dVar.setPullType(cVar2 != null ? cVar2.getPullType() : 0);
                Iterator it9 = arrayList6.iterator();
                loop7: while (true) {
                    while (it9.hasNext()) {
                        z17 = z17 || ((c) it9.next()).getHasMore();
                    }
                }
                dVar.setHasMore(z17);
            } else {
                dVar = null;
            }
            f0Var = oh5.f0.f319900a;
            if (dVar != null) {
                callback.onFetchDone(dVar);
                f0Var2 = f0Var;
            } else {
                f0Var2 = null;
            }
            if (f0Var2 == null) {
                we2.u0 u0Var = we2.u0.f391426a;
                String tag2 = getTAG();
                String msg = "fetch result is null,request=" + obj + '!';
                kotlin.jvm.internal.o.g(tag2, "tag");
                kotlin.jvm.internal.o.g(msg, "msg");
                m2.e(tag2, "MegaVideoPath\t".concat(msg), null);
                callback.onFetchDone(new IResponse(0, 0, null, 7, null));
            }
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            we2.u0 u0Var2 = we2.u0.f391426a;
            String tag3 = getTAG();
            String msg2 = "fetch result error,request=" + obj + '!';
            kotlin.jvm.internal.o.g(tag3, "tag");
            kotlin.jvm.internal.o.g(msg2, "msg");
            m2.e(tag3, "MegaVideoPath\t".concat(msg2), null);
            callback.onFetchDone(new IResponse(0, 0, null, 7, null));
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetchInit(com.tencent.mm.plugin.finder.feed.model.internal.n0 callback) {
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(callback, "callback");
        m2.j(getTAG(), "LongVideo-Trace, fetchInit", null);
        MegaVideoFlowLoader megaVideoFlowLoader = this.f114093e;
        n nVar = new n(megaVideoFlowLoader, this, callback);
        pj0.b bVar = megaVideoFlowLoader.f113960e;
        if (bVar != null) {
            bVar.b(new t3(nVar, null, 2, null));
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e(getTAG(), "fetchInit err,taskExecutor=" + megaVideoFlowLoader.f113960e, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetchLoadMore(com.tencent.mm.plugin.finder.feed.model.internal.n0 callback, boolean z16) {
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(callback, "callback");
        MegaVideoFlowLoader megaVideoFlowLoader = this.f114093e;
        if (megaVideoFlowLoader.f113968p) {
            m2.s(getTAG(), "fetchLoadMore but isLoadingMore now", null);
            return;
        }
        megaVideoFlowLoader.f113968p = true;
        m2.s(getTAG(), "fetchLoadMore start prefetchLastFeedCount " + megaVideoFlowLoader.f113967o, null);
        q qVar = new q(megaVideoFlowLoader, this, callback);
        pj0.b bVar = megaVideoFlowLoader.f113960e;
        if (bVar != null) {
            bVar.b(new t3(qVar, null, 2, null));
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e(getTAG(), "fetchLoadMore err,taskExecutor=" + megaVideoFlowLoader.f113960e, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetchRefresh(com.tencent.mm.plugin.finder.feed.model.internal.n0 callback) {
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(callback, "callback");
        MegaVideoFlowLoader megaVideoFlowLoader = this.f114093e;
        t tVar = new t(megaVideoFlowLoader, this, callback);
        pj0.b bVar = megaVideoFlowLoader.f113960e;
        if (bVar != null) {
            bVar.b(new t3(tVar, null, 2, null));
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e(getTAG(), "fetchRefresh err,taskExecutor=" + megaVideoFlowLoader.f113960e, null);
        }
    }
}
