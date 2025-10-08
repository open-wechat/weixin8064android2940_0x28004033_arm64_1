package to2;

import com.tencent.mm.plugin.finder.extension.reddot.ca;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.storage.y2;
import dz0.w6;
import java.util.concurrent.ConcurrentHashMap;
import pp2.z8;
import wq4.xo2;

/* loaded from: classes2.dex */
public final class l0 extends d05.o0 {

    /* renamed from: m */
    public int f366278m;

    /* renamed from: n */
    public int f366279n;

    /* renamed from: o */
    public int f366280o;

    /* renamed from: p */
    public int f366281p;

    /* renamed from: r */
    public boolean f366283r;

    /* renamed from: e */
    public final ConcurrentHashMap f366273e = new ConcurrentHashMap();

    /* renamed from: f */
    public final ConcurrentHashMap f366274f = new ConcurrentHashMap();

    /* renamed from: g */
    public final ConcurrentHashMap f366275g = new ConcurrentHashMap();

    /* renamed from: h */
    public final oh5.g f366276h = oh5.h.a(k0.f366270d);

    /* renamed from: i */
    public final xo2 f366277i = new xo2();

    /* renamed from: q */
    public volatile int f366282q = -1;

    /* renamed from: s */
    public boolean f366284s = true;

    /* JADX WARN: Removed duplicated region for block: B:145:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void J3(to2.l0 r17, java.lang.String r18, int r19, int r20, int r21, java.util.List r22, java.util.ArrayList r23, com.tencent.mm.protobuf.g r24, boolean r25, boolean r26, int r27, java.lang.Object r28) {
        /*
            Method dump skipped, instructions count: 430
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: to2.l0.J3(to2.l0, java.lang.String, int, int, int, java.util.List, java.util.ArrayList, com.tencent.mm.protobuf.g, boolean, boolean, int, java.lang.Object):void");
    }

    public final g0 A3(int i16) {
        ConcurrentHashMap concurrentHashMap = this.f366273e;
        if (concurrentHashMap.get(Integer.valueOf(i16)) == null) {
            concurrentHashMap.put(Integer.valueOf(i16), new g0(i16, true));
        }
        Object obj = concurrentHashMap.get(Integer.valueOf(i16));
        kotlin.jvm.internal.o.d(obj);
        return (g0) obj;
    }

    public final y2 B3(int i16) {
        return i16 != 1 ? i16 != 2 ? i16 != 3 ? i16 != 4 ? i16 != 35 ? y2.USERINFO_FINDER_TAB_TIP_FRIEND_INT : y2.USERINFO_FINDER_TAB_TIP_LBS_FULLSCREEN_INT : y2.USERINFO_FINDER_TAB_TIP_MACHINE_INT : y2.USERINFO_FINDER_TAB_TIP_FOLLOW_INT : y2.USERINFO_FINDER_TAB_TIP_LBS_INT : y2.USERINFO_FINDER_TAB_TIP_FRIEND_INT;
    }

    public final ConcurrentHashMap C3() {
        return (ConcurrentHashMap) ((oh5.n) this.f366276h).getValue();
    }

    public final int D3() {
        return this.f366279n;
    }

    public final int E3() {
        int iR = rg0.j1.u().d().r(y2.USERINFO_FINDER_LAST_TAB_TYPE_INT_SYNC, 4);
        int i16 = this.f366283r ? iR : 4;
        z8 z8VarKe = ((w6) bv4.n0.c(w6.class)).ke();
        ra raVarI0 = z8VarKe.I0("FinderEntrance");
        boolean z16 = raVarI0 != null;
        if (!F3(iR) && !z16) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.TlTabStateVM", "[getTargetEnterTabType] no autoRefresh... hasEntranceCtrlInfo=" + z16 + " lastExitTabType=" + iR + " defaultServerTabType=" + i16, null);
            return iR;
        }
        int iC = ca.f99640a.c("Finder.TlTabStateVM", z8VarKe, "FinderEntrance");
        if (iC == -100) {
            iC = iR;
        } else if (iC == -1) {
            iC = i16;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.TlTabStateVM", "[getTargetEnterTabType] autoRefresh... ret=" + iC + " hasEntranceCtrlInfo=" + z16 + " lastExitTabType=" + iR + " defaultServerTabType=" + i16 + " isAtAppPush=" + A3(iC).f366228k, null);
        boolean z17 = raVarI0 != null && raVarI0.d1("FinderEntrance");
        if (!F3(iC) && z17) {
            g0 g0VarA3 = A3(iC);
            g0VarA3.f366225h = -1L;
            g0VarA3.a(i0.f366252e);
        }
        return iC;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0045, code lost:
    
        if (r0 == to2.i0.f366253f) goto L59;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean F3(int r6) {
        /*
            r5 = this;
            to2.g0 r6 = r5.A3(r6)
            to2.i0 r0 = r6.f366227j
            to2.i0 r1 = to2.i0.f366252e
            if (r0 != r1) goto Lb
            goto L71
        Lb:
            to2.i0 r1 = to2.i0.f366251d
            r2 = -1
            if (r0 == r1) goto L48
            to2.i0 r1 = to2.i0.f366254g
            if (r0 != r1) goto L15
            goto L48
        L15:
            to2.i0 r1 = to2.i0.f366255h
            if (r0 != r1) goto L43
            long r0 = java.lang.System.currentTimeMillis()
            long r3 = r6.f366226i
            long r0 = r0 - r3
            int r3 = r5.f366282q
            if (r3 != r2) goto L36
            com.tencent.mm.plugin.finder.storage.a20 r2 = com.tencent.mm.plugin.finder.storage.a20.f118939a
            o32.g r2 = r2.u0()
            java.lang.Object r2 = r2.p()
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r5.f366282q = r2
        L36:
            int r2 = r5.f366282q
            long r2 = (long) r2
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L78
            to2.i0 r0 = to2.i0.f366253f
            r6.a(r0)
            goto L71
        L43:
            to2.i0 r1 = to2.i0.f366253f
            if (r0 != r1) goto L73
            goto L71
        L48:
            long r0 = java.lang.System.currentTimeMillis()
            long r3 = r6.f366225h
            long r0 = r0 - r3
            int r3 = r5.f366282q
            if (r3 != r2) goto L65
            com.tencent.mm.plugin.finder.storage.a20 r2 = com.tencent.mm.plugin.finder.storage.a20.f118939a
            o32.g r2 = r2.u0()
            java.lang.Object r2 = r2.p()
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r5.f366282q = r2
        L65:
            int r2 = r5.f366282q
            long r2 = (long) r2
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L73
            to2.i0 r0 = to2.i0.f366253f
            r6.a(r0)
        L71:
            r6 = 1
            goto L79
        L73:
            to2.i0 r0 = to2.i0.f366254g
            r6.a(r0)
        L78:
            r6 = 0
        L79:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: to2.l0.F3(int):boolean");
    }

    public final void G3(int i16) {
        g0 g0VarA3 = A3(i16);
        g0VarA3.a(i0.f366251d);
        g0VarA3.f366225h = System.currentTimeMillis();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.TlTabStateVM", "[markUnFocusTabType] tabType=" + i16, null);
    }

    public final void I3() {
        K3(4, h0.f366241e);
        this.f366273e.clear();
        this.f366274f.clear();
        this.f366275g.clear();
    }

    public final void K3(int i16, h0 source) {
        kotlin.jvm.internal.o.g(source, "source");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.TlTabStateVM", "[storeLastTabType] tabType=" + i16 + " source=" + source + " isEnableStoreLastTabType=" + this.f366283r, null);
        if (source == h0.f366240d) {
            rg0.j1.u().d().x(y2.USERINFO_FINDER_LAST_TAB_TYPE_INT_SYNC, Integer.valueOf(i16));
            rg0.j1.u().d().x(y2.USERINFO_FINDER_LAST_TAB_TYPE_RED_DOT_INT_SYNC, -1);
        }
    }

    public final void L3(int i16, int i17) {
        BaseFinderFeed baseFinderFeed;
        if (a20.f118939a.m1() && (baseFinderFeed = (BaseFinderFeed) C3().get(Integer.valueOf(i17))) != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.TlTabStateVM", "updateFirstUnreadFeed fail,source:" + i16 + " tabType=" + i17 + ",feed=" + baseFinderFeed + " exist!", null);
        }
    }

    @Override // d05.e, androidx.lifecycle.c1
    public void onCleared() {
        super.onCleared();
    }
}
