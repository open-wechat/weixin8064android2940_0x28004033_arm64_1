package hi2;

import ah0.v;
import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import bv4.n0;
import com.tencent.mm.autogen.events.CreateLiveEvent;
import com.tencent.mm.autogen.events.FeedDeleteEvent;
import com.tencent.mm.autogen.events.FeedPostProgressEvent;
import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.autogen.events.FinderLiveUninterestedEvent;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.newloader.FinderDefaultLoaderActions$createLiveListener$1;
import com.tencent.mm.plugin.finder.newloader.FinderDefaultLoaderActions$feedChangeListener$1;
import com.tencent.mm.plugin.finder.newloader.FinderDefaultLoaderActions$feedDeleteListener$1;
import com.tencent.mm.plugin.finder.newloader.FinderDefaultLoaderActions$feedProgressListener$1;
import com.tencent.mm.plugin.finder.newloader.FinderDefaultLoaderActions$liveUninterestedListener$1;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import dl.ha;
import dl.p3;
import dz0.w6;
import hi2.g;
import hi2.h;
import hi2.j;
import hi2.n;
import hi2.o;
import im2.e0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import pp2.f5;
import rj2.p;
import sf2.j5;
import w00.e;
import wq4.al2;

/* loaded from: classes2.dex */
public abstract class o implements im2.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final a1 f261852d;

    /* renamed from: e, reason: collision with root package name */
    public final androidx.lifecycle.y f261853e;

    /* renamed from: f, reason: collision with root package name */
    public final al2 f261854f;

    /* renamed from: g, reason: collision with root package name */
    public final int f261855g;

    /* renamed from: h, reason: collision with root package name */
    public final FinderDefaultLoaderActions$feedDeleteListener$1 f261856h;

    /* renamed from: i, reason: collision with root package name */
    public final FinderDefaultLoaderActions$feedProgressListener$1 f261857i;

    /* renamed from: m, reason: collision with root package name */
    public final FinderDefaultLoaderActions$liveUninterestedListener$1 f261858m;

    /* renamed from: n, reason: collision with root package name */
    public final FinderDefaultLoaderActions$feedChangeListener$1 f261859n;

    /* renamed from: o, reason: collision with root package name */
    public final List f261860o;

    /* renamed from: p, reason: collision with root package name */
    public final FinderDefaultLoaderActions$createLiveListener$1 f261861p;

    /* JADX WARN: Type inference failed for: r3v2, types: [com.tencent.mm.plugin.finder.newloader.FinderDefaultLoaderActions$feedDeleteListener$1] */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.tencent.mm.plugin.finder.newloader.FinderDefaultLoaderActions$feedProgressListener$1] */
    /* JADX WARN: Type inference failed for: r3v4, types: [com.tencent.mm.plugin.finder.newloader.FinderDefaultLoaderActions$liveUninterestedListener$1] */
    /* JADX WARN: Type inference failed for: r3v5, types: [com.tencent.mm.plugin.finder.newloader.FinderDefaultLoaderActions$feedChangeListener$1] */
    /* JADX WARN: Type inference failed for: r3v7, types: [com.tencent.mm.plugin.finder.newloader.FinderDefaultLoaderActions$createLiveListener$1] */
    public o(a1 loader, androidx.lifecycle.y lifeCycleOwner, al2 al2Var, int i16, int i17, kotlin.jvm.internal.i iVar) {
        al2Var = (i17 & 4) != 0 ? null : al2Var;
        i16 = (i17 & 8) != 0 ? 0 : i16;
        kotlin.jvm.internal.o.g(loader, "loader");
        kotlin.jvm.internal.o.g(lifeCycleOwner, "lifeCycleOwner");
        this.f261852d = loader;
        this.f261853e = lifeCycleOwner;
        this.f261854f = al2Var;
        this.f261855g = i16;
        androidx.lifecycle.o lifecycle = lifeCycleOwner.getLifecycle();
        androidx.lifecycle.o oVar = lifecycle.b() != androidx.lifecycle.n.DESTROYED ? lifecycle : null;
        if (oVar != null) {
            oVar.a(new androidx.lifecycle.x() { // from class: com.tencent.mm.plugin.finder.newloader.FinderDefaultLoaderActions$2
                @l0(m.ON_DESTROY)
                public final void onDestroy() {
                    o oVar2 = this.f115303d;
                    oVar2.getClass();
                    ((p) ((e) n0.c(e.class))).getClass();
                    e0.f270956a.r(oVar2);
                    oVar2.f261856h.dead();
                    oVar2.f261858m.dead();
                    oVar2.f261859n.dead();
                    oVar2.f261857i.dead();
                    oVar2.f261861p.dead();
                }
            });
        }
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f261856h = new IListener<FeedDeleteEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.newloader.FinderDefaultLoaderActions$feedDeleteListener$1
            {
                this.__eventId = -108499199;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedDeleteEvent event = (FeedDeleteEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                v.V(new h(event, this.f115306d));
                return false;
            }
        };
        this.f261857i = new IListener<FeedPostProgressEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.newloader.FinderDefaultLoaderActions$feedProgressListener$1
            {
                this.__eventId = 1870727551;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedPostProgressEvent event = (FeedPostProgressEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                StringBuilder sb6 = new StringBuilder("feedProgressListener localId:");
                ha haVar = event.f51597g;
                sb6.append(haVar.f213014a);
                sb6.append(", progress:");
                sb6.append(haVar.f213015b);
                m2.j("Finder.DefaultLoaderActions", sb6.toString(), null);
                long j16 = haVar.f213014a;
                o oVar2 = this.f115307d;
                oVar2.getClass();
                if (j16 <= 0) {
                    return true;
                }
                m2.j("Finder.DefaultLoaderActions", "updateProgressByLocalId localId:" + j16, null);
                v.V(new n(oVar2, j16));
                return true;
            }
        };
        this.f261858m = new IListener<FinderLiveUninterestedEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.newloader.FinderDefaultLoaderActions$liveUninterestedListener$1
            {
                this.__eventId = -1131845930;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderLiveUninterestedEvent event = (FinderLiveUninterestedEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                v.V(new j(this.f115308d, event.f51646g.f212696a));
                return true;
            }
        };
        this.f261859n = new IListener<FeedUpdateEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.newloader.FinderDefaultLoaderActions$feedChangeListener$1
            {
                this.__eventId = 439877283;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedUpdateEvent event = (FeedUpdateEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                v.T(0L, new g(event, this.f115305d));
                return false;
            }
        };
        this.f261860o = new ArrayList();
        this.f261861p = new IListener<CreateLiveEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.newloader.FinderDefaultLoaderActions$createLiveListener$1
            {
                this.__eventId = -1194767550;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                CreateLiveEvent event = (CreateLiveEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                StringBuilder sb6 = new StringBuilder("createLiveListener localId:");
                p3 p3Var = event.f51423g;
                sb6.append(p3Var.f213811a);
                sb6.append(", progress:");
                sb6.append(p3Var.f213812b);
                Object obj = null;
                m2.j("Finder.DefaultLoaderActions", sb6.toString(), null);
                FinderObject finderObject = p3Var.f213811a;
                if (finderObject != null) {
                    o oVar2 = this.f115304d;
                    Iterator it = ((ArrayList) oVar2.f261860o).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (((Number) next).longValue() == finderObject.getId()) {
                            obj = next;
                            break;
                        }
                    }
                    if (obj == null) {
                        ((ArrayList) oVar2.f261860o).add(Long.valueOf(finderObject.getId()));
                        oVar2.f261852d.D3(oVar2.e(FinderItem.Companion.a(finderObject, 0)), 0, true);
                    }
                }
                return true;
            }
        };
    }

    public static final void c(o oVar, BaseFinderFeed baseFinderFeed) {
        oVar.getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.add(-1);
        arrayList.addAll(new ArrayList());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if (iIntValue >= 0) {
                cl2.e0.f24667a.m(baseFinderFeed.getItemId(), iIntValue, baseFinderFeed.getFeedObject().getFeedObject());
            }
        }
    }

    public static /* synthetic */ void g(o oVar, int i16, int i17, Object obj, j5 j5Var, int i18, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: update");
        }
        if ((i18 & 4) != 0) {
            obj = null;
        }
        if ((i18 & 8) != 0) {
            j5Var = null;
        }
        oVar.f(i16, i17, obj, j5Var);
    }

    public static void i(o oVar, long j16, di5.l lVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateItem");
        }
        if ((i16 & 2) != 0) {
            lVar = null;
        }
        oVar.getClass();
        FinderItem finderItemF = dl2.t.f214868a.f(j16);
        if (finderItemF != null) {
            m2.j("Finder.DefaultLoaderActions", "updateItem localId:" + j16 + " itemLoadId:" + finderItemF.getLocalId() + " itemId:" + finderItemF.getId(), null);
            BaseFinderFeed baseFinderFeedE = oVar.e(finderItemF);
            if (lVar != null) {
                lVar.invoke(baseFinderFeedE);
            }
            oVar.h(baseFinderFeedE, true);
        }
    }

    public abstract void d(FeedUpdateEvent feedUpdateEvent);

    public BaseFinderFeed e(FinderItem feedObj) {
        kotlin.jvm.internal.o.g(feedObj, "feedObj");
        return dl2.t.f214868a.p(feedObj);
    }

    public final void f(int i16, int i17, Object obj, j5 j5Var) {
        a1 a1Var = this.f261852d;
        a1Var.getClass();
        d05.e.launch$default(a1Var, null, null, new y0(i16, j5Var, obj, false, a1Var, null), 3, null);
    }

    public final void h(BaseFinderFeed newFeed, boolean z16) {
        kotlin.jvm.internal.o.g(newFeed, "newFeed");
        if (newFeed.getFeedObject().getLocalId() <= 0) {
            return;
        }
        this.f261852d.F3(new i(new m(newFeed, z16, this)));
    }

    @Override // im2.u0
    public void onPostErr(long j16, boolean z16) {
        m2.j("Finder.DefaultLoaderActions", "onPostEnd :" + j16, null);
        i(this, j16, null, 2, null);
    }

    @Override // im2.u0
    public void onPostFakeOk(long j16) {
        i(this, j16, null, 2, null);
    }

    @Override // im2.u0
    public void onPostNotify(long j16, boolean z16) {
        m2.j("Finder.DefaultLoaderActions", "onPostNotify :" + j16, null);
        i(this, j16, null, 2, null);
    }

    @Override // im2.u0
    public void onPostOk(long j16, long j17) {
        BaseFinderFeed baseFinderFeedE = null;
        m2.j("Finder.DefaultLoaderActions", "onPostOk :" + j16, null);
        FinderItem finderItemH = cl2.k.f24702a.h(j17);
        if (finderItemH != null) {
            finderItemH.setLocalId(j16);
        }
        if (finderItemH != null) {
            m2.j("Finder.DefaultLoaderActions", "updateItem localId:" + j16 + " itemLoadId:" + finderItemH.getLocalId() + " itemId:" + finderItemH.getId(), null);
            androidx.lifecycle.c1 c1VarA = d05.u.f207372a.e(w6.class).a(y42.i0.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            y42.i0 i0Var = (y42.i0) c1VarA;
            List listC = ph5.b0.c(finderItemH);
            al2 al2Var = this.f261854f;
            y42.i0.Q3(i0Var, listC, al2Var != null ? al2Var.getInteger(5) : 0, null, 0, null, 28, null);
            baseFinderFeedE = e(finderItemH);
            h(baseFinderFeedE, true);
        }
        if (baseFinderFeedE != null) {
            baseFinderFeedE.X0(true);
        }
    }

    @Override // im2.u0
    public void onPostStart(long j16) {
        m2.j("Finder.DefaultLoaderActions", "onPostStart :" + j16, null);
        FinderItem finderItemF = dl2.t.f214868a.f(j16);
        a1 a1Var = this.f261852d;
        List list = a1Var.f261755d;
        if (finderItemF != null) {
            BaseFinderFeed baseFinderFeedE = e(finderItemF);
            if (baseFinderFeedE.getFeedObject().isMvFeed()) {
                return;
            }
            if (this.f261855g == 1 && baseFinderFeedE.h() == 2) {
                return;
            }
            m2.j("Finder.DefaultLoaderActions", "onPostStart localId " + j16 + " feed " + baseFinderFeedE, null);
            baseFinderFeedE.D1(j42.r.b() ^ true);
            baseFinderFeedE.F1(false);
            if (ph5.n0.X(list) instanceof sf2.g1) {
                ah0.v.V(new k(this, baseFinderFeedE));
            } else {
                a1Var.D3(baseFinderFeedE, 0, true);
            }
            androidx.lifecycle.c1 c1VarA = d05.u.f207372a.e(f5.class).a(y42.i0.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            y42.i0 i0Var = (y42.i0) c1VarA;
            List listC = ph5.b0.c(finderItemF);
            al2 al2Var = this.f261854f;
            y42.i0.Q3(i0Var, listC, al2Var != null ? al2Var.getInteger(5) : 0, null, 0, null, 28, null);
        }
    }
}
