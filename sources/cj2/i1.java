package cj2;

import android.content.Intent;
import android.os.SystemClock;
import com.tencent.mm.autogen.events.FinderNextTabPreloadEvent;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.preload.tabPreload.FinderStreamTabPreloadCore;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.b20;
import com.tencent.mm.plugin.finder.storage.g20;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.plugin.finder.storage.oc0;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.wcdb.core.Database;
import dz0.w6;
import fk2.f3;
import g32.d3;
import g32.e3;
import g32.i3;
import g32.s2;
import g32.w3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.r3;
import nt0.kc;
import oe2.p4;
import pp2.z8;
import rg0.j1;
import to2.w1;
import wq4.al2;
import wq4.cd2;
import wq4.js2;
import wq4.nk2;
import wq4.po2;
import wq4.q04;
import wq4.rk2;
import wq4.rq0;
import wq4.s26;
import wq4.sk2;

/* loaded from: classes2.dex */
public abstract class i1 {

    /* renamed from: w */
    public static final a0 f24092w = new a0(null);

    /* renamed from: x */
    public static final oh5.g f24093x = oh5.h.a(z.f24201d);

    /* renamed from: a */
    public final int f24094a;

    /* renamed from: b */
    public final FinderStreamTabPreloadCore f24095b;

    /* renamed from: c */
    public final String f24096c;

    /* renamed from: d */
    public boolean f24097d;

    /* renamed from: e */
    public final c f24098e;

    /* renamed from: f */
    public final AtomicBoolean f24099f;

    /* renamed from: g */
    public final AtomicBoolean f24100g;

    /* renamed from: h */
    public final AtomicBoolean f24101h;

    /* renamed from: i */
    public final oh5.g f24102i;

    /* renamed from: j */
    public po2 f24103j;

    /* renamed from: k */
    public boolean f24104k;

    /* renamed from: l */
    public final oh5.g f24105l;

    /* renamed from: m */
    public final oh5.g f24106m;

    /* renamed from: n */
    public long f24107n;

    /* renamed from: o */
    public final o0 f24108o;

    /* renamed from: p */
    public final oh5.g f24109p;

    /* renamed from: q */
    public final ReentrantLock f24110q;

    /* renamed from: r */
    public final Condition f24111r;

    /* renamed from: s */
    public final x f24112s;

    /* renamed from: t */
    public d3 f24113t;

    /* renamed from: u */
    public final c0 f24114u;

    /* renamed from: v */
    public final c0 f24115v;

    public i1(int i16, FinderStreamTabPreloadCore core) {
        kotlin.jvm.internal.o.g(core, "core");
        this.f24094a = i16;
        this.f24095b = core;
        String str = "Finder.TabPreloadWorker#" + i16;
        this.f24096c = str;
        this.f24098e = new c(str);
        this.f24099f = new AtomicBoolean(true);
        this.f24100g = new AtomicBoolean(false);
        this.f24101h = new AtomicBoolean(false);
        this.f24102i = oh5.h.a(x0.f24197d);
        this.f24103j = core.E3();
        this.f24104k = true;
        this.f24105l = oh5.h.a(c1.f24044d);
        this.f24106m = oh5.h.a(b1.f24038d);
        this.f24108o = new o0(this);
        this.f24109p = oh5.h.a(new w0(this));
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f24110q = reentrantLock;
        this.f24111r = reentrantLock.newCondition();
        this.f24112s = new x(this, i16);
        this.f24114u = new c0(false);
        this.f24115v = new c0(false);
    }

