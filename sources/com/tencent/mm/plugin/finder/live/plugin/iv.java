package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.bubble.FrameBubbleContentLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public final class iv extends i {

    /* renamed from: p */
    public final aj0.c f107027p;

    /* renamed from: q */
    public final ConcurrentHashMap f107028q;

    /* renamed from: r */
    public final FrameBubbleContentLayout f107029r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iv(ViewGroup root, aj0.c statusMonitor) {
        ViewGroup viewGroup;
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f107027p = statusMonitor;
        this.f107028q = new ConcurrentHashMap();
        eu euVar = (eu) W0(eu.class);
        View viewFindViewById = (euVar == null || (viewGroup = euVar.f3734d) == null) ? null : viewGroup.findViewById(R.id.f8q);
        if (viewFindViewById != null) {
            ViewParent parent = viewFindViewById.getParent();
            this.f107029r = parent instanceof FrameBubbleContentLayout ? (FrameBubbleContentLayout) parent : null;
        }
    }

    @Override // aj0.a
    public void D0(LinkedHashMap micUserMap) {
        kotlin.jvm.internal.o.g(micUserMap, "micUserMap");
        be2.a aVar = ((zd2.p2) P0(zd2.p2.class)).f443983m;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLuckyMoneyBubblePlugin", "onMicUserChanged: curWidgetMode: " + aVar + " luckyMicMap.size:" + this.f107028q.size() + ", audienceLinkMicUserList.size:" + ((zd2.d4) P0(zd2.d4.class)).f443714w.size() + ", micUserMap:" + micUserMap, null);
        ArrayList arrayList = new ArrayList();
        ConcurrentHashMap concurrentHashMap = this.f107028q;
        synchronized (concurrentHashMap) {
            for (Map.Entry entry : concurrentHashMap.entrySet()) {
                String strU1 = u1((String) entry.getKey());
                if (!kotlin.jvm.internal.o.b(strU1, ((zd2.x0) P0(zd2.x0.class)).f444316p.f411178n) && !micUserMap.containsKey(strU1)) {
                    com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLuckyMoneyBubblePlugin", "old mic " + entry.getValue() + " removed, sdkUserID:" + strU1, null);
                    arrayList.add(entry.getKey());
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            w1((String) it.next());
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = micUserMap.entrySet().iterator();
        while (it5.hasNext()) {
            String str = (String) ((Map.Entry) it5.next()).getKey();
            ConcurrentHashMap concurrentHashMap2 = this.f107028q;
            synchronized (concurrentHashMap2) {
                for (Map.Entry entry2 : concurrentHashMap2.entrySet()) {
                    String strU12 = u1((String) entry2.getKey());
                    com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLuckyMoneyBubblePlugin", "micModeChangeRemove oldLuckyMicKey: " + ((String) entry2.getKey()) + " micUserId: " + strU12, null);
                    if (kotlin.jvm.internal.o.b(str, strU12)) {
                        if (!kotlin.jvm.internal.o.b(entry2.getKey(), s1(str, aVar, t1()))) {
                            arrayList2.add(entry2.getKey());
                        }
                    }
                }
            }
        }
        Iterator it6 = arrayList2.iterator();
        while (it6.hasNext()) {
            w1((String) it6.next());
        }
        Iterator it7 = micUserMap.entrySet().iterator();
        while (it7.hasNext()) {
            v1(aVar, t1(), (String) ((Map.Entry) it7.next()).getKey());
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void K0(int i16) {
        if (!((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode()) {
            super.K0(i16);
        } else {
            this.f3734d.setVisibility(8);
            com.tencent.mm.sdk.platformtools.m2.s("FinderLiveLuckyMoneyBubblePlugin", "setVisible return for isTeenMode", null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        String string;
        Object next;
        kotlin.jvm.internal.o.g(status, "status");
        int iOrdinal = status.ordinal();
        if (iOrdinal == 7) {
            be2.a aVar = ((zd2.p2) P0(zd2.p2.class)).f443983m;
            boolean zT1 = t1();
            String str = ((zd2.x0) P0(zd2.x0.class)).f444316p.f411178n;
            if (str == null) {
                str = "";
            }
            v1(aVar, zT1, str);
            return;
        }
        if (iOrdinal == 27) {
            long j16 = ((zd2.x0) P0(zd2.x0.class)).f444317q.getLong(0);
            dd2.i iVar = (dd2.i) ((oh5.n) ((com.tencent.mm.feature.finder.live.v4) bv4.n0.c(com.tencent.mm.feature.finder.live.v4.class)).f63102t).getValue();
            iVar.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveLuckyMoneyStorage", "clearCache liveId:" + j16, null);
            iVar.f210254f.clear();
            iVar.f210253e.delete("FinderLiveLuckyMoneyInfo", "liveId=?", new String[]{ah0.v.t(j16)});
            return;
        }
        if (iOrdinal != 175 || bundle == null || (string = bundle.getString("PARAM_FINDER_LIVE_LUCKY_MONEY_SEND_ID")) == null) {
            return;
        }
        Iterator it = this.f107028q.entrySet().iterator();
        while (it.hasNext()) {
            p62.z3 z3Var = (p62.z3) ((p62.t3) ((oh5.l) ((Map.Entry) it.next()).getValue()).f319907d);
            z3Var.getClass();
            Iterator it5 = z3Var.f325261i.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it5.next();
                    if (((p62.w3) next).f325190b.equals(string)) {
                        break;
                    }
                }
            }
            p62.w3 w3Var = (p62.w3) next;
            if (w3Var != null) {
                z3Var.i(w3Var);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        ArrayList arrayList = new ArrayList();
        ConcurrentHashMap concurrentHashMap = this.f107028q;
        synchronized (concurrentHashMap) {
            Iterator it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add(((Map.Entry) it.next()).getKey());
            }
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            w1((String) it5.next());
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String s1(java.lang.String r6, be2.a r7, boolean r8) {
        /*
            r5 = this;
            java.lang.Class<zd2.d4> r0 = zd2.d4.class
            androidx.lifecycle.c1 r0 = r5.P0(r0)
            zd2.d4 r0 = (zd2.d4) r0
            com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData r0 = r0.B
            java.lang.Object r0 = r0.getValue()
            l92.c r0 = (l92.c) r0
            r1 = 0
            if (r0 == 0) goto L3b
            java.util.LinkedList r0 = r0.f296817a
            if (r0 == 0) goto L3b
            java.util.Iterator r0 = r0.iterator()
        L1b:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L33
            java.lang.Object r2 = r0.next()
            r3 = r2
            l92.a r3 = (l92.a) r3
            java.lang.String r3 = r3.b()
            boolean r3 = kotlin.jvm.internal.o.b(r3, r6)
            if (r3 == 0) goto L1b
            goto L34
        L33:
            r2 = r1
        L34:
            l92.a r2 = (l92.a) r2
            if (r2 == 0) goto L3b
            l92.h r0 = r2.f296807b
            goto L3c
        L3b:
            r0 = r1
        L3c:
            if (r0 == 0) goto L41
            int r2 = r0.f296835e
            goto L42
        L41:
            r2 = 1
        L42:
            if (r0 == 0) goto L47
            int r3 = r0.f296839i
            goto L48
        L47:
            r3 = 0
        L48:
            r4 = 2
            boolean r3 = ah0.v.y(r3, r4)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r6)
            r6 = 64
            r4.append(r6)
            int r7 = r7.ordinal()
            r4.append(r7)
            r4.append(r6)
            r4.append(r2)
            r4.append(r6)
            r4.append(r3)
            r4.append(r6)
            if (r0 == 0) goto L78
            int r7 = r0.f296837g
            java.lang.Integer r1 = java.lang.Integer.valueOf(r7)
        L78:
            r4.append(r1)
            r4.append(r6)
            r4.append(r8)
            java.lang.String r6 = r4.toString()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.iv.s1(java.lang.String, be2.a, boolean):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean t1() {
        /*
            r7 = this;
            java.lang.Class<zd2.d4> r0 = zd2.d4.class
            androidx.lifecycle.c1 r1 = r7.P0(r0)
            zd2.d4 r1 = (zd2.d4) r1
            com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData r1 = r1.B
            java.lang.Object r1 = r1.getValue()
            l92.c r1 = (l92.c) r1
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L52
            int r4 = r1.f296819c
            if (r4 != r2) goto L52
            java.util.LinkedList r1 = r1.f296817a
            java.util.Iterator r1 = r1.iterator()
        L1e:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L42
            java.lang.Object r4 = r1.next()
            r5 = r4
            l92.a r5 = (l92.a) r5
            java.lang.String r5 = r5.b()
            java.lang.Class<zd2.x0> r6 = zd2.x0.class
            androidx.lifecycle.c1 r6 = r7.P0(r6)
            zd2.x0 r6 = (zd2.x0) r6
            wq4.tz3 r6 = r6.f444316p
            java.lang.String r6 = r6.f411178n
            boolean r5 = kotlin.jvm.internal.o.b(r5, r6)
            if (r5 == 0) goto L1e
            goto L43
        L42:
            r4 = 0
        L43:
            l92.a r4 = (l92.a) r4
            if (r4 == 0) goto L52
            l92.h r1 = r4.f296807b
            if (r1 == 0) goto L52
            r4 = 2
            int r1 = r1.f296837g
            if (r1 != r4) goto L52
            r1 = r2
            goto L53
        L52:
            r1 = r3
        L53:
            if (r1 != 0) goto L8d
            androidx.lifecycle.c1 r1 = r7.P0(r0)
            zd2.d4 r1 = (zd2.d4) r1
            boolean r1 = r1.m4()
            if (r1 != 0) goto L8d
            java.lang.Class<zd2.p2> r1 = zd2.p2.class
            androidx.lifecycle.c1 r1 = r7.P0(r1)
            zd2.p2 r1 = (zd2.p2) r1
            boolean r1 = r1.P3()
            if (r1 == 0) goto L8c
            androidx.lifecycle.c1 r0 = r7.P0(r0)
            zd2.d4 r0 = (zd2.d4) r0
            com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData r0 = r0.B
            java.lang.Object r0 = r0.getValue()
            l92.c r0 = (l92.c) r0
            if (r0 == 0) goto L88
            java.util.LinkedList r0 = r0.f296817a
            if (r0 == 0) goto L88
            int r0 = r0.size()
            goto L89
        L88:
            r0 = r3
        L89:
            if (r0 <= r2) goto L8c
            goto L8d
        L8c:
            r2 = r3
        L8d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.iv.t1():boolean");
    }

    public final String u1(String str) {
        List listB0 = wk5.n0.b0(str, new String[]{"@"}, false, 0, 6, null);
        String str2 = listB0.isEmpty() ^ true ? (String) listB0.get(0) : "";
        return str2 == null ? "" : str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0170  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void v1(be2.a r47, boolean r48, java.lang.String r49) {
        /*
            Method dump skipped, instructions count: 601
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.iv.v1(be2.a, boolean, java.lang.String):void");
    }

    public final void w1(String key) {
        kotlin.jvm.internal.o.g(key, "key");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLuckyMoneyBubblePlugin", "unregister sdkUserId:".concat(key), null);
        ConcurrentHashMap concurrentHashMap = this.f107028q;
        oh5.l lVar = (oh5.l) concurrentHashMap.get(key);
        if (lVar == null) {
            return;
        }
        p62.t3 t3Var = (p62.t3) lVar.f319907d;
        p62.u3 u3Var = (p62.u3) lVar.f319908e;
        ((p62.z3) t3Var).onDetach();
        u3Var.release();
        concurrentHashMap.remove(key);
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void x1() {
        /*
            Method dump skipped, instructions count: 596
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.iv.x1():void");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        super.y0();
    }
}
