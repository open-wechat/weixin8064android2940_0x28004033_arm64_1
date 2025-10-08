package fj2;

import android.os.SystemClock;
import bv4.n0;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.plugin.finder.feed.kr;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import oe2.d1;
import oe2.o1;
import oe2.p1;
import oe2.p4;
import ph5.h0;
import sf2.d3;
import sf2.j5;
import sf2.r1;
import wk5.i0;
import wq4.q04;

/* loaded from: classes12.dex */
public class g0 {

    /* renamed from: a */
    public final zi2.l f229736a;

    /* renamed from: b */
    public final ReentrantLock f229737b;

    /* renamed from: c */
    public boolean f229738c;

    /* renamed from: d */
    public final HashMap f229739d;

    /* renamed from: e */
    public final LinkedList f229740e;

    /* renamed from: f */
    public String f229741f;

    /* renamed from: g */
    public final ConcurrentLinkedQueue f229742g;

    /* renamed from: h */
    public final String f229743h;

    /* renamed from: i */
    public final f0 f229744i;

    /* renamed from: j */
    public final AtomicInteger f229745j;

    /* renamed from: k */
    public final AtomicBoolean f229746k;

    public g0(zi2.l model, String sceneTag) {
        kotlin.jvm.internal.o.g(model, "model");
        kotlin.jvm.internal.o.g(sceneTag, "sceneTag");
        this.f229736a = model;
        this.f229737b = new ReentrantLock();
        this.f229739d = new HashMap();
        this.f229740e = new LinkedList();
        this.f229741f = "";
        this.f229742g = new ConcurrentLinkedQueue();
        this.f229743h = "FVPW2_" + sceneTag + '_' + hashCode();
        this.f229744i = new f0(this);
        this.f229745j = new AtomicInteger();
        this.f229746k = new AtomicBoolean(false);
    }

    public static final j5 d(j5 j5Var) {
        FinderItem feedObject;
        if (j5Var.h() == 4) {
            boolean z16 = j5Var instanceof BaseFinderFeed;
            BaseFinderFeed baseFinderFeed = z16 ? (BaseFinderFeed) j5Var : null;
            if ((baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || !feedObject.isUrlValid()) ? false : true) {
                BaseFinderFeed baseFinderFeed2 = z16 ? (BaseFinderFeed) j5Var : null;
                if (baseFinderFeed2 != null && baseFinderFeed2.getNeedToPreload()) {
                    return j5Var;
                }
            }
        }
        return null;
    }

    public final dj2.m a(String str, boolean z16, String str2) {
        return (dj2.m) j("cancel", new t(this, str, z16, str2));
    }