    public static final void a(i1 i1Var, s2 s2Var, d0 d0Var, int i16, ra raVar) {
        boolean z16;
        boolean z17;
        int i17;
        int i18;
        nk2 nk2Var;
        nk2 nk2Var2;
        i1Var.getClass();
        a20 a20Var = a20.f118939a;
        if (((Boolean) a20Var.G().p()).booleanValue()) {
            z16 = true;
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            z16 = false;
        }
        if (z16 || vs4.c.a()) {
            z17 = true;
        } else {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            z17 = false;
        }
        int i19 = i1Var.f24094a;
        if (z17 && i19 == 4) {
            if (oc0.f120146a.D() ? ((Boolean) g20.f119691a.d(a20Var, "\u89c6\u9891\u53f7\u63a8\u8350\u9875\u9884\u52a0\u8f7d\u4fe1\u606f\u5c55\u793a", Boolean.FALSE, new b20("FINDER_PRELOAD_FEED_COPY_SWITCH_ON"))).booleanValue() : ((Boolean) ((q32.a) ((oh5.n) oc0.f120156g).getValue()).p()).booleanValue()) {
                ah0.v.V(new g1(s2Var));
            }
        }
        long j16 = i1Var.f24107n;
        String str3 = i1Var.f24096c;
        if (j16 == 0 || !((Boolean) ((oh5.n) i1Var.f24105l).getValue()).booleanValue() || s2Var.getList(1) == null) {
            i17 = i19;
        } else {
            i17 = i19;
            long j17 = i1Var.f24107n;
            LinkedList list = s2Var.getList(1);
            kotlin.jvm.internal.o.f(list, "getObject(...)");
            m2.j(str3, "setCacheWithPreload removeWaitingFeed " + ah0.v.t(i1Var.f24107n) + " suc=" + i1Var.v(j17, list), null);
        }
        x xVar = i1Var.f24112s;
        xVar.f24186b = s2Var;
        xVar.f24193i = s2Var.getByteString(2);
        b0 b0Var = new b0();
        b0Var.f24035b = i16;
        b0Var.f24034a = (raVar == null || (nk2Var2 = raVar.N) == null) ? 0L : nk2Var2.getLong(3);
        b0Var.f24037d = (raVar == null || (nk2Var = raVar.N) == null) ? -1 : nk2Var.getInteger(17);
        b0Var.f24036c = 0L;
        xVar.f24188d = b0Var;
        xVar.f24187c = d0Var;
        d0 d0Var2 = d0.f24052o;
        if (d0Var == d0Var2) {
            FinderNextTabPreloadEvent finderNextTabPreloadEvent = new FinderNextTabPreloadEvent();
            i18 = i17;
            finderNextTabPreloadEvent.f51659g.f214083a = i18;
            finderNextTabPreloadEvent.e();
            if (((Boolean) ((o32.g) ((oh5.n) a20.f119086jc).getValue()).p()).booleanValue()) {
                return;
            }
        } else {
            i18 = i17;
        }
        boolean z18 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_preload_video_for_preload_refresh_enable, 1) == 1;
        m2.j("FinderConfig", "[GET] isEnablePreloadVideoForPreloadStream=" + z18, null);
        if (z18) {
            boolean zBooleanValue = ((Boolean) ((o32.g) ((oh5.n) a20.f119116lc).getValue()).p()).booleanValue();
            oh5.g gVar = i1Var.f24109p;
            if (!zBooleanValue || d0Var == d0Var2) {
                LinkedList list2 = s2Var.getList(1);
                kotlin.jvm.internal.o.f(list2, "getObject(...)");
                FinderObject finderObject = (FinderObject) ph5.n0.X(list2);
                if (finderObject != null) {
                    BaseFinderFeed baseFinderFeedP = dl2.t.f214868a.p(FinderItem.Companion.a(finderObject, j42.y.d(i18)));
                    LinkedList linkedList = new LinkedList();
                    linkedList.addAll(baseFinderFeedP.getFeedObject().getMediaList());
                    oh5.l lVar = new oh5.l(baseFinderFeedP, ph5.n0.T0(linkedList));
                    LinkedList linkedList2 = new LinkedList();
                    linkedList2.add(lVar);
                    dj2.m mVar = (dj2.m) ph5.n0.X(((ej2.b0) ((oh5.n) gVar).getValue()).f(new s64.b(1, -1, j42.y.b(i18), i16 == 6 || i16 == 9 || i16 == 20 || i16 == 8 ? 2 : 5, 0L, null, 0, 112, null), FeedData.Companion.b(baseFinderFeedP.getFeedObject()), ph5.n0.T0(linkedList2), 1000));
                    if (mVar != null) {
                        String str4 = mVar.Z1;
                        kotlin.jvm.internal.o.g(str4, "<set-?>");
                        s2Var.f235707p = str4;
                    }
                    m2.j(str3, "setCacheWithPreload: preload mediaId=" + s2Var.f235707p, null);
                    return;
                }
                return;
            }
            int i26 = ((w6) bv4.n0.c(w6.class)).Qd().V;
            if (i26 < 1) {
                i26 = 1;
            }
            if (i26 <= 0) {
                m2.s(str3, "setCacheWithPreload preload return for " + i26, null);
                return;
            }
            LinkedList linkedList3 = new LinkedList();
            LinkedList linkedList4 = new LinkedList();
            LinkedList list3 = s2Var.getList(1);
            if (list3 != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list3) {
                    FinderObject finderObject2 = (FinderObject) obj;
                    kotlin.jvm.internal.o.d(finderObject2);
                    if (j42.i0.i(finderObject2) == 4) {
                        arrayList.add(obj);
                    }
                }
                if (!(!arrayList.isEmpty())) {
                    arrayList = null;
                }
                if (arrayList != null) {
                    int size = arrayList.size();
                    if (i26 > size) {
                        i26 = size;
                    }
                    int i27 = 0;
                    for (Object obj2 : arrayList.subList(0, i26)) {
                        int i28 = i27 + 1;
                        if (i27 < 0) {
                            ph5.c0.p();
                            throw null;
                        }
                        FinderObject finderObject3 = (FinderObject) obj2;
                        o30 o30Var = FinderItem.Companion;
                        kotlin.jvm.internal.o.d(finderObject3);
                        BaseFinderFeed baseFinderFeedP2 = dl2.t.f214868a.p(o30Var.a(finderObject3, j42.y.d(i18)));
                        linkedList3.add(baseFinderFeedP2);
                        LinkedList linkedList5 = new LinkedList();
                        linkedList5.addAll(baseFinderFeedP2.getFeedObject().getMediaList());
                        linkedList4.add(new oh5.l(baseFinderFeedP2, ph5.n0.T0(linkedList5)));
                        i27 = i28;
                    }
                }
            }
            if (linkedList3.isEmpty()) {
                return;
            }
            dj2.m mVar2 = (dj2.m) ph5.n0.X(((ej2.b0) ((oh5.n) gVar).getValue()).f(new s64.b(1, -1, j42.y.b(i18), i16 == 6 || i16 == 9 || i16 == 20 || i16 == 8 ? 2 : 5, 0L, null, 0, 112, null), FeedData.Companion.b(((BaseFinderFeed) linkedList3.getFirst()).getFeedObject()), ph5.n0.T0(linkedList4), 1000));
            if (mVar2 != null) {
                String str5 = mVar2.Z1;
                kotlin.jvm.internal.o.g(str5, "<set-?>");
                s2Var.f235707p = str5;
                ah0.v.T(0L, new h1(i1Var, linkedList3, mVar2));
            }
            m2.j(str3, "setCacheWithPreload: new preload mediaId=" + s2Var.f235707p, null);
        }
    }

    public static /* synthetic */ void r(i1 i1Var, d0 d0Var, Intent intent, di5.l lVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: preload");
        }
        if ((i16 & 2) != 0) {
            intent = null;
        }
        i1Var.q(d0Var, intent, lVar);
    }

    public static s2 w(i1 i1Var, int i16, boolean z16, di5.a aVar, int i17, Object obj) throws Throwable {
        x xVar;
        String strL;
        String strB;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestCache");
        }
        boolean z17 = (i17 & 2) != 0 ? true : z16;
        di5.a aVar2 = (i17 & 4) != 0 ? null : aVar;
        StringBuilder sb6 = new StringBuilder("requestCache: scene=");
        int i18 = i1Var.f24094a;
        sb6.append(i18);
        sb6.append(", isPreloading:");
        c0 c0Var = i1Var.f24114u;
        sb6.append(c0Var);
        sb6.append(" cache=");
        x xVar2 = i1Var.f24112s;
        sb6.append(xVar2);
        sb6.append(" isLocked=");
        ReentrantLock reentrantLock = i1Var.f24110q;
        sb6.append(reentrantLock.isLocked());
        sb6.append(" fakeWaitForRefresh=");
        a20 a20Var = a20.f118939a;
        sb6.append(((Number) a20Var.a1().p()).longValue());
        sb6.append("ms ");
        String string = sb6.toString();
        String str = i1Var.f24096c;
        m2.j(str, string, null);
        boolean z18 = c0Var.f24042a;
        if (z17) {
            reentrantLock.lock();
            try {
                boolean z19 = c0Var.f24042a;
                Condition condition = i1Var.f24111r;
                if (z19) {
                    if (aVar2 != null) {
                        aVar2.invoke();
                    }
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    condition.await(1L, TimeUnit.MINUTES);
                    long jLongValue = ((Number) a20Var.a1().p()).longValue() - (SystemClock.uptimeMillis() - jUptimeMillis);
                    m2.j(str, "requestCache: loading delay = " + jLongValue + ", tabType = " + i18 + ", pullType = " + i16, null);
                    if (jLongValue > 0) {
                        condition.await(jLongValue, TimeUnit.MILLISECONDS);
                    }
                } else if (i1Var.c()) {
                    m2.j(str, "requestCache: force wait " + ((Number) a20Var.a1().p()).longValue() + "ms, tabType = " + i18 + ", pullType = " + i16, null);
                    condition.await(((Number) a20Var.a1().p()).longValue(), TimeUnit.MILLISECONDS);
                }
            } finally {
                reentrantLock.unlock();
            }
        }
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        h0Var.f292782d = xVar2.f24186b;
        m2.j(str, "requestCache: source = " + xVar2.f24187c + ", result = " + h0Var.f292782d + " tabType = " + i18 + ", pullType = " + i16 + ", waitLoading=" + z17, null);
        if (!(xVar2.f24187c == d0.f24051n)) {
            s2 s2Var = (s2) h0Var.f292782d;
            if (s2Var != null) {
                androidx.lifecycle.c1 c1VarA = d05.u.f207372a.e(w6.class).a(w1.class);
                kotlin.jvm.internal.o.f(c1VarA, "get(...)");
                LinkedList list = s2Var.getList(1);
                kotlin.jvm.internal.o.f(list, "getObject(...)");
                ah0.v.c0(list, new d1(h0Var, (w1) c1VarA, i1Var));
                int iIntValue = ((Number) ((o32.g) ((oh5.n) a20.f119224t0).getValue()).p()).intValue();
                if (s2Var.getList(1).size() < iIntValue) {
                    m2.s(str, "requestCache: cache after filter read feed is less than " + iIntValue + ", abandon it", null);
                    StringBuilder sb7 = new StringBuilder("cacheTooLess");
                    sb7.append(iIntValue);
                    i1Var.e(true, sb7.toString());
                    h0Var.f292782d = null;
                }
            }
            boolean z26 = h0Var.f292782d != null;
            long j16 = xVar2.f24192h;
            if (i16 == 0) {
                xVar = xVar2;
                ql3.f fVar = ql3.f.INSTANCE;
                fVar.idkeyStat(1421L, i1Var.k(i18) + 1, 1L, false);
                if (z26) {
                    fVar.idkeyStat(1421L, i1Var.k(i18) + 3, 1L, false);
                } else {
                    fVar.idkeyStat(1421L, i1Var.k(i18) + 2, 1L, false);
                }
            } else if (i16 != 1) {
                xVar = xVar2;
            } else {
                ql3.f fVar2 = ql3.f.INSTANCE;
                xVar = xVar2;
                fVar2.idkeyStat(1421L, 4 + i1Var.k(i18), 1L, false);
                if (z26) {
                    fVar2.idkeyStat(1421L, 6 + i1Var.k(i18), 1L, false);
                } else {
                    fVar2.idkeyStat(1421L, 5 + i1Var.k(i18), 1L, false);
                }
            }
            ql3.f fVar3 = ql3.f.INSTANCE;
            fVar3.idkeyStat(1421L, i1Var.k(i18) + 7, 1L, false);
            if (z26) {
                fVar3.idkeyStat(1421L, i1Var.k(i18) + 9, 1L, false);
                fVar3.idkeyStat(1421L, i1Var.k(i18) + 10, j16 + 1, false);
            } else {
                fVar3.idkeyStat(1421L, i1Var.k(i18) + 8, 1L, false);
            }
            s2 s2Var2 = (s2) h0Var.f292782d;
            if (s2Var2 != null) {
                com.tencent.mm.protobuf.g byteString = s2Var2.getByteString(2);
                x xVar3 = xVar;
                int i19 = xVar3.f24185a;
                new g32.s(i19, byteString).j();
                g.a(g.f24080a, 0, 0, 2, 0, false, 0, false, 123, null);
                LinkedList list2 = s2Var2.getList(1);
                kotlin.jvm.internal.o.f(list2, "getObject(...)");
                ArrayList arrayList = new ArrayList(ph5.d0.q(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(Long.valueOf(((FinderObject) it.next()).getId()));
                }
                new g32.e(0, i19, arrayList, s2Var2.getByteString(2)).j();
                o oVar = o.f24156a;
                n nVar = n.f24150f;
                d0 d0Var = xVar3.f24187c;
                int i26 = i1Var.f24094a;
                b0 b0Var = xVar3.f24188d;
                if (b0Var == null) {
                    b0Var = new b0();
                }
                oVar.a(nVar, d0Var, i26, b0Var, i1Var.f24103j, (64 & 32) != 0 ? 0 : d0Var != null ? d0Var.f24057e : 0, (64 & 64) != 0 ? "" : null);
                if (i16 == 0) {
                    e3.a(s2Var2, i19, str);
                    r2 r2VarD = j1.u().d();
                    y2 y2VarC = j42.y.c(i19);
                    if (s2Var2.getByteString(2) == null) {
                        strL = null;
                    } else {
                        com.tencent.mm.protobuf.g byteString2 = s2Var2.getByteString(2);
                        strL = x8.l(byteString2 != null ? byteString2.g() : null);
                    }
                    r2VarD.x(y2VarC, strL);
                    StringBuilder sb8 = new StringBuilder("requestCache: lastBufferSize=");
                    com.tencent.mm.protobuf.g byteString3 = s2Var2.getByteString(2);
                    sb8.append(byteString3 != null ? Integer.valueOf(byteString3.f181696a.length) : null);
                    sb8.append(", lastBuffer=");
                    if (s2Var2.getByteString(2) == null) {
                        strB = "null";
                    } else {
                        com.tencent.mm.protobuf.g byteString4 = s2Var2.getByteString(2);
                        strB = z2.b(byteString4 != null ? byteString4.f181696a : null);
                    }
                    sb8.append(strB);
                    m2.j(str, sb8.toString(), null);
                }
                a20 a20Var2 = a20.f118939a;
                if (((Number) ((o32.g) ((oh5.n) a20.f119070ib).getValue()).p()).intValue() == 1 && i18 == 4) {
                    LinkedList list3 = s2Var2.getList(1);
                    kotlin.jvm.internal.o.f(list3, "getObject(...)");
                    new i3(list3, s2Var2.getByteString(2)).j();
                    StringBuilder sb9 = new StringBuilder("requestCache isLoading:");
                    sb9.append(z18);
                    sb9.append(" reRank ");
                    LinkedList list4 = s2Var2.getList(1);
                    kotlin.jvm.internal.o.f(list4, "getObject(...)");
                    ArrayList arrayList2 = new ArrayList(ph5.d0.q(list4, 10));
                    Iterator it5 = list4.iterator();
                    while (it5.hasNext()) {
                        arrayList2.add(j42.i0.l((FinderObject) it5.next()));
                    }
                    sb9.append(arrayList2);
                    m2.j(str, sb9.toString(), null);
                }
            }
        }
        i1Var.e(false, "requestCache");
        return (s2) h0Var.f292782d;
    }

    public void b() {
        ReentrantLock reentrantLock = this.f24110q;
        reentrantLock.lock();
        try {
            d3 d3Var = this.f24113t;
            if (d3Var != null) {
                d3Var.b();
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean c() throws Throwable {
        x xVar = this.f24112s;
        if (xVar.f24186b == null) {
            return false;
        }
        long jC = kc.c() - xVar.f24190f;
        FinderStreamTabPreloadCore finderStreamTabPreloadCore = this.f24095b;
        int i16 = this.f24094a;
        boolean z16 = jC <= finderStreamTabPreloadCore.A3(i16) || xVar.f24190f == 0;
        m2.j(this.f24096c, "checkCacheValid: isCacheValid = " + z16 + ", tabType = " + i16 + ", cache.lastTime = " + xVar.f24190f, null);
        if (!z16) {
            e(true, "cacheInvalid");
        }
        return z16;
    }

    public final void d(String str) {
        oh5.f0 f0Var;
        boolean z16;
        nk2 nk2Var;
        d0 d0Var;
        boolean z17 = this.f24099f.get();
        StringBuilder sb6 = new StringBuilder("checkPreloadVideoPlayer: checkSource=");
        sb6.append(str);
        sb6.append(", hasCache=");
        x xVar = this.f24112s;
        sb6.append(xVar.f24186b != null);
        sb6.append(", preloadMediaId=");
        s2 s2Var = xVar.f24186b;
        sb6.append(s2Var != null ? s2Var.f235707p : null);
        sb6.append(", isBackground=");
        sb6.append(z17);
        sb6.append(", isInFinder=");
        sb6.append(this.f24097d);
        sb6.append(", tabType=");
        int i16 = xVar.f24185a;
        sb6.append(i16);
        sb6.append(", preloadSource=");
        sb6.append(xVar.f24187c);
        String string = sb6.toString();
        String str2 = this.f24096c;
        m2.j(str2, string, null);
        if (z17 || this.f24097d) {
            return;
        }
        s2 s2Var2 = xVar.f24186b;
        if (s2Var2 != null) {
            String mediaId = s2Var2.f235707p;
            kotlin.jvm.internal.o.g(mediaId, "mediaId");
            p4 p4Var = f.f24071c;
            if (kotlin.jvm.internal.o.b(mediaId, p4Var != null ? p4Var.m() : null)) {
                m2.j(str2, "checkPreloadVideoPlayer: return, has preload player, checkSource=" + str, null);
                return;
            }
            if (i16 == 4 && ((d0Var = xVar.f24187c) == d0.f24046f || d0Var == d0.f24050m || d0Var == d0.f24048h || d0Var == d0.f24054q)) {
                LinkedList list = s2Var2.getList(1);
                kotlin.jvm.internal.o.f(list, "getObject(...)");
                FinderObject finderObject = (FinderObject) ph5.n0.X(list);
                if (finderObject == null) {
                    m2.e(str2, "checkPreloadVideoPlayer: error finder object is null", null);
                    return;
                }
                l(FinderItem.Companion.a(finderObject, j42.y.d(this.f24094a)), s2Var2.f235707p, "PreloadCache");
            }
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null && i16 == 4) {
            a20 a20Var = a20.f118939a;
            if (((Number) ((o32.g) ((oh5.n) a20.J5).getValue()).p()).intValue() != 0) {
                ra raVarI0 = j().I0("FinderEntrance");
                if (raVarI0 == null) {
                    m2.j(str2, "checkPreloadRedDotFeedVideo: entrance red dot is null", null);
                } else {
                    long j16 = raVarI0.N.getLong(3);
                    FinderItem finderItemH = cl2.k.f24702a.h(j16);
                    boolean z18 = finderItemH != null && finderItemH.isUrlValid();
                    if (!(f24092w.a(raVarI0, "preloadRedDotVideo") && z18) || finderItemH == null) {
                        StringBuilder sb7 = new StringBuilder("checkPreloadRedDotFeedVideo: existCache=");
                        sb7.append(finderItemH != null);
                        sb7.append(", isUrlValid=");
                        sb7.append(z18);
                        sb7.append(", objectId=");
                        sb7.append(ah0.v.t(j16));
                        m2.j(str2, sb7.toString(), null);
                    } else {
                        BaseFinderFeed baseFinderFeedP = dl2.t.f214868a.p(finderItemH);
                        q04 first = baseFinderFeedP.getFeedObject().getMediaList().getFirst();
                        ej2.h hVar = ej2.h.f221756a;
                        long itemId = baseFinderFeedP.getItemId();
                        kotlin.jvm.internal.o.d(first);
                        p4 p4VarC = hVar.c(itemId, first, true);
                        String strM = p4VarC.m();
                        f fVar = f.f24069a;
                        if (fVar.a(strM)) {
                            m2.j(str2, "checkPreloadRedDotFeedVideo: has already preload player, mediaId=" + strM + ", feedId=" + ah0.v.t(baseFinderFeedP.getItemId()), null);
                        } else {
                            m2.j(str2, "checkPreloadRedDotFeedVideo: prepare video, mediaId=" + strM + ", feedId=" + ah0.v.t(baseFinderFeedP.getItemId()), null);
                            fVar.c(p4VarC, FeedData.Companion.a(baseFinderFeedP));
                        }
                        z16 = true;
                    }
                }
                z16 = false;
            } else {
                z16 = false;
            }
            if (z16) {
                return;
            }
            if (a20Var.m1() || a20Var.X().f119940b > 0) {
                ra raVarI02 = j().I0("FinderEntrance");
                int integer = (raVarI02 == null || (nk2Var = raVarI02.N) == null) ? 0 : nk2Var.getInteger(22);
                if (!(raVarI02 != null) || integer == 1) {
                    kotlinx.coroutines.l.d(kotlinx.coroutines.y0.a(((b3) r3.a(null, 1, null)).plus(p1.f293216c)), null, null, new g0(this, null), 3, null);
                    return;
                }
                m2.j(str2, "checkPreloadUnreadFeedVideo: refreshPrefetchStatus=" + integer, null);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0079  */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [cj2.b0, cj2.d0, g32.s2] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean e(boolean r19, java.lang.String r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 305
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cj2.i1.e(boolean, java.lang.String):boolean");
    }

    public final long f() {
        long jC3;
        d0 preloadSource = h();
        kotlin.jvm.internal.o.g(preloadSource, "preloadSource");
        d0 d0Var = d0.f24054q;
        x xVar = this.f24112s;
        int i16 = this.f24094a;
        FinderStreamTabPreloadCore finderStreamTabPreloadCore = this.f24095b;
        if (preloadSource == d0Var) {
            boolean z16 = xVar.f24186b != null;
            if (i16 != 4) {
                finderStreamTabPreloadCore.getClass();
            } else {
                jC3 = finderStreamTabPreloadCore.E3().getInteger(33) * 1000;
                if (jC3 > 0 && z16) {
                    long jA3 = finderStreamTabPreloadCore.A3(i16);
                    m2.j("Finder.StreamTabPreloadCore", "getForegroundPreloadIntervalTime: get cache valid time, tabType=" + i16 + " prefetchInterval=" + jC3 + "ms cacheValidTime=" + jA3 + "ms", null);
                    if (jA3 > 0 && jA3 > jC3) {
                        jC3 = jA3;
                    }
                }
                m2.j("Finder.StreamTabPreloadCore", "getForegroundPreloadIntervalTime: tabType=" + i16 + " time=" + jC3 + "ms ", null);
                if (jC3 <= 0) {
                }
            }
            jC3 = Database.DictDefaultMatchValue;
        } else {
            jC3 = finderStreamTabPreloadCore.C3(i16, preloadSource == d0.f24046f, xVar.f24186b != null);
        }
        String str = this.f24096c;
        m2.j(str, "getNextTime: preloadSource = " + preloadSource + ", isAiRedDot = false", null);
        if (xVar.f24194j > 1) {
            long jPow = (long) (jC3 * ((float) Math.pow(2.0f, r1 - 1)));
            if (jPow > 3600000) {
                jPow = 3600000;
            }
            m2.j(str, "getNextTime: cgi fail downgrade, failDelayInterval=" + jPow + ", current expired=" + jC3 + ", cgiFailRetryCnt=" + xVar.f24194j, null);
            jC3 = jPow;
        }
        long jC = kc.c();
        long j16 = xVar.f24190f;
        if (j16 > 0 || jC3 == Database.DictDefaultMatchValue) {
            return jC3 - (jC - j16);
        }
        return 0L;
    }

    public d0 g() {
        return d0.f24048h;
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final cj2.d0 h() {
        /*
            r8 = this;
            boolean r0 = r8.n()
            if (r0 == 0) goto L11
            java.util.concurrent.atomic.AtomicBoolean r0 = r8.f24101h
            boolean r0 = r0.get()
            if (r0 != 0) goto L11
            cj2.d0 r0 = cj2.d0.f24054q
            return r0
        L11:
            pp2.z8 r0 = r8.j()
            java.lang.String r1 = "FinderEntrance"
            com.tencent.mm.plugin.finder.extension.reddot.ra r0 = r0.I0(r1)
            r2 = 0
            if (r0 == 0) goto L23
            wq4.kr2 r1 = r0.P0(r1)
            goto L24
        L23:
            r1 = r2
        L24:
            if (r0 == 0) goto L31
            wq4.nk2 r3 = r0.N
            if (r3 == 0) goto L31
            r4 = 9
            int r3 = r3.getInteger(r4)
            goto L32
        L31:
            r3 = -1
        L32:
            r4 = 17
            cj2.x r5 = r8.f24112s
            if (r0 == 0) goto L5c
            if (r1 == 0) goto L5c
            int r1 = r8.f24094a
            if (r1 != r3) goto L5c
            oh5.g r1 = cj2.i1.f24093x
            oh5.n r1 = (oh5.n) r1
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            r6 = 1
            if (r1 != 0) goto L57
            wq4.nk2 r1 = r0.N
            int r1 = r1.getInteger(r4)
            if (r1 != r6) goto L5c
        L57:
            g32.s2 r1 = r5.f24186b
            if (r1 != 0) goto L5c
            goto L5d
        L5c:
            r6 = 0
        L5d:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r7 = "getOutsidePreloadSource: isRedDotPreload = "
            r1.<init>(r7)
            r1.append(r6)
            java.lang.String r7 = ", redDotTabType="
            r1.append(r7)
            r1.append(r3)
            java.lang.String r3 = ", redDotExt.pre_load="
            r1.append(r3)
            if (r0 == 0) goto L83
            wq4.nk2 r3 = r0.N
            if (r3 == 0) goto L83
            int r3 = r3.getInteger(r4)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            goto L84
        L83:
            r3 = r2
        L84:
            r1.append(r3)
            java.lang.String r3 = ", cache.resp="
            r1.append(r3)
            g32.s2 r3 = r5.f24186b
            r1.append(r3)
            java.lang.String r3 = ", tipsId="
            r1.append(r3)
            if (r0 == 0) goto L9b
            java.lang.String r3 = r0.field_tipsId
            goto L9c
        L9b:
            r3 = r2
        L9c:
            r1.append(r3)
            java.lang.String r3 = ", redDotObjectId="
            r1.append(r3)
            if (r0 == 0) goto Lb0
            wq4.nk2 r0 = r0.N
            if (r0 == 0) goto Lb0
            r3 = 3
            long r3 = r0.getLong(r3)
            goto Lb2
        Lb0:
            r3 = 0
        Lb2:
            java.lang.String r0 = ah0.v.t(r3)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = r8.f24096c
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            if (r6 == 0) goto Lc7
            cj2.d0 r0 = cj2.d0.f24046f
            goto Lcb
        Lc7:
            cj2.d0 r0 = r8.g()
        Lcb:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: cj2.i1.h():cj2.d0");
    }

    public final int i(d0 source) {
        kotlin.jvm.internal.o.g(source, "source");
        switch (source.ordinal()) {
            case 0:
            case 2:
                return 6;
            case 1:
                return 7;
            case 3:
                return 5;
            case 4:
                return 8;
            case 5:
                return 0;
            case 6:
                return 17;
            case 7:
            default:
                return 9;
            case 8:
                return 20;
        }
    }

    public final z8 j() {
        return (z8) ((oh5.n) this.f24102i).getValue();
    }

    public final long k(int i16) {
        if (i16 == 1) {
            return 20L;
        }
        if (i16 == 2) {
            return 60L;
        }
        if (i16 == 3) {
            return 0L;
        }
        if (i16 != 4) {
            return i16 != 35 ? 0L : 80L;
        }
        return 40L;
    }

    public final void l(FinderItem finderItem, String str, String str2) {
        oh5.f0 f0Var;
        f fVar = f.f24069a;
        boolean zA = fVar.a(str);
        String str3 = this.f24096c;
        if (zA) {
            m2.j(str3, "innerPreloadPlayer: has already preload player, source=" + str2 + ", mediaId=" + str, null);
            return;
        }
        if (!finderItem.isVideo()) {
            m2.j(str3, "innerPreloadPlayer: return for type:" + finderItem.getMediaType() + ", source=" + str2 + ", mediaId=" + str, null);
            return;
        }
        sf2.d3 d3VarC = dl2.w.c(dl2.w.f214876a, str, false, false, false, 14, null);
        if (!d3VarC.L0()) {
            d3VarC = null;
        }
        if (d3VarC != null) {
            FeedData feedDataB = FeedData.Companion.b(finderItem);
            q04 first = feedDataB.getMediaList().getFirst();
            kotlin.jvm.internal.o.f(first, "getFirst(...)");
            p4 p4Var = new p4(first, zi2.l.X.c(d3VarC.field_fileFormat), d3VarC.field_fileFormat, d3VarC.field_reqFormat, d3VarC.field_dynamicRangeType, null, d3VarC.field_isHlsSpec, null, 160, null);
            m2.j(str3, "innerPreloadPlayer: preload success, source=" + str2 + ", mediaId=" + str + ", feedId=" + ah0.v.t(finderItem.getId()), null);
            fVar.c(p4Var, feedDataB);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.s(str3, "innerPreloadPlayer: do not have preload media, source=" + str2 + ", mediaId=" + str, null);
        }
    }

    public boolean m(d0 source, s2 resp) {
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(resp, "resp");
        return true;
    }

    public final boolean n() {
        return this.f24095b.E3().getBoolean(32) && this.f24103j.getInteger(33) > 0;
    }

    public boolean o(d0 source, String log) {
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(log, "log");
        StringBuilder sb6 = new StringBuilder("[isValid] isEnableScene=");
        AtomicBoolean atomicBoolean = this.f24100g;
        sb6.append(atomicBoolean);
        sb6.append(" isBackground=");
        AtomicBoolean atomicBoolean2 = this.f24099f;
        sb6.append(atomicBoolean2);
        sb6.append(" isInFinder=");
        sb6.append(this.f24097d);
        sb6.append(" source=");
        sb6.append(source);
        sb6.append(' ');
        sb6.append(log);
        m2.j(this.f24096c, sb6.toString(), null);
        return (source == d0.f24046f || source == d0.f24050m || source == d0.f24048h || source == d0.f24051n || source == d0.f24054q) ? (this.f24097d || !atomicBoolean.get() || atomicBoolean2.get()) ? false : true : this.f24097d && atomicBoolean.get() && !atomicBoolean2.get();
    }

    public void p(int i16, po2 serverConfig) {
        kotlin.jvm.internal.o.g(serverConfig, "serverConfig");
        StringBuilder sb6 = new StringBuilder("[performServerConfigChanged] fromTabType=");
        sb6.append(i16);
        sb6.append(" serverConfig=");
        sb6.append("[" + serverConfig.getInteger(0) + ", " + serverConfig.getInteger(1) + ", " + serverConfig.getInteger(2) + ", " + serverConfig.getInteger(3) + ", " + serverConfig.getInteger(4) + ", " + serverConfig.getInteger(5) + ", " + serverConfig.getInteger(6) + ", " + serverConfig.getInteger(7) + ", " + serverConfig.getInteger(8) + ", " + serverConfig.getInteger(9) + ", " + serverConfig.getInteger(10) + ", " + serverConfig.getInteger(11) + ", " + serverConfig.getInteger(12) + ", " + serverConfig.getInteger(13) + ", " + serverConfig.getInteger(14) + ", " + serverConfig.getInteger(15) + ", " + serverConfig.getBoolean(16) + ", new: " + serverConfig.getInteger(20) + ", " + serverConfig.getInteger(21) + ", " + serverConfig.getInteger(22) + ", " + serverConfig.getInteger(23) + ", valid: " + serverConfig.getInteger(24) + ", " + serverConfig.getInteger(25) + ", " + serverConfig.getInteger(26) + ", " + serverConfig.getInteger(27) + ", tabPrefetch:" + serverConfig.getInteger(30) + ", frontend_prefetch_switch:" + serverConfig.getBoolean(32) + " frontend_prefetch_interval_sec:" + serverConfig.getInteger(33) + " reddot_frontend_prefetch_switch:" + serverConfig.getBoolean(35) + ']');
        m2.j(this.f24096c, sb6.toString(), null);
        this.f24103j = serverConfig;
    }

    /* JADX WARN: Removed duplicated region for block: B:182:0x01c0 A[Catch: all -> 0x039c, TryCatch #3 {all -> 0x039c, blocks: (B:175:0x0182, B:177:0x0188, B:179:0x018c, B:180:0x01a3, B:182:0x01c0, B:184:0x01cc, B:187:0x01de, B:190:0x01f4, B:192:0x01fa, B:195:0x0204, B:197:0x020b, B:200:0x0215, B:202:0x021c, B:206:0x0239, B:209:0x0282, B:211:0x028f, B:213:0x0293, B:215:0x029b, B:217:0x029f, B:219:0x02a3, B:221:0x02a9, B:222:0x0329, B:186:0x01d4), top: B:254:0x0182 }] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0282 A[Catch: all -> 0x039c, TRY_ENTER, TryCatch #3 {all -> 0x039c, blocks: (B:175:0x0182, B:177:0x0188, B:179:0x018c, B:180:0x01a3, B:182:0x01c0, B:184:0x01cc, B:187:0x01de, B:190:0x01f4, B:192:0x01fa, B:195:0x0204, B:197:0x020b, B:200:0x0215, B:202:0x021c, B:206:0x0239, B:209:0x0282, B:211:0x028f, B:213:0x0293, B:215:0x029b, B:217:0x029f, B:219:0x02a3, B:221:0x02a9, B:222:0x0329, B:186:0x01d4), top: B:254:0x0182 }] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0329 A[Catch: all -> 0x039c, TRY_LEAVE, TryCatch #3 {all -> 0x039c, blocks: (B:175:0x0182, B:177:0x0188, B:179:0x018c, B:180:0x01a3, B:182:0x01c0, B:184:0x01cc, B:187:0x01de, B:190:0x01f4, B:192:0x01fa, B:195:0x0204, B:197:0x020b, B:200:0x0215, B:202:0x021c, B:206:0x0239, B:209:0x0282, B:211:0x028f, B:213:0x0293, B:215:0x029b, B:217:0x029f, B:219:0x02a3, B:221:0x02a9, B:222:0x0329, B:186:0x01d4), top: B:254:0x0182 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void q(cj2.d0 r41, android.content.Intent r42, di5.l r43) {
        /*
            Method dump skipped, instructions count: 939
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cj2.i1.q(cj2.d0, android.content.Intent, di5.l):void");
    }

    public final boolean s(String str) {
        if (this.f24094a != 4) {
            return false;
        }
        a20 a20Var = a20.f118939a;
        boolean zBooleanValue = ((Boolean) ((o32.g) ((oh5.n) a20.f119071ic).getValue()).p()).booleanValue();
        String str2 = this.f24096c;
        if (zBooleanValue) {
            m2.s(str2, "preloadRedDotFeed return for FINDER_FIND_PAGE_PRELOAD_ONE", null);
            return false;
        }
        if (!this.f24100g.get() && !this.f24095b.E3().getBoolean(35)) {
            m2.j(str2, "preloadRedDotFeed: it is not enable scene! source=" + str, null);
            return false;
        }
        if (this.f24099f.get()) {
            m2.j(str2, "preloadRedDotFeed: it is in background! source=" + str, null);
            return false;
        }
        if (this.f24097d) {
            m2.j(str2, "preloadRedDotFeed: it is in finder, source=" + str, null);
            return false;
        }
        if (this.f24112s.f24186b != null) {
            m2.j(str2, "preloadRedDotFeed: already has cache, source=" + str, null);
            return false;
        }
        ra raVarI0 = j().I0("FinderEntrance");
        if (raVarI0 == null) {
            m2.j(str2, "preloadRedDotFeed: entrance red dot is null, source=" + str, null);
            return false;
        }
        nk2 nk2Var = raVarI0.N;
        long j16 = nk2Var.getLong(3);
        String string = nk2Var.getString(8);
        FinderItem finderItemH = cl2.k.f24702a.h(j16);
        boolean z16 = finderItemH != null && finderItemH.isUrlValid();
        if (!(f24092w.a(raVarI0, "preloadRedDotFeed") && !z16)) {
            StringBuilder sb6 = new StringBuilder("preloadRedDotFeed: don't need preload, source=");
            sb6.append(str);
            sb6.append(", existCache=");
            sb6.append(finderItemH != null);
            sb6.append(", isUrlValid=");
            sb6.append(z16);
            sb6.append(", objectId=");
            sb6.append(ah0.v.t(j16));
            m2.j(str2, sb6.toString(), null);
            return false;
        }
        c0 c0Var = this.f24115v;
        if (c0Var.f24042a) {
            m2.s(str2, "preloadRedDotFeed: isLoading=true source=" + str + ", objectId=" + ah0.v.t(j16), null);
            return false;
        }
        c0Var.f24042a = true;
        s26 s26Var = new s26();
        s26Var.set(0, Long.valueOf(nk2Var.getLong(3)));
        s26Var.set(1, nk2Var.getByteString(7));
        new w3(j16, string, 0, 2, "", true, null, null, 0L, null, false, false, null, null, 10, null, false, s26Var, null, null, null, null, 0, 0, null, null, 66953152, null).j().s(new t0(this, str));
        return true;
    }

    public final void t(s2 resp, d0 source, int i16, b0 b0Var, long j16) {
        Condition condition = this.f24111r;
        c0 c0Var = this.f24114u;
        x xVar = this.f24112s;
        kotlin.jvm.internal.o.g(resp, "resp");
        kotlin.jvm.internal.o.g(source, "source");
        m2.j(this.f24096c, "putCache: source=" + source + " pullType=" + i16, null);
        ReentrantLock reentrantLock = this.f24110q;
        reentrantLock.lock();
        try {
            xVar.f24193i = resp.getByteString(2);
            xVar.f24186b = resp;
            xVar.f24187c = source;
            xVar.f24188d = b0Var;
            xVar.f24190f = j16;
        } finally {
            c0Var.f24042a = false;
            c0Var.f24043b = source;
            condition.signalAll();
            reentrantLock.unlock();
        }
    }

    public final void u(List list) {
        int i16;
        LinkedList list2;
        m2.j(this.f24096c, "recycleObjects: size = " + list.size(), null);
        LinkedList linkedList = new LinkedList();
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            i16 = this.f24094a;
            if (!zHasNext) {
                break;
            }
            FinderObject finderObject = (FinderObject) it.next();
            if (!cl2.k.f24702a.i(i16, finderObject.getId())) {
                js2 js2Var = new js2();
                js2Var.set(0, Long.valueOf(finderObject.getId()));
                js2Var.set(1, finderObject.getObjectNonceId());
                js2Var.set(3, finderObject.getSessionBuffer());
                js2Var.set(2, Integer.valueOf(i16));
                linkedList.add(js2Var);
            }
        }
        if (!linkedList.isEmpty()) {
            al2 al2Var = new al2();
            al2Var.set(5, Integer.valueOf(((f3) bv4.n0.c(f3.class)).Jg(i16)));
            g32.f fVar = new g32.f(linkedList, al2Var);
            rq0 rq0Var = (rq0) fVar.f235448u.getCustom(1);
            if (rq0Var != null && (list2 = rq0Var.getList(7)) != null) {
                Iterator it5 = list.iterator();
                while (it5.hasNext()) {
                    FinderObject finderObject2 = (FinderObject) it5.next();
                    cd2 cd2Var = new cd2();
                    cd2Var.set(0, Long.valueOf(finderObject2.getId()));
                    cd2Var.set(1, finderObject2.getSessionBuffer());
                    m2.j("Finder.CgiCollectUnreadItem", "fillFinderBaseReqData: feedId = " + ah0.v.t(cd2Var.getLong(0)) + ", session_buffer = " + cd2Var.getString(1), null);
                    list2.add(cd2Var);
                }
            }
            fVar.j();
        }
    }

    public final boolean v(long j16, LinkedList linkedList) {
        if (!((Boolean) ((oh5.n) this.f24106m).getValue()).booleanValue()) {
            return ah0.v.c0(linkedList, new a1(j16));
        }
        if (linkedList.size() > 1) {
            return ah0.v.c0(linkedList, new z0(j16));
        }
        return false;
    }

    public final void x(boolean z16, d0 source) {
        kotlin.jvm.internal.o.g(source, "source");
        m2.j(this.f24096c, "setLoading: load=" + z16, null);
        ReentrantLock reentrantLock = this.f24110q;
        reentrantLock.lock();
        try {
            c0 c0Var = this.f24114u;
            c0Var.f24042a = z16;
            c0Var.f24043b = source;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void y(d0 source, int i16) {
        Object next;
        kotlin.jvm.internal.o.g(source, "source");
        x xVar = this.f24112s;
        xVar.f24187c = source;
        xVar.getClass();
        xVar.f24190f = source.f24057e == 2 ? xVar.f24190f : kc.c();
        if (source == d0.f24046f) {
            xVar.f24191g = kc.c();
        }
        ConcurrentHashMap concurrentHashMap = xVar.f24195k;
        int i17 = source.f24056d;
        concurrentHashMap.put(Integer.valueOf(i17), new y(xVar.f24190f));
        sk2 sk2VarB = xVar.b();
        LinkedList list = sk2VarB.getList(0);
        kotlin.jvm.internal.o.f(list, "getCaches(...)");
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((rk2) next).getInteger(2) == i17) {
                    break;
                }
            }
        }
        rk2 rk2Var = (rk2) next;
        if (rk2Var == null) {
            rk2Var = new rk2();
            sk2VarB.getList(0).add(rk2Var);
        }
        rk2Var.set(2, Integer.valueOf(i17));
        rk2Var.set(1, Long.valueOf(xVar.f24190f));
        rk2Var.set(0, Integer.valueOf(xVar.f24185a));
        j1.u().d().x(y2.USERINFO_FINDER_TIMELINE_PRELOAD_REFRESH_CACHE_STRING, x8.l(sk2VarB.toByteArray()));
        xVar.a(sk2VarB, "storeTime");
        if (i16 != 4) {
            xVar.c(0);
            return;
        }
        xVar.c(xVar.f24194j + 1);
        m2.j(this.f24096c, "storeTime: cgi fail, cgiFailRetryCnt=" + xVar.f24194j, null);
    }
}
