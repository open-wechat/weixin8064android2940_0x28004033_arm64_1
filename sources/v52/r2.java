package v52;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher;
import com.tencent.mm.plugin.finder.live.FinderLivePresenter$feedChangeListener$1;
import com.tencent.mm.plugin.finder.live.FinderLiveRelatedLoader;
import com.tencent.mm.plugin.finder.live.FinderLiveViewCallback;
import com.tencent.mm.plugin.finder.live.model.FinderLiveRelatedBaseLoader;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import dl.ka;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import qb2.nc;
import v52.l4;
import v52.r2;
import v52.u1;
import wq4.pz1;
import x52.nl;
import xd2.n;
import xd2.q;

/* loaded from: classes3.dex */
public final class r2 implements t1 {

    /* renamed from: m */
    public static final boolean f378625m;

    /* renamed from: d */
    public final Context f378626d;

    /* renamed from: e */
    public u1 f378627e;

    /* renamed from: f */
    public y1 f378628f;

    /* renamed from: g */
    public boolean f378629g;

    /* renamed from: h */
    public o2 f378630h;

    /* renamed from: i */
    public final FinderLivePresenter$feedChangeListener$1 f378631i;

    static {
        f378625m = ((Number) ((o32.g) ((oh5.n) nl.N2).getValue()).p()).intValue() == 0;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.tencent.mm.plugin.finder.live.FinderLivePresenter$feedChangeListener$1] */
    public r2(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f378626d = context;
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f378631i = new IListener<FeedUpdateEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.live.FinderLivePresenter$feedChangeListener$1
            {
                this.__eventId = 439877283;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                q qVar;
                FeedUpdateEvent event = (FeedUpdateEvent) iEvent;
                o.g(event, "event");
                ka kaVar = event.f51600g;
                int i16 = kaVar.f213390b;
                r2 r2Var = this.f105638d;
                if (i16 == 14) {
                    u1 u1Var = r2Var.f378627e;
                    if (u1Var != null) {
                        FinderLiveViewCallback finderLiveViewCallback = (FinderLiveViewCallback) u1Var;
                        finderLiveViewCallback.f105652q.post(new l4(finderLiveViewCallback, event));
                    }
                } else if (i16 == 21 && kaVar.f213392d == 0) {
                    r2Var.getClass();
                    n nVar = nc.D;
                    if ((nVar == null || (qVar = nVar.f422707c) == null || qVar.f422756l != -1) ? false : true) {
                        m2.j("FinderLivePresenter", "refreshData but pullType is can't pull more", null);
                    }
                    m2.j("FinderLivePresenter", "refreshData", null);
                    r2.n(r2Var, 4, false, null, false, 12, null);
                }
                return false;
            }
        };
    }

    public static boolean n(r2 r2Var, int i16, boolean z16, tb2.e eVar, boolean z17, int i17, Object obj) {
        if ((i17 & 4) != 0) {
            nc ncVar = nc.f334681a;
            eVar = nc.E;
        }
        if ((i17 & 8) != 0) {
            z17 = false;
        }
        return r2Var.k(i16, z16, eVar, z17);
    }

    public static final boolean t(r2 r2Var, tb2.e eVar, int i16, int i17) {
        y1 y1Var = r2Var.f378628f;
        if (y1Var != null && y1Var.c()) {
            return false;
        }
        int i18 = y1.f378741h;
        StringBuilder sb6 = new StringBuilder("needPreload curPos:");
        sb6.append(i16);
        sb6.append(", listSize:");
        sb6.append(i17);
        sb6.append(", threshold:");
        int i19 = y1.f378741h;
        sb6.append(i19);
        sb6.append('!');
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveDataLoader", sb6.toString(), null);
        if ((i17 - i16 <= i19) && r2Var.f()) {
            return n(r2Var, 3, false, eVar, false, 8, null);
        }
        return false;
    }

    public final void c(List dataList) {
        xd2.q qVar;
        y1 y1Var = this.f378628f;
        if (y1Var != null && y1Var.f378750e == 1) {
            Context context = this.f378626d;
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context).a(bd2.v.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            bd2.q qVar2 = ((bd2.v) c1VarA).f14522f;
            if (qVar2 != null) {
                xd2.n nVar = nc.D;
                com.tencent.mm.protobuf.g gVar = (nVar == null || (qVar = nVar.f422707c) == null) ? null : qVar.f422745a;
                kotlin.jvm.internal.o.g(dataList, "dataList");
                StringBuilder sb6 = new StringBuilder("appendData origin ");
                ArrayList arrayList = qVar2.f14495i;
                sb6.append(arrayList.size());
                sb6.append(", ");
                sb6.append(dataList.size());
                String string = sb6.toString();
                String str = qVar2.f14488b;
                com.tencent.mm.sdk.platformtools.m2.j(str, string, null);
                qVar2.f14497k = gVar;
                ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((bd2.a) it.next()).f14460d);
                }
                LinkedList linkedList = new LinkedList();
                Iterator it5 = dataList.iterator();
                while (it5.hasNext()) {
                    xd2.m mVar = (xd2.m) it5.next();
                    Iterator it6 = arrayList2.iterator();
                    int i16 = 0;
                    while (true) {
                        if (!it6.hasNext()) {
                            i16 = -1;
                            break;
                        } else {
                            if (((xd2.m) it6.next()).d(mVar) == 0) {
                                break;
                            } else {
                                i16++;
                            }
                        }
                    }
                    Iterator it7 = linkedList.iterator();
                    int i17 = 0;
                    while (true) {
                        if (!it7.hasNext()) {
                            i17 = -1;
                            break;
                        } else {
                            if (((xd2.m) it7.next()).d(mVar) == 0) {
                                break;
                            } else {
                                i17++;
                            }
                        }
                    }
                    if (i16 == -1 && i17 == -1) {
                        linkedList.add(mVar);
                    }
                }
                ArrayList arrayList3 = new ArrayList(ph5.d0.q(linkedList, 10));
                Iterator it8 = linkedList.iterator();
                while (it8.hasNext()) {
                    arrayList3.add(new bd2.a((xd2.m) it8.next()));
                }
                arrayList.addAll(arrayList3);
                androidx.recyclerview.widget.c2 adapter = qVar2.c().getAdapter();
                if (adapter != null) {
                    adapter.notifyDataSetChanged();
                }
                com.tencent.mm.sdk.platformtools.m2.j(str, "appendData after " + arrayList.size() + ", liveIds: " + ph5.n0.e0(arrayList, null, null, null, 0, null, bd2.l.f14482d, 31, null), null);
            }
        }
    }

    @Override // xd2.s
    public void e(int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePresenter", "onItemRemove startIndex=" + i16 + " count=" + i17, null);
        u1 u1Var = this.f378627e;
        if (u1Var != null) {
            ((FinderLiveViewCallback) u1Var).e(i16, i17);
        }
    }

    public boolean f() {
        xd2.n nVar = nc.D;
        if (nVar == null) {
            return false;
        }
        xd2.q qVar = nVar.f422707c;
        if (!(qVar != null && qVar.f422750f == 2)) {
            if (!(qVar != null && qVar.f422750f == 2)) {
                if (!(qVar != null && qVar.f422750f == 1001)) {
                    if (!(qVar != null && qVar.f422756l == 1)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final g32.n5 i(com.tencent.mm.protobuf.g r13) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v52.r2.i(com.tencent.mm.protobuf.g):g32.n5");
    }

    public final boolean k(int i16, boolean z16, tb2.e eVar, boolean z17) {
        int i17;
        boolean z18;
        ArrayList<xd2.m> arrayList;
        xd2.n nVar = nc.D;
        xd2.q qVar = nVar != null ? nVar.f422707c : null;
        if (qVar == null || eVar == null) {
            StringBuilder sb6 = new StringBuilder("preloadDataImpl loaderParams:");
            xd2.n nVar2 = nc.D;
            sb6.append(nVar2 != null ? nVar2.f422707c : null);
            sb6.append(",curLiveRoomData:");
            sb6.append(nc.E);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLivePresenter", sb6.toString(), null);
            return false;
        }
        if (z16 && qVar.f422756l != 1) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLivePresenter", "preloadDataImpl loadType:" + i16 + ", pullType:" + qVar.f422756l + ", pullMoreType:" + qVar.f422756l, null);
            return false;
        }
        qVar.f422746b = ((zd2.x0) eVar.a(zd2.x0.class)).f444313m;
        String str = ((zd2.x0) eVar.a(zd2.x0.class)).f444321u;
        kotlin.jvm.internal.o.g(str, "<set-?>");
        qVar.f422751g = str;
        qVar.f422747c = ((zd2.x0) eVar.a(zd2.x0.class)).f444322v;
        LinkedList linkedList = new LinkedList();
        xd2.n nVar3 = nc.D;
        if (nVar3 == null || (arrayList = nVar3.f422709e) == null) {
            i17 = 0;
        } else {
            i17 = 0;
            for (xd2.m mVar : arrayList) {
                if (mVar.f422695i) {
                    pz1 pz1Var = new pz1();
                    pz1Var.set(0, Long.valueOf(mVar.f422690d.f64551s));
                    linkedList.add(pz1Var);
                    if (mVar.f422696m) {
                        i17++;
                    }
                }
            }
        }
        qVar.f422760p = linkedList;
        int i18 = 0;
        for (Object obj : linkedList) {
            int i19 = i18 + 1;
            if (i18 < 0) {
                ph5.c0.p();
                throw null;
            }
            if (qVar.f422746b == ((pz1) obj).getLong(0)) {
                qVar.f422761q = i18 - i17;
            }
            i18 = i19;
        }
        qVar.f422763s = z17;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePresenter", "loadDataImpl isFirstPagePreload:" + z17, null);
        y1 y1Var = this.f378628f;
        if (y1Var == null) {
            return false;
        }
        StringBuilder sb7 = new StringBuilder("loadData presenter:");
        t1 t1Var = y1Var.f378747b;
        sb7.append(t1Var != null ? t1Var.hashCode() : 0);
        sb7.append(", curLoadType:");
        sb7.append(y1Var.f378749d);
        sb7.append(", type:");
        sb7.append(i16);
        sb7.append(", loadType:");
        sb7.append(y1Var.f378749d);
        sb7.append(", loading:");
        sb7.append(y1Var.c());
        sb7.append(", isIgnorePreloadForFeedId=");
        sb7.append(y1.f378742i);
        sb7.append(",thread:");
        sb7.append(Thread.currentThread().getName());
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveDataLoader", sb7.toString(), null);
        if (y1Var.c()) {
            if (y1Var.f378749d == 3 && (i16 == 2 || i16 == 4)) {
                y1Var.f378749d = i16;
            }
            z18 = true;
        } else {
            z18 = false;
        }
        if (z18) {
            return false;
        }
        if (y1.f378742i == qVar.f422746b) {
            y1.f378742i = -1L;
            return false;
        }
        if (!y1Var.b().f105848g) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveDataLoader", "loadData no more", null);
            return false;
        }
        y1Var.f378749d = i16;
        FinderLiveRelatedBaseLoader finderLiveRelatedBaseLoaderB = y1Var.b();
        finderLiveRelatedBaseLoaderB.f105850i = true;
        finderLiveRelatedBaseLoaderB.f105851m = qVar;
        if (y1Var.f378749d == 4) {
            finderLiveRelatedBaseLoaderB.requestRefresh();
        } else {
            BaseFeedLoader.requestLoadMore$default(finderLiveRelatedBaseLoaderB, false, 1, null);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x03eb  */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v21 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void o(v52.u1 r32) {
        /*
            Method dump skipped, instructions count: 1052
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v52.r2.o(v52.u1):void");
    }

    @Override // gj2.a
    public void onDetach() {
        RefreshLoadMoreLayout refreshLoadMoreLayout;
        FinderLiveRelatedLoader finderLiveRelatedLoader;
        u1 u1Var = this.f378627e;
        if (u1Var != null && (refreshLoadMoreLayout = ((FinderLiveViewCallback) u1Var).f105642d) != null) {
            y1 y1Var = this.f378628f;
            if (y1Var != null) {
                Dispatcher dispatcher = y1Var.f378751f;
                if (dispatcher == null) {
                    dispatcher = y1Var.f378752g;
                }
                if (dispatcher != null) {
                    dispatcher.unregister(refreshLoadMoreLayout);
                }
            }
            y1 y1Var2 = this.f378628f;
            if (y1Var2 != null && (finderLiveRelatedLoader = y1Var2.f378752g) != null) {
                finderLiveRelatedLoader.unregister(refreshLoadMoreLayout);
            }
        }
        this.f378627e = null;
        y1 y1Var3 = this.f378628f;
        if (y1Var3 != null) {
            com.tencent.mm.plugin.finder.feed.model.internal.z0 z0Var = y1Var3.f378748c;
            if (z0Var != null) {
                z0Var.a();
            }
            y1Var3.b().f105850i = false;
            y1.f378742i = -1L;
            y1Var3.f378747b = null;
        }
        dead();
    }

    public void r(boolean z16) {
        o2 o2Var;
        ArrayList arrayList;
        oh5.f0 f0Var;
        com.tencent.mm.protobuf.g gVar;
        xd2.q qVar;
        RefreshLoadMoreLayout refreshLoadMoreLayout;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePresenter", "onSideBarStateChanged " + z16, null);
        y1 y1Var = this.f378628f;
        if (y1Var != null) {
            if (y1Var.c()) {
                y1Var.b().f105850i = false;
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveDataLoader", "sideBarStateChanged: " + z16 + ", reset loading", null);
                t1 t1Var = y1Var.f378747b;
                if (t1Var != null) {
                    s65.q3 q3Var = new s65.q3(1);
                    u1 u1Var = ((r2) t1Var).f378627e;
                    if (u1Var != null && (refreshLoadMoreLayout = ((FinderLiveViewCallback) u1Var).f105642d) != null) {
                        refreshLoadMoreLayout.O(q3Var);
                    }
                }
            }
            y1Var.f378750e = z16 ? 1 : 0;
            y1Var.b().f105849h = y1Var.f378750e;
        }
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (!z16) {
            xd2.n nVar = nc.D;
            xd2.m mVarC = nVar != null ? nVar.c() : null;
            o2 o2Var2 = this.f378630h;
            if (mVarC == null || o2Var2 == null) {
                f0Var2 = null;
            } else {
                xd2.n nVar2 = nc.D;
                if (nVar2 == null || (arrayList = nVar2.f422709e) == null) {
                    arrayList = new ArrayList();
                }
                x(arrayList, o2Var2.f378596a, mVarC, o2Var2.f378597b, o2Var2.f378598c);
            }
            if (f0Var2 == null) {
                StringBuilder sb6 = new StringBuilder("hide data?.curLiveData sideBarDataCache is null: ");
                xd2.n nVar3 = nc.D;
                sb6.append(nVar3 != null ? nVar3.c() : null);
                sb6.append(", ");
                sb6.append(this.f378630h);
                o2Var = null;
                com.tencent.mm.sdk.platformtools.m2.e("FinderLivePresenter", sb6.toString(), null);
            } else {
                o2Var = null;
            }
            this.f378630h = o2Var;
            return;
        }
        y1 y1Var2 = this.f378628f;
        FinderLiveRelatedLoader finderLiveRelatedLoader = y1Var2 != null ? y1Var2.f378752g : null;
        if (finderLiveRelatedLoader != null) {
            finderLiveRelatedLoader.f105847f = false;
        }
        xd2.n nVar4 = nc.D;
        xd2.m mVarC2 = nVar4 != null ? nVar4.c() : null;
        xd2.n nVar5 = nc.D;
        ArrayList arrayList2 = nVar5 != null ? nVar5.f422709e : null;
        if (mVarC2 == null || arrayList2 == null) {
            f0Var2 = null;
        } else {
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            com.tencent.mm.sdk.platformtools.m2.j("FinderLivePresenter", "sidebar old curPos:" + v(arrayList2, mVarC2, arrayList3, arrayList4) + ", preList:" + arrayList3.size() + ", sufList:" + arrayList4.size() + ", fullList:" + arrayList2.size(), null);
            xd2.n nVar6 = nc.D;
            this.f378630h = new o2(arrayList3, arrayList4, (nVar6 == null || (qVar = nVar6.f422707c) == null) ? null : qVar.f422745a);
            Context context = this.f378626d;
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context).a(bd2.v.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            bd2.v vVar = (bd2.v) c1VarA;
            bd2.q qVar2 = vVar.f14522f;
            if (qVar2 != null) {
                ArrayList arrayList5 = qVar2.f14495i;
                ArrayList arrayList6 = new ArrayList(ph5.d0.q(arrayList5, 10));
                Iterator it = arrayList5.iterator();
                while (it.hasNext()) {
                    arrayList6.add(((bd2.a) it.next()).f14460d);
                }
                com.tencent.mm.protobuf.g gVar2 = qVar2.f14497k;
                if (gVar2 == null) {
                    qb2.h hVar = (qb2.h) ph5.n0.X(vVar.f14524h);
                    gVar = hVar != null ? hVar.f334417f : null;
                } else {
                    gVar = gVar2;
                }
                ArrayList arrayList7 = new ArrayList();
                arrayList7.addAll(arrayList6);
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = new ArrayList();
                com.tencent.mm.sdk.platformtools.m2.j("FinderLivePresenter", "sidebar new curPos:" + v(arrayList7, mVarC2, arrayList8, arrayList9) + ", preList:" + arrayList8.size() + ", sufList:" + arrayList9.size() + ", fullList:" + arrayList7.size(), null);
                x(arrayList2, arrayList8, mVarC2, arrayList9, gVar);
                f0Var = f0Var2;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("FinderLivePresenter", "currentSideBarJumpInfo is empty!", null);
            }
        }
        if (f0Var2 == null) {
            StringBuilder sb7 = new StringBuilder("show data?.curLiveData liveDataList is null: ");
            xd2.n nVar7 = nc.D;
            sb7.append(nVar7 != null ? nVar7.c() : null);
            sb7.append(", ");
            xd2.n nVar8 = nc.D;
            sb7.append(nVar8 != null ? nVar8.f422709e : null);
            com.tencent.mm.sdk.platformtools.m2.e("FinderLivePresenter", sb7.toString(), null);
        }
    }

    public boolean s(int i16, int i17, tb2.e eVar) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePresenter", "preloadData newPos:" + i16 + ", dataSize:" + i17, null);
        if (this.f378629g) {
            StringBuilder sb6 = new StringBuilder("preloadData, return for hasPreload(");
            nc ncVar = nc.f334681a;
            sb6.append(nc.f334683b);
            sb6.append(')');
            com.tencent.mm.sdk.platformtools.m2.s("FinderLivePresenter", sb6.toString(), null);
            return t(this, eVar, i16, i17);
        }
        this.f378629g = true;
        if (i16 == 0 && i17 <= 1) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLivePresenter", "preloadData", null);
            return k(3, true, eVar, true);
        }
        com.tencent.mm.sdk.platformtools.m2.s("FinderLivePresenter", "preloadData, return for newPos:" + i16 + ", dataSize:" + i17, null);
        return t(this, eVar, i16, i17);
    }

    public final int v(ArrayList arrayList, xd2.m mVar, ArrayList arrayList2, ArrayList arrayList3) {
        Iterator it = arrayList.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            }
            if (((xd2.m) it.next()).f422690d.f64540e == mVar.f422690d.f64540e) {
                break;
            }
            i16++;
        }
        if (i16 > 0) {
            arrayList2.addAll(arrayList.subList(0, i16));
        }
        if (i16 < arrayList.size() - 1) {
            arrayList3.addAll(arrayList.subList(i16 + 1, arrayList.size()));
        }
        return i16;
    }

    public final void x(ArrayList arrayList, ArrayList arrayList2, xd2.m mVar, ArrayList arrayList3, com.tencent.mm.protobuf.g gVar) {
        String str;
        RefreshLoadMoreLayout refreshLoadMoreLayout;
        RecyclerView recyclerView;
        androidx.recyclerview.widget.c2 adapter;
        StringBuilder sb6 = new StringBuilder("sidebar switchList preList:");
        sb6.append(arrayList2.size());
        sb6.append(", sufList:");
        sb6.append(arrayList3.size());
        sb6.append(", lastBuf:");
        sb6.append(gVar != null ? Integer.valueOf(gVar.f181696a.length) : null);
        String str2 = "FinderLivePresenter";
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePresenter", sb6.toString(), null);
        ArrayList arrayList4 = new ArrayList();
        arrayList4.addAll(arrayList);
        arrayList.clear();
        ah0.v.a0(arrayList2, new p2(mVar));
        ah0.v.a0(arrayList3, new q2(mVar));
        StringBuilder sb7 = new StringBuilder("sidebar switchList after filter preList:");
        sb7.append(arrayList2.size());
        sb7.append(", sufList:");
        sb7.append(arrayList3.size());
        sb7.append(", lastBuf:");
        sb7.append(gVar != null ? Integer.valueOf(gVar.f181696a.length) : null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePresenter", sb7.toString(), null);
        arrayList.addAll(arrayList2);
        arrayList.add(mVar);
        arrayList.addAll(arrayList3);
        int size = arrayList2.size();
        Iterator it = arrayList4.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                str = str2;
                i16 = -1;
                break;
            } else {
                str = str2;
                if (((xd2.m) it.next()).f422690d.f64540e == mVar.f422690d.f64540e) {
                    break;
                }
                i16++;
                str2 = str;
            }
        }
        xd2.n nVar = nc.D;
        if (nVar != null) {
            nVar.i(size);
        }
        xd2.n nVar2 = nc.D;
        xd2.q qVar = nVar2 != null ? nVar2.f422707c : null;
        if (qVar != null) {
            qVar.f422745a = gVar;
        }
        u1 u1Var = this.f378627e;
        if (u1Var == null || (refreshLoadMoreLayout = ((FinderLiveViewCallback) u1Var).f105642d) == null || (recyclerView = refreshLoadMoreLayout.getRecyclerView()) == null || (adapter = recyclerView.getAdapter()) == null) {
            return;
        }
        if (i16 < 0) {
            adapter.notifyDataSetChanged();
            return;
        }
        int size2 = (arrayList4.size() - i16) - 1;
        int size3 = arrayList2.size();
        int size4 = arrayList3.size();
        if (i16 > 0) {
            adapter.notifyItemRangeRemoved(0, i16);
        }
        if (size2 > 0) {
            adapter.notifyItemRangeRemoved(1, size2);
        }
        if (size3 > 0) {
            adapter.notifyItemRangeInserted(0, size3);
        }
        if (size4 > 0) {
            adapter.notifyItemRangeInserted(size3 + 1, size4);
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "sidebar notify originCurPos:" + i16 + ", preRemoveCount:" + i16 + ", sufRemoveCount:" + size2 + ", preInsertCount:" + size3 + ", sufInsertCount:" + size4, null);
    }
}
