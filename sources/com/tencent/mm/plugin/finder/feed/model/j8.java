package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.preload.tabPreload.FinderStreamTabPreloadCore;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.al2;
import wq4.q11;
import wq4.w71;
import wq4.x71;

/* loaded from: classes2.dex */
public final class j8 extends o8 {

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f102227i;

    /* renamed from: m, reason: collision with root package name */
    public c65.c f102228m;

    /* renamed from: n, reason: collision with root package name */
    public final int f102229n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ FinderTimelineFeedLoader f102230o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j8(FinderTimelineFeedLoader finderTimelineFeedLoader, h32.j0 streamFetcher, com.tencent.mm.plugin.finder.feed.model.internal.m0 scene) {
        super(finderTimelineFeedLoader, streamFetcher, scene);
        kotlin.jvm.internal.o.g(streamFetcher, "streamFetcher");
        kotlin.jvm.internal.o.g(scene, "scene");
        this.f102230o = finderTimelineFeedLoader;
        this.f102227i = oh5.h.a(i8.f102083d);
        this.f102229n = TPMediaCodecProfileLevel.HEVCHighTierLevel62;
    }

    public static final String c(j8 j8Var, x71 x71Var) {
        j8Var.getClass();
        return "lon=" + x71Var.getFloat(0) + ",lat=" + x71Var.getFloat(1) + ",time=" + x71Var.getInteger(2);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.o8, g32.k3
    public void a(e info, int i16) {
        kotlin.jvm.internal.o.g(info, "info");
        FinderTimelineFeedLoader finderTimelineFeedLoader = this.f102230o;
        al2 contextObj = finderTimelineFeedLoader.getContextObj();
        finderTimelineFeedLoader.f(contextObj != null ? contextObj.getInteger(5) : 0, info.f101927e);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.o8, com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void alive() {
        super.alive();
        this.f102228m = new c65.c();
    }

    public final q8 d(int i16, Object obj, com.tencent.mm.modelbase.f fVar) {
        ArrayList arrayList;
        w71 w71Var;
        q8 q8Var = new q8(fVar.f66520a, fVar.f66521b, fVar.f66522c, null, 8, null);
        boolean zB = fVar.b();
        FinderTimelineFeedLoader finderTimelineFeedLoader = this.f102230o;
        if (zB) {
            LinkedList list = ((q11) fVar.f66523d).getList(1);
            kotlin.jvm.internal.o.f(list, "getObject(...)");
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                FinderObject finderObject = (FinderObject) obj2;
                kotlin.jvm.internal.o.d(finderObject);
                if (j42.i0.x(finderObject)) {
                    arrayList2.add(obj2);
                }
            }
            List listJ = dl2.t.f214868a.j(arrayList2, j42.y.d(finderTimelineFeedLoader.f101781h.f258785g), finderTimelineFeedLoader.getContextObj());
            ArrayList arrayList3 = new ArrayList(ph5.d0.q(listJ, 10));
            Iterator it = ((ArrayList) listJ).iterator();
            while (it.hasNext()) {
                arrayList3.add(dl2.t.f214868a.p((FinderItem) it.next()));
            }
            LinkedList linkedList = new LinkedList(arrayList3);
            if (!arrayList2.isEmpty()) {
                dl2.t.f214868a.m(linkedList, this.f102229n, "", q8Var.getIsNeedClear());
            }
            q8Var.setIncrementList(linkedList);
            q8Var.setPullType(i16);
            q8Var.setLastBuffer(((q11) fVar.f66523d).getByteString(2));
            q8Var.setHasMore(((q11) fVar.f66523d).getInteger(3) != 0);
            q8Var.setRequest(obj);
            List incrementList = q8Var.getIncrementList();
            if (incrementList != null) {
                al2 contextObj = finderTimelineFeedLoader.getContextObj();
                finderTimelineFeedLoader.f(contextObj != null ? contextObj.getInteger(5) : 0, incrementList);
            }
            w71 w71Var2 = (w71) ((q11) fVar.f66523d).getCustom(4);
            Integer numValueOf = w71Var2 != null ? Integer.valueOf(w71Var2.getInteger(0)) : null;
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LBS_SAMECITY_SWITCH_CONFIG_INT_SYNC, Integer.valueOf(numValueOf != null ? numValueOf.intValue() : 0));
            q11 q11Var = (q11) fVar.f66523d;
            if (q11Var != null && (w71Var = (w71) q11Var.getCustom(4)) != null) {
                int integer = w71Var.getInteger(1);
                bv4.m mVarC = bv4.n0.c(ap.i.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                ((ap.i) mVarC).f8374h = Integer.valueOf(integer);
            }
            String tag = getTAG();
            StringBuilder sb6 = new StringBuilder("lbsStreamFetchImpl(tabType=");
            sb6.append(finderTimelineFeedLoader.f101781h.f258785g);
            sb6.append(") success,cityConfig=");
            sb6.append(numValueOf);
            sb6.append(",respList=");
            List incrementList2 = q8Var.getIncrementList();
            if (incrementList2 != null) {
                arrayList = new ArrayList(ph5.d0.q(incrementList2, 10));
                Iterator it5 = incrementList2.iterator();
                while (it5.hasNext()) {
                    arrayList.add(j42.w.e((sf2.j5) it5.next(), true));
                }
            } else {
                arrayList = null;
            }
            sb6.append(arrayList);
            com.tencent.mm.sdk.platformtools.m2.j(tag, sb6.toString(), null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(getTAG(), "lbsStreamFetchImpl(tabType=" + finderTimelineFeedLoader.f101781h.f258785g + ") fail,errType=" + fVar.f66520a + ",errCode=" + fVar.f66521b + ",errMsg=" + fVar.f66522c, null);
        }
        return q8Var;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.o8, com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void dead() {
        super.dead();
        c65.c cVar = this.f102228m;
        if (cVar != null) {
            cVar.dead();
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.o8, com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetch(Object obj, com.tencent.mm.plugin.finder.feed.model.internal.n0 callback, boolean z16) {
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(callback, "callback");
        if (obj instanceof p8) {
            FinderStreamTabPreloadCore finderStreamTabPreloadCore = (FinderStreamTabPreloadCore) d05.u.f207372a.e(dz0.w6.class).a(FinderStreamTabPreloadCore.class);
            FinderTimelineFeedLoader finderTimelineFeedLoader = this.f102230o;
            cj2.i1 i1VarD3 = finderStreamTabPreloadCore.D3(finderTimelineFeedLoader.f101781h.f258785g);
            cj2.w wVar = i1VarD3 instanceof cj2.w ? (cj2.w) i1VarD3 : null;
            com.tencent.mm.modelbase.f fVarA = wVar != null ? wVar.A() : null;
            if (wVar != null) {
                wVar.b();
            }
            if (wVar != null) {
                wVar.e(true, "request_" + ((p8) obj).f102397a);
            }
            if (fVarA != null) {
                p8 p8Var = (p8) obj;
                q8 q8VarD = d(p8Var.f102397a, obj, fVarA);
                callback.onFetchDone(q8VarD);
                com.tencent.mm.sdk.platformtools.m2.j(getTAG(), "lbsStreamFetch pullType=" + p8Var.f102397a + " end with preload(lbsSameCityPreloadSuccess)," + q8VarD, null);
                return;
            }
            g8 g8Var = new g8(this, finderTimelineFeedLoader, obj, callback);
            String tag = getTAG();
            StringBuilder sb6 = new StringBuilder("lbsStreamFetch pullType=");
            p8 p8Var2 = (p8) obj;
            sb6.append(p8Var2.f102397a);
            sb6.append(" task=");
            sb6.append(g8Var);
            com.tencent.mm.sdk.platformtools.m2.j(tag, sb6.toString(), null);
            if (p8Var2.f102403g && p8Var2.f102397a == 1 && ((Boolean) a20.f118939a.l0().p()).booleanValue()) {
                com.tencent.mm.sdk.platformtools.m2.j(getTAG(), "[lbsStreamRequestClear] pullType=" + p8Var2.f102397a + " clear request.", null);
                pj0.b bVar = this.f102377f;
                if (bVar != null) {
                    bVar.reset();
                }
                this.f102377f = b();
            }
            pj0.b bVar2 = this.f102377f;
            if (bVar2 != null) {
                bVar2.b(((Boolean) ((oh5.n) this.f102378g).getValue()).booleanValue() ? new oe2.t3(g8Var, null, 2, null) : new pj0.r(g8Var, null, 2, null));
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e(getTAG(), "fetchRefresh err,taskExecutor=" + this.f102377f, null);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.o8, com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetchInit(com.tencent.mm.plugin.finder.feed.model.internal.n0 callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        com.tencent.mm.sdk.platformtools.m2.j(getTAG(), "lbsStreamFetchInit...", null);
        super.fetchInit(callback);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.o8, com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetchLoadMore(com.tencent.mm.plugin.finder.feed.model.internal.n0 callback, boolean z16) {
        kotlin.jvm.internal.o.g(callback, "callback");
        com.tencent.mm.sdk.platformtools.m2.j(getTAG(), "lbsStreamFetchLoadMore...", null);
        p8 p8Var = new p8(2, null, 2, null);
        p8Var.f102402f = this.f102230o.f101792v;
        fetch(p8Var, callback, z16);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.o8, com.tencent.mm.plugin.finder.feed.model.internal.p0
    public void fetchRefresh(com.tencent.mm.plugin.finder.feed.model.internal.n0 callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        FinderTimelineFeedLoader finderTimelineFeedLoader = this.f102230o;
        int i16 = finderTimelineFeedLoader.f101778e;
        p8 p8Var = new p8(i16, null, 2, null);
        p8Var.f102397a = i16;
        if (i16 == 0) {
            finderTimelineFeedLoader.f101778e = 1;
        }
        com.tencent.mm.sdk.platformtools.m2.j(getTAG(), "lbsStreamFetchRefresh pullType=" + p8Var.f102397a, null);
        com.tencent.mm.plugin.finder.feed.model.internal.p0.fetch$default(this, p8Var, callback, false, 4, null);
    }
}