    public final int b(dj2.m mVar) {
        ReentrantLock reentrantLock = this.f229737b;
        reentrantLock.lock();
        try {
            boolean z16 = this.f229738c;
            String str = "";
            f0 f0Var = this.f229744i;
            String str2 = this.f229743h;
            if (z16) {
                m2.j(str2, "[enqueue] VideoPreloadWorker has release. " + mVar + " just return.", null);
                String string = mVar.V1.f319079e.getString(9);
                if (string != null) {
                    str = string;
                }
                f0Var.b(str, mVar);
                return -1;
            }
            dl2.w wVar = dl2.w.f214876a;
            d3 d3VarC = dl2.w.c(wVar, mVar.Z1, false, false, false, 14, null);
            f0 f0Var2 = this.f229744i;
            String field_mediaId = d3VarC.field_mediaId;
            kotlin.jvm.internal.o.f(field_mediaId, "field_mediaId");
            f0Var2.f(field_mediaId, d3VarC.F0(), mVar.M1, mVar.k(), mVar.field_requestVideoFormat == 1 ? "H264" : "H265", mVar);
            g gVarE = e(mVar, d3VarC, "enqueue");
            g gVar = g.f229732d;
            p4 p4Var = mVar.V1;
            if (gVarE == gVar) {
                String string2 = p4Var.f319079e.getString(9);
                if (string2 != null) {
                    str = string2;
                }
                f0Var.b(str, mVar);
                reentrantLock.unlock();
                return -1;
            }
            g gVar2 = g.f229734f;
            HashMap map = this.f229739d;
            LinkedList linkedList = this.f229740e;
            if (gVarE == gVar2) {
                this.f229744i.h(mVar.Z1, d3VarC.F0() >= 100, d3VarC.F0(), mVar, d3VarC.field_totalSize, map.size(), linkedList.size());
                reentrantLock.unlock();
                return 1;
            }
            int size = map.size();
            int i16 = this.f229736a.f445033f;
            AtomicBoolean atomicBoolean = this.f229746k;
            if (i16 > size && !atomicBoolean.get()) {
                mVar.X1 = dj2.l.f211927d;
                long j16 = mVar.W1;
                String str3 = mVar.Z1;
                String str4 = mVar.f211931a2;
                String url = p4Var.getUrl();
                q04 q04Var = p4Var.f319079e;
                int i17 = mVar.field_requestVideoFormat;
                String strK = mVar.k();
                int i18 = p4Var.f319083i;
                long j17 = d3VarC.field_cacheSize;
                long j18 = d3VarC.field_totalSize;
                if (((w6) n0.c(w6.class)).Qd().I != 0) {
                }
                dl2.w.h(wVar, j16, str3, str4, url, i17, strK, i18, j17, j18, 1, q04Var.getInteger(3), q04Var.getString(18), q04Var.getString(17), false, false, 24576, null);
                map.put(mVar.Z1, mVar);
                d1 d1Var = new d1(p4Var.f319079e, f40.f119622f, null, 4, null);
                p1 p1Var = p1.f319052a;
                p1Var.e().b(d1Var, p1Var.h(o1.f319025d)).a();
                ((na0.z) ((oa0.s) n0.c(oa0.s.class))).ga().f(mVar, new y(this, mVar, d3VarC));
                m2.j(str2, "[enqueue] begin to preloadVideo... " + mVar, null);
                reentrantLock.unlock();
                return 1;
            }
            h0.A(linkedList, new w(mVar));
            linkedList.add(mVar);
            mVar.X1 = dj2.l.f211929f;
            m2.j(str2, "enqueue " + mVar + " wait to preLoad, just return. isStop=" + atomicBoolean + " preLoadingCount=" + size + " waitingSize=" + linkedList.size(), null);
            reentrantLock.unlock();
            return 1;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final List c(j5 feed) {
        FinderItem feedObject;
        LinkedList<q04> mediaList;
        kotlin.jvm.internal.o.g(feed, "feed");
        if (!(feed instanceof BaseFinderFeed)) {
            if (!(feed instanceof kr)) {
                return new LinkedList();
            }
            BaseFinderFeed baseFinderFeed = (BaseFinderFeed) ph5.n0.X(((kr) feed).f101354f);
            return (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || (mediaList = feedObject.getMediaList()) == null) ? new LinkedList() : ph5.n0.T0(mediaList);
        }
        LinkedList linkedList = new LinkedList();
        q04 q04Var = (q04) ph5.n0.X(FeedData.Companion.a((BaseFinderFeed) feed).getMediaList());
        if (q04Var != null) {
            linkedList.add(q04Var);
        }
        return linkedList;
    }

    public final g e(dj2.m mVar, d3 d3Var, String str) {
        q04 q04Var = mVar.V1.f319079e;
        String str2 = this.f229741f;
        String string = q04Var.getString(9);
        if (string == null) {
            string = "";
        }
        boolean zM = i0.m(str2, string, false, 2, null);
        String str3 = this.f229743h;
        if (zM) {
            m2.j(str3, str + " is focused task " + mVar + " just return.", null);
            return g.f229732d;
        }
        if (d3Var == null) {
            d3Var = dl2.w.c(dl2.w.f214876a, mVar.Z1, false, false, false, 14, null);
        }
        if (d3Var.K0() && com.tencent.mm.vfs.w6.k(d3Var.D0())) {
            m2.j(str3, str + ' ' + mVar + " has complete file(" + d3Var.F0() + "%)! just return.", null);
            return g.f229734f;
        }
        long[] jArr = new long[3];
        CdnLogic.queryDownloadedSize(d3Var.field_mediaId, jArr);
        long jMax = Math.max(0L, jArr[0]);
        long j16 = d3Var.field_totalSize;
        if ((j16 > 0 ? (int) ((jMax / j16) * 100) : 0) < mVar.M1 || jMax < mVar.f214971x || !com.tencent.mm.vfs.w6.k(d3Var.D0())) {
            return g.f229733e;
        }
        m2.j(str3, str + ' ' + mVar + " has finish preload(" + d3Var.F0() + "%)! received:" + jMax + " just return.", null);
        return g.f229734f;
    }

    public void f() {
        LinkedList linkedList = new LinkedList();
        j("onClearAll", new b0(linkedList, this));
        m2.j(this.f229743h, "[onClearAll] " + linkedList, null);
    }

    public void g(String mediaId, boolean z16, int i16) {
        String strSubstring;
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        StringBuilder sb6 = new StringBuilder("[onMediaFocus] mediaId=");
        sb6.append(i16);
        sb6.append('_');
        if (mediaId.length() == 0) {
            strSubstring = "";
        } else if (mediaId.length() <= 13) {
            strSubstring = mediaId;
        } else {
            int length = mediaId.length();
            if (length > 24) {
                length = 24;
            }
            strSubstring = mediaId.substring(13, length);
            kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        }
        sb6.append(strSubstring);
        sb6.append(" isFocused=");
        sb6.append(z16);
        m2.j(this.f229743h, sb6.toString(), null);
        if (!z16) {
            this.f229741f = "";
            return;
        }
        j("onMediaFocus", new c0(this, mediaId));
        a(mediaId, true, "onMediaFocus");
        h();
    }

    public final void h() {
        j("pollWaiting", new d0(this));
    }

    public final void i(s64.b bVar, List sourceList, int i16, String invokeSource) {
        s64.b taskContext = bVar;
        kotlin.jvm.internal.o.g(taskContext, "taskContext");
        kotlin.jvm.internal.o.g(sourceList, "sourceList");
        kotlin.jvm.internal.o.g(invokeSource, "invokeSource");
        LinkedList linkedList = new LinkedList();
        int i17 = 0;
        for (Object obj : sourceList) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            j5 j5Var = (j5) obj;
            if (j5Var instanceof r1) {
                q04 q04Var = (q04) ph5.n0.V(c(j5Var));
                int i19 = 0;
                for (Object obj2 : this.f229736a.x(s64.b.a(bVar, 0, 0, 0, 0, q04Var.getLong(24), j42.w.d(j5Var, "PREL", i17), 0, 79, null), j5Var.getItemId(), q04Var, i16)) {
                    int i26 = i19 + 1;
                    if (i19 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    zi2.i iVar = (zi2.i) obj2;
                    zi2.d dVar = zi2.d.f445007a;
                    long itemId = j5Var.getItemId();
                    int i27 = taskContext.f352268c;
                    int i28 = iVar.f445017b;
                    LinkedList linkedList2 = linkedList;
                    int i29 = i17;
                    long j16 = iVar.f445018c;
                    HashMap map = this.f229739d;
                    ConcurrentLinkedQueue concurrentLinkedQueue = this.f229742g;
                    dj2.m mVarB = dVar.b(iVar, itemId, i27, i29, new n(this, i28, j16, map, concurrentLinkedQueue, iVar.f445021f), new k(this, iVar.f445017b, SystemClock.uptimeMillis(), map, concurrentLinkedQueue), this.f229743h);
                    mVarB.Y1 = -this.f229745j.getAndIncrement();
                    linkedList2.add(mVarB);
                    taskContext = bVar;
                    linkedList = linkedList2;
                    i19 = i26;
                    j5Var = j5Var;
                    i17 = i29;
                }
            }
            taskContext = bVar;
            linkedList = linkedList;
            i17 = i18;
        }
        LinkedList linkedList3 = linkedList;
        m2.j(this.f229743h, "buildList input:[" + sourceList.size() + "] outList:\n" + ph5.n0.e0(linkedList3, "\n", null, null, 0, null, o.f229765d, 30, null) + " invokeSource:" + invokeSource, null);
        ph5.g0.s(linkedList3);
        j("mergePendingList", new z(linkedList3, this));
        Iterator it = linkedList3.iterator();
        while (it.hasNext()) {
            b((dj2.m) it.next());
        }
    }

    public final Object j(String str, di5.a aVar) {
        String str2 = this.f229743h;
        long jUptimeMillis = SystemClock.uptimeMillis();
        ReentrantLock reentrantLock = this.f229737b;
        reentrantLock.lock();
        try {
            return aVar.invoke();
        } finally {
            reentrantLock.unlock();
            long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
            if (jUptimeMillis2 > 100) {
                m2.s(str2, "[syncLock] tag=" + str + " so slow! cost=" + jUptimeMillis2 + "ms", null);
            }
        }
    }

    public final boolean k(dj2.m mVar, dj2.m mVar2) {
        a20 a20Var = a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) a20.f119265vb).getValue()).p()).intValue() == 1) {
            if (kotlin.jvm.internal.o.b(mVar.Z1, mVar2.Z1) && mVar.f211933c2 == mVar2.f211933c2 && mVar.field_requestVideoFormat == mVar2.field_requestVideoFormat && kotlin.jvm.internal.o.b(mVar.k(), mVar2.k())) {
                return true;
            }
        } else if (mVar.f214971x == mVar2.f214971x && mVar.M1 == mVar2.M1 && mVar.field_requestVideoFormat == mVar2.field_requestVideoFormat && kotlin.jvm.internal.o.b(mVar.k(), mVar2.k())) {
            return true;
        }
        return false;
    }
}
