package com.tencent.mm.plugin.finder.feed.model;

import android.os.Looper;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.preload.tabPreload.FinderStreamTabPreloadCore;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import wq4.al2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/model/FinderTimelineFeedLoader;", "Lcom/tencent/mm/plugin/finder/feed/model/BaseFinderFeedLoader;", "com/tencent/mm/plugin/finder/feed/model/e8", "com/tencent/mm/plugin/finder/feed/model/j8", "com/tencent/mm/plugin/finder/feed/model/o8", "com/tencent/mm/plugin/finder/feed/model/p8", "com/tencent/mm/plugin/finder/feed/model/q8", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public class FinderTimelineFeedLoader extends BaseFinderFeedLoader {
    public static final /* synthetic */ int A = 0;

    /* renamed from: d */
    public final com.tencent.mm.plugin.finder.feed.model.internal.m0 f101777d;

    /* renamed from: e */
    public int f101778e;

    /* renamed from: f */
    public final h32.c0 f101779f;

    /* renamed from: g */
    public di5.p f101780g;

    /* renamed from: h */
    public final h32.j0 f101781h;

    /* renamed from: i */
    public boolean f101782i;

    /* renamed from: m */
    public WeakReference f101783m;

    /* renamed from: n */
    public boolean f101784n;

    /* renamed from: o */
    public boolean f101785o;

    /* renamed from: p */
    public boolean f101786p;

    /* renamed from: q */
    public int f101787q;

    /* renamed from: r */
    public di5.p f101788r;

    /* renamed from: s */
    public final oh5.g f101789s;

    /* renamed from: t */
    public long f101790t;

    /* renamed from: u */
    public long f101791u;

    /* renamed from: v */
    public com.tencent.mm.protobuf.g f101792v;

    /* renamed from: w */
    public boolean f101793w;

    /* renamed from: x */
    public boolean f101794x;

    /* renamed from: y */
    public boolean f101795y;

    /* renamed from: z */
    public di5.l f101796z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderTimelineFeedLoader(com.tencent.mm.plugin.finder.feed.model.internal.m0 scene, int i16, al2 al2Var, h32.c0 requestArgs, di5.p pVar, int i17, kotlin.jvm.internal.i iVar) {
        super(al2Var);
        i16 = (i17 & 2) != 0 ? 0 : i16;
        requestArgs = (i17 & 8) != 0 ? new h32.c0() : requestArgs;
        pVar = (i17 & 16) != 0 ? null : pVar;
        kotlin.jvm.internal.o.g(scene, "scene");
        kotlin.jvm.internal.o.g(requestArgs, "requestArgs");
        this.f101777d = scene;
        this.f101778e = i16;
        this.f101779f = requestArgs;
        this.f101780g = pVar;
        this.f101781h = new h32.j0(scene.f102173d, al2Var, requestArgs);
        this.f101789s = oh5.h.a(w8.f102562d);
    }

    public final void c() {
        RecyclerView recyclerView;
        androidx.recyclerview.widget.c2 adapter;
        getDataList().clear();
        WeakReference weakReference = this.f101783m;
        if (weakReference == null || (recyclerView = (RecyclerView) weakReference.get()) == null || (adapter = recyclerView.getAdapter()) == null) {
            return;
        }
        adapter.notifyDataSetChanged();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
    public List colletExtraPageName() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(4);
        return arrayList;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public com.tencent.mm.plugin.finder.feed.model.internal.p0 createDataFetch() {
        com.tencent.mm.plugin.finder.feed.model.internal.m0 m0Var = com.tencent.mm.plugin.finder.feed.model.internal.m0.f102159m;
        h32.j0 j0Var = this.f101781h;
        com.tencent.mm.plugin.finder.feed.model.internal.m0 m0Var2 = this.f101777d;
        return m0Var2 == m0Var ? new j8(this, j0Var, m0Var2) : new o8(this, j0Var, m0Var2);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public com.tencent.mm.plugin.finder.feed.model.internal.a0 createDataMerger() {
        return new v8(this);
    }

    public final void d() {
        int size = getDataList().size();
        com.tencent.mm.sdk.platformtools.m2.j(getF113903f(), "[clearKeepFirst] len:" + size, null);
        if (size > 1) {
            sf2.j5 j5Var = (sf2.j5) ph5.n0.V(getDataList());
            getDataList().clear();
            getDataList().add(j5Var);
            getDispatcher().e(1, size - 1);
        }
    }

    public final boolean e(BaseFinderFeed baseFinderFeed) {
        if (!baseFinderFeed.C0()) {
            return false;
        }
        if (!baseFinderFeed.getFeedObject().isPostFinish()) {
            return true;
        }
        long j16 = this.f101790t;
        return j16 != 0 && j16 == baseFinderFeed.getFeedObject().getLocalId();
    }

    public final void f(int i16, List list) {
        com.tencent.mm.plugin.finder.viewmodel.component.r1 r1Var;
        kotlin.jvm.internal.o.g(list, "list");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            sf2.j5 j5Var = (sf2.j5) it.next();
            if (j5Var instanceof BaseFinderFeed) {
                BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
                if (j42.i0.y(baseFinderFeed.getFeedObject().getFeedObject(), false)) {
                    com.tencent.mm.plugin.finder.viewmodel.component.u1 u1VarA = com.tencent.mm.plugin.finder.viewmodel.component.u1.f127963d.a();
                    FinderObject feed = baseFinderFeed.getFeedObject().getFeedObject();
                    u1VarA.getClass();
                    kotlin.jvm.internal.o.g(feed, "feed");
                    if (com.tencent.mm.plugin.finder.viewmodel.component.u1.f127964e.contains(Integer.valueOf(i16))) {
                        Set set = u1VarA.f127968c;
                        if (!set.contains(Long.valueOf(feed.getId())) && (r1Var = (com.tencent.mm.plugin.finder.viewmodel.component.r1) u1VarA.f127966a.get(new com.tencent.mm.plugin.finder.viewmodel.component.s1(feed.getId(), i16))) != null) {
                            if (r1Var.f127591f < 2) {
                                r1Var.f127591f = 2;
                            }
                            r1Var.f127593h = System.currentTimeMillis();
                            com.tencent.mm.sdk.platformtools.m2.j("Finder.AdTraceMgr", "onFeedLoaderConsume dispatchFeed=" + r1Var + " [consume-dispatch]=" + (r1Var.f127593h - r1Var.f127592g) + "ms", null);
                            set.add(Long.valueOf(feed.getId()));
                        }
                    }
                }
            }
        }
        com.tencent.mm.plugin.finder.viewmodel.component.u1 u1VarA2 = com.tencent.mm.plugin.finder.viewmodel.component.u1.f127963d.a();
        u1VarA2.getClass();
        if (com.tencent.mm.plugin.finder.viewmodel.component.u1.f127964e.contains(Integer.valueOf(i16))) {
            rd5.u0 u0Var = rd5.t0.f344539d;
            com.tencent.mm.plugin.finder.viewmodel.component.t1 t1Var = new com.tencent.mm.plugin.finder.viewmodel.component.t1(u1VarA2, i16);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(t1Var, 1000L, false);
        }
    }

    public final void g(List list, l75.a aVar, f fVar, boolean z16) {
        this.f101786p = false;
        this.f101785o = false;
        int i16 = this.f101778e;
        d05.u uVar = d05.u.f207372a;
        com.tencent.mm.plugin.finder.feed.model.internal.m0 m0Var = this.f101777d;
        if (i16 == 1) {
            a20 a20Var = a20.f118939a;
            if (a20Var.X().f119940b > 0) {
                Object objX = ph5.n0.X(getDataList());
                BaseFinderFeed baseFinderFeed = objX instanceof BaseFinderFeed ? (BaseFinderFeed) objX : null;
                if (baseFinderFeed == null || !e(baseFinderFeed)) {
                    BaseFinderFeed baseFinderFeedA3 = ((to2.r0) uVar.e(dz0.w6.class).a(to2.r0.class)).A3(i16, j42.y.b(m0Var.f102173d));
                    if (baseFinderFeedA3 != null) {
                        baseFinderFeedA3.x1(3);
                        com.tencent.mm.sdk.platformtools.m2.j(getF113903f(), "[useLocalBackupFeedIfNeeded] feedId=" + baseFinderFeedA3.getFeedObject().getFinderObject().getId(), null);
                        new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper()).postDelayed(new y8(i16, baseFinderFeedA3, this), (long) (a20Var.X().f119939a * 1000.0d));
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j(getF113903f(), "has self posting feed, return", null);
                }
            }
        }
        int i17 = this.f101778e;
        p8 p8Var = new p8(i17, list);
        p8Var.f102397a = i17;
        p8Var.f102401e = aVar;
        p8Var.f102403g = z16;
        if (z16 && i17 == 1) {
            setInnerLoadingMore(false);
        }
        com.tencent.mm.sdk.platformtools.m2.j(getF113903f(), "[requestRefresh] tabtype=" + m0Var.f102173d + " pullType=" + p8Var.f102397a + " cancelLoadMore:" + z16, null);
        super.request(p8Var, this);
        if (this.f101778e == 0) {
            this.f101794x = true;
            this.f101778e = 1;
            a20 a20Var2 = a20.f118939a;
            if (((Number) ((o32.g) ((oh5.n) a20.f119214s5).getValue()).p()).intValue() == 0 && m0Var.f102173d == 4) {
                androidx.lifecycle.c1 c1VarA = uVar.e(dz0.w6.class).a(to2.l0.class);
                kotlin.jvm.internal.o.f(c1VarA, "get(...)");
                to2.l0 l0Var = (to2.l0) c1VarA;
                to2.g0 g0VarA3 = l0Var.A3(4);
                if (g0VarA3.f366225h < 0 || !l0Var.F3(4)) {
                    return;
                }
                g0VarA3.f366228k = false;
                com.tencent.mm.sdk.platformtools.m2.j(getF113903f(), "stateCache=" + g0VarA3.hashCode() + " reset isAtAppPush", null);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
    public int getPageName() {
        return j42.y.a(j42.y.d(this.f101777d.f102173d));
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
    public boolean isObservePostEvent() {
        return this.f101777d == (((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).Ta() ? com.tencent.mm.plugin.finder.feed.model.internal.m0.f102162p : com.tencent.mm.plugin.finder.feed.model.internal.m0.f102161o) || ((Number) a20.f118939a.Z().p()).intValue() != 1;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
    public void onDataChanged() {
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher
    public void onDead() {
        super.onDead();
        if (this.f101781h.f258794s && !this.f101779f.f258718k && (this.f101781h.f258795t == 0 || this.f101781h.f258795t == 4 || this.f101781h.f258795t == 1)) {
            int i16 = this.f101777d.f102173d;
            cj2.i1 i1VarD3 = ((FinderStreamTabPreloadCore) d05.u.f207372a.e(dz0.w6.class).a(FinderStreamTabPreloadCore.class)).D3(i16);
            if (i1VarD3 != null) {
                i1VarD3.x(true, cj2.d0.f24053p);
            }
            com.tencent.mm.sdk.platformtools.m2.s(getF113903f(), "[onDead] but finderstream is running. tabType=" + i16 + " pullType=" + this.f101781h.f258795t, null);
        }
        this.f101781h.f258788m.dead();
        kotlinx.coroutines.y0.d(this.f101781h.f258789n, getF113903f() + ":onDead", null, 2, null);
        this.f101780g = null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public void onFetchLoadMoreDone(IResponse response) {
        kotlin.jvm.internal.o.g(response, "response");
        super.onFetchLoadMoreDone(response);
        di5.p pVar = this.f101788r;
        if (pVar != null) {
            pVar.invoke(Boolean.FALSE, response);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public void onFetchRefreshDone(IResponse response) {
        kotlin.jvm.internal.o.g(response, "response");
        super.onFetchRefreshDone(response);
        h32.c0 c0Var = this.f101779f;
        boolean z16 = c0Var != null && c0Var.f258715h == 1;
        com.tencent.mm.plugin.finder.feed.model.internal.m0 m0Var = this.f101777d;
        if (z16 && m0Var.f102173d == 4) {
            this.f101784n = true;
        }
        BaseFinderFeed baseFinderFeed = null;
        q8 q8Var = response instanceof q8 ? (q8) response : null;
        if (q8Var != null && q8Var.getPullType() == 0) {
            if (response.getErrType() == 0 && response.getErrCode() == 0) {
                this.f101793w = true;
            }
            List incrementList = q8Var.getIncrementList();
            if (incrementList != null) {
                Iterator it = incrementList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    sf2.j5 j5Var = (sf2.j5) it.next();
                    BaseFinderFeed baseFinderFeed2 = j5Var instanceof BaseFinderFeed ? (BaseFinderFeed) j5Var : null;
                    if (baseFinderFeed2 != null) {
                        baseFinderFeed = baseFinderFeed2;
                        break;
                    }
                }
                if (baseFinderFeed != null) {
                    FinderObject finderObject = baseFinderFeed.getFeedObject().getFeedObject();
                    int i16 = m0Var.f102173d;
                    kotlin.jvm.internal.o.g(finderObject, "finderObject");
                    if (com.tencent.mm.plugin.finder.extension.reddot.a2.f99565b != 0 && i16 == com.tencent.mm.plugin.finder.extension.reddot.a2.f99564a) {
                        ah0.z.a(np2.b.f313277b, "finderEnterRefreshWrongRedDotFeed", finderObject.getId() == com.tencent.mm.plugin.finder.extension.reddot.a2.f99565b, null, null, false, false, new com.tencent.mm.plugin.finder.extension.reddot.z1(finderObject, i16), 60, null);
                        com.tencent.mm.plugin.finder.extension.reddot.a2.f99564a = -1;
                        com.tencent.mm.plugin.finder.extension.reddot.a2.f99565b = 0L;
                        com.tencent.mm.plugin.finder.extension.reddot.a2.f99566c = "";
                    }
                }
            }
        }
        di5.p pVar = this.f101788r;
        if (pVar != null) {
            pVar.invoke(Boolean.TRUE, response);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
    public BaseFinderFeed onPostStart(long j16, boolean z16) {
        BaseFinderFeed baseFinderFeedOnPostStart = super.onPostStart(j16, z16);
        this.f101782i = true;
        return baseFinderFeedOnPostStart;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
    public int removeByLocalId(long j16, boolean z16) {
        if (j16 == this.f101790t) {
            this.f101790t = 0L;
        }
        return super.removeByLocalId(j16, z16);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
    public void requestPreload(com.tencent.mm.plugin.finder.feed.model.internal.n0 n0Var) {
        super.requestPreload(n0Var);
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
    public int supportMemberFeedType() {
        return ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).Ta() ? 1 : 0;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, im2.u0
    public void onPostStart(long j16) {
        super.onPostStart(j16);
        this.f101782i = true;
        com.tencent.mm.sdk.platformtools.m2.j(getF113903f(), "onPostStart postFeedFlag true", null);
    }
}
