package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.fa;
import com.tencent.mm.sdk.platformtools.y3;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import gl.d4;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.atomic.AtomicBoolean;
import wq4.be;
import wq4.ce;
import wq4.l96;
import wq4.n8;
import wq4.sz4;
import wq4.uz;
import wq4.ye5;

/* loaded from: classes6.dex */
public final class p1 {

    /* renamed from: a */
    public static final p1 f89025a = new p1();

    /* renamed from: b */
    public static final AtomicBoolean f89026b;

    /* renamed from: c */
    public static final oh5.g f89027c;

    /* renamed from: d */
    public static final y3 f89028d;

    /* renamed from: e */
    public static final com.tencent.mm.sdk.platformtools.j3 f89029e;

    /* renamed from: f */
    public static final HashMap f89030f;

    /* renamed from: g */
    public static final boolean f89031g;

    /* renamed from: h */
    public static final boolean f89032h;

    /* renamed from: i */
    public static final r0 f89033i;

    /* renamed from: j */
    public static final oh5.g f89034j;

    static {
        new AtomicBoolean(false);
        f89026b = new AtomicBoolean(false);
        f89027c = oh5.h.a(w0.f89089d);
        f89028d = new y3(v1.g(), 900L);
        f89029e = new com.tencent.mm.sdk.platformtools.j3("webcached", 900L);
        new g1();
        f89030f = new HashMap();
        f89031g = ((av.a2) ((yt.h3) bv4.n0.c(yt.h3.class))).ma();
        f89032h = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_biz_preload_scene_fix_flutter, 1) == 1;
        f89033i = new r0();
        f89034j = oh5.h.a(a1.f88815d);
    }

    public static final void a(p1 p1Var, Bundle bundle, di5.p pVar) {
        Object obj;
        p1Var.getClass();
        boolean z16 = bundle.getBoolean(oa.b.SUCCESS);
        long j16 = bundle.getLong("start");
        long j17 = bundle.getLong("end");
        boolean z17 = bundle.getBoolean("mount");
        Object u0Var = new u0(z16, j16, j17, z17, false, 16, null);
        if (!z16) {
            pVar.invoke(u0Var, new ce());
            return;
        }
        ce ceVar = new ce();
        ceVar.parseFrom(bundle.getByteArray("response"));
        if (z17) {
            LinkedList linkedList = ceVar.f396345d;
            kotlin.jvm.internal.o.d(linkedList);
            ArrayList arrayList = new ArrayList();
            Iterator it = linkedList.iterator();
            while (true) {
                obj = null;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                n8 n8Var = (n8) next;
                String str = n8Var != null ? n8Var.f405470d : null;
                if (!(str == null || str.length() == 0)) {
                    arrayList.add(next);
                }
            }
            Iterator it5 = arrayList.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                Object next2 = it5.next();
                String Url = ((n8) next2).f405470d;
                kotlin.jvm.internal.o.f(Url, "Url");
                if (kotlin.jvm.internal.o.b(d.d(Url), bundle.getString(d4.COL_ID))) {
                    obj = next2;
                    break;
                }
            }
            linkedList.clear();
            linkedList.add((n8) obj);
        }
        pVar.invoke(u0Var, ceVar);
    }

    public static final void b(String url, int i16, int i17, String userName, Object... params) {
        HashMap map;
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(params, "params");
        kotlin.jvm.internal.l0 l0Var = new kotlin.jvm.internal.l0(4);
        l0Var.a(url);
        l0Var.a(Integer.valueOf(i16));
        l0Var.a(userName);
        l0Var.b(params);
        ArrayList arrayListD = ph5.c0.d(l0Var.d(new Object[l0Var.c()]));
        String str = ArrayList.class.getCanonicalName() + "_addToPreload";
        synchronized (fa.f182084a) {
            map = fa.f182085b;
            kotlinx.coroutines.q2 q2Var = (kotlinx.coroutines.q2) map.get(str);
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
            HashMap map2 = fa.f182086c;
            if (!map2.containsKey(str)) {
                map2.put(str, new LinkedList());
            }
            Object obj = map2.get(str);
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type java.util.LinkedList<T of com.tencent.mm.sdk.platformtools.MMBatchRunKt.batchRun$lambda$1$lambda$0>");
            ((LinkedList) obj).add(arrayListD);
        }
        map.put(str, kotlinx.coroutines.l.d(kotlinx.coroutines.h2.f293122d, kotlinx.coroutines.p1.f293216c, null, new y0(1000L, str, null, i17), 2, null));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:162:0x012e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean e(int r9) {
        /*
            Method dump skipped, instructions count: 468
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.brandservice.ui.timeline.preload.p1.e(int):boolean");
    }

    public static final void k(int i16) {
        boolean z16 = g0.a().getBoolean("preload_webview", true);
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UseNewProfile", "//mppagefastopen webview false", null);
        }
        if (z16) {
            String str = (String) ((oh5.n) f89027c).getValue();
            kotlin.jvm.internal.o.f(str, "<get-PROCESS_NAME>(...)");
            com.tencent.mm.ipcinvoker.f.a(str, new IPCInteger(i16), h1.f88927d, null);
        }
    }

    public static final void l(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        String PROCESS_MAIN = z9.f182649a;
        kotlin.jvm.internal.o.f(PROCESS_MAIN, "PROCESS_MAIN");
        com.tencent.mm.ipcinvoker.f.a(PROCESS_MAIN, new IPCString(url), i1.f88949d, null);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(21:266|(2:272|(1:278)(1:277))|279|(1:281)(1:282)|283|(1:285)(1:286)|287|(1:289)(7:290|(1:292)(4:293|(1:295)|(1:303)(1:302)|(5:305|(1:311)(1:310)|312|(3:314|(1:316)|317)(1:318)|319)(6:321|(1:325)(1:324)|326|(1:330)(1:329)|331|(3:336|(1:338)|339)(1:335)))|296|(3:298|303|(0)(0))(0)|(4:373|(1:380)(2:377|(1:379))|(2:382|(2:384|(2:386|(1:388)(1:389))(1:390))(1:391))(1:392)|393)|394|395)|340|(1:342)|343|(1:345)(1:346)|347|396|348|(7:350|(2:398|352)|356|(1:358)(1:359)|360|(1:362)|365)|(2:367|(1:369))|370|(0)|394|395) */
    /* JADX WARN: Code restructure failed: missing block: B:363:0x04a0, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:371:0x04c8, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.PreloadLogic", r0, "startPreloadWebView", new java.lang.Object[0]);
        r10 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:303:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x04d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean q(android.content.Context r27, java.lang.String r28, int r29, boolean r30, int r31, int r32, android.content.Intent r33, int r34, sj1.t r35, boolean r36, int r37, java.lang.Object r38) {
        /*
            Method dump skipped, instructions count: 1291
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.brandservice.ui.timeline.preload.p1.q(android.content.Context, java.lang.String, int, boolean, int, int, android.content.Intent, int, sj1.t, boolean, int, java.lang.Object):boolean");
    }

    public final String c(String str, Intent intent) {
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        intent.putExtra("bizEnterId", iCurrentTimeMillis);
        String strB = !wk5.n0.A(str, "clicktime", false, 2, null) ? vk4.i.b(str, "clicktime", String.valueOf(iCurrentTimeMillis)) : str;
        return !wk5.n0.A(str, "enterid", false, 2, null) ? vk4.i.b(strB, "enterid", String.valueOf(iCurrentTimeMillis)) : strB;
    }

    public final void d(List list, int i16, int i17, int i18) {
        boolean z16 = g0.a().getBoolean("preload_data", true);
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UseNewProfile", "//mppagefastopen data false", null);
        }
        if (z16) {
            m(list, i16, i17, i18, new z0(list, i16));
        }
    }

    public final boolean f(n8 n8Var, int i16) {
        LinkedList<l96> linkedList;
        l96 l96VarF = uk1.l.f(i16);
        String str = n8Var.f405473g;
        if (!(str == null || wk5.n0.K(str))) {
            return true;
        }
        if (!v1.j(l96VarF) || (linkedList = n8Var.f405483t) == null) {
            return false;
        }
        for (l96 l96Var : linkedList) {
            int i17 = l96Var.f403872d;
            int i18 = l96VarF.f403872d;
            String str2 = l96Var.f403882q;
            String str3 = l96VarF.f403882q;
            if (i17 == i18 && kotlin.jvm.internal.o.b(str2, str3)) {
                return l96Var.f403873e >= l96VarF.f403873e;
            }
        }
        return false;
    }

    public final void g(int i16, String netType) {
        kotlin.jvm.internal.o.g(netType, "netType");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PreloadLogic", "checkTmplVer", null);
        String PROCESS_MAIN = z9.f182649a;
        kotlin.jvm.internal.o.f(PROCESS_MAIN, "PROCESS_MAIN");
        Bundle bundle = new Bundle();
        bundle.putInt("openScene", i16);
        bundle.putString(DownloadInfo.NETTYPE, netType);
        com.tencent.mm.ipcinvoker.f.a(PROCESS_MAIN, bundle, c1.f88838d, null);
    }

    public final void h(Object context, String url, sz4 session, String brandUserName, di5.q callback) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(session, "session");
        kotlin.jvm.internal.o.g(brandUserName, "brandUserName");
        kotlin.jvm.internal.o.g(callback, "callback");
        WeakReference weakReference = new WeakReference(context);
        u0 u0Var = new u0(false, System.currentTimeMillis(), System.currentTimeMillis(), false, false, 16, null);
        boolean z16 = g0.a().getBoolean("preload_data_null", false);
        Object objA = null;
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UseNewProfile", "//mppagefastopen data null", null);
        }
        if (z16) {
            u0Var.f89068a = true;
            callback.invoke(weakReference, u0Var, new n8());
            return;
        }
        if (wk5.n0.K(url) || !vk4.i.o(url)) {
            callback.invoke(weakReference, u0Var, new n8());
            return;
        }
        int i16 = session.f410325g;
        if (wk5.n0.K(url)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.PreloadLogic", "[findAppMsgContextInCache] url is null, return", null);
        } else {
            r0 r0Var = f89033i;
            if (r0Var.b(url, i16)) {
                objA = r0Var.a(url);
            }
        }
        if (objA != null) {
            u0Var.f89068a = true;
            u0Var.f89072e = true;
            callback.invoke(weakReference, u0Var, objA);
        } else {
            String strA = vk4.i.a(url, session);
            LinkedList linkedList = new LinkedList();
            linkedList.add(new v0(strA, session.f410325g, brandUserName));
            m(linkedList, session.f410326h, 0, 0, new e1(callback, weakReference, strA, session));
        }
    }

    public final ConcurrentHashMap i() {
        return (ConcurrentHashMap) ((oh5.n) f89034j).getValue();
    }

    public final int j(int i16) {
        if (i16 == 0) {
            return e(102) ? 5 : 0;
        }
        if (i16 == 5 || i16 == 10 || i16 == 7 || i16 == 8 || i16 == 16 || i16 == 17) {
            return e(102) ? 5 : 4;
        }
        return -1;
    }

    public final void m(List list, int i16, int i17, int i18, di5.p pVar) {
        Bundle bundle = new Bundle();
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((v0) it.next()).f89082a);
        }
        bundle.putStringArrayList("urls", new ArrayList<>(arrayList));
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(list, 10));
        Iterator it5 = list.iterator();
        while (it5.hasNext()) {
            arrayList2.add(Integer.valueOf(((v0) it5.next()).f89083b));
        }
        bundle.putIntegerArrayList("tmplTypes", new ArrayList<>(arrayList2));
        ArrayList arrayList3 = new ArrayList(ph5.d0.q(list, 10));
        Iterator it6 = list.iterator();
        while (it6.hasNext()) {
            arrayList3.add(((v0) it6.next()).f89084c);
        }
        bundle.putStringArrayList("userNames", new ArrayList<>(arrayList3));
        bundle.putInt("openScene", i16);
        bundle.putInt("strip", i17);
        bundle.putInt("stripType", i18);
        if (((vg0.c) rg0.j1.p().a()).a()) {
            n(bundle, new j1(pVar));
        } else {
            com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, bundle, t0.class, new k1(pVar));
        }
    }

    public final void n(Bundle bundle, di5.l lVar) {
        long j16;
        int i16;
        long j17;
        int i17;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jCurrentTimeMillis2 = System.currentTimeMillis() % 100;
        ArrayList<String> stringArrayList = bundle.getStringArrayList("urls");
        if (stringArrayList != null && stringArrayList.size() == 1) {
            String str = stringArrayList.get(0);
            kotlin.jvm.internal.o.f(str, "get(...)");
            String strD = d.d(str);
            if (i().containsKey(strD)) {
                ConcurrentLinkedDeque concurrentLinkedDeque = (ConcurrentLinkedDeque) i().get(strD);
                if (concurrentLinkedDeque != null) {
                    concurrentLinkedDeque.add(lVar);
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PreloadLogic", "terry trace cgi mounted:" + strD + '#' + jCurrentTimeMillis2, null);
                return;
            }
        }
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("tmplTypes");
        ArrayList<String> stringArrayList2 = bundle.getStringArrayList("userNames");
        int i18 = bundle.getInt("openScene");
        int i19 = bundle.getInt("strip", 0);
        int i26 = bundle.getInt("stripType", 0);
        LinkedList<v0> linkedList = new LinkedList();
        if (stringArrayList != null) {
            int size = stringArrayList.size();
            int i27 = 0;
            while (i27 < size) {
                String str2 = stringArrayList.get(i27);
                if (str2 == null || str2.length() == 0) {
                    j17 = jCurrentTimeMillis;
                    i17 = size;
                } else {
                    i17 = size;
                    String str3 = stringArrayList.get(i27);
                    kotlin.jvm.internal.o.f(str3, "get(...)");
                    kotlin.jvm.internal.o.d(integerArrayList);
                    j17 = jCurrentTimeMillis;
                    Integer num = integerArrayList.get(i27);
                    kotlin.jvm.internal.o.f(num, "get(...)");
                    int iIntValue = num.intValue();
                    kotlin.jvm.internal.o.d(stringArrayList2);
                    String str4 = stringArrayList2.get(i27);
                    kotlin.jvm.internal.o.f(str4, "get(...)");
                    linkedList.add(new v0(str3, iIntValue, str4));
                    String str5 = stringArrayList.get(i27);
                    kotlin.jvm.internal.o.f(str5, "get(...)");
                    String strD2 = d.d(str5);
                    i().put(strD2, new ConcurrentLinkedDeque());
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PreloadLogic", "terry trace cgi send:" + strD2 + '#' + jCurrentTimeMillis2, null);
                }
                i27++;
                size = i17;
                jCurrentTimeMillis = j17;
            }
            j16 = jCurrentTimeMillis;
            i16 = 35;
        } else {
            j16 = jCurrentTimeMillis;
            i16 = 35;
        }
        be beVar = new be();
        beVar.f395476f = com.tencent.mm.pluginsdk.model.c.f178957a.a();
        beVar.f395477g = ((Number) ((oh5.n) v1.f89085a).getValue()).longValue();
        beVar.f395475e = new LinkedList();
        beVar.f395478h = i19;
        beVar.f395479i = i26;
        beVar.f395480m = uk1.l.h(true);
        ArrayList arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
        for (v0 v0Var : linkedList) {
            String str6 = v0Var.f89082a;
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(v0Var.f89084c, true);
            int i28 = d3VarN != null ? d3VarN.u2() ? 1 : 2 : 0;
            ye5 ye5Var = new ye5();
            ye5Var.f415131d = str6;
            ye5Var.f415132e = 0;
            ye5Var.f415133f = i18;
            ye5Var.f415134g = i28;
            n8 n8VarA = f89033i.a(str6);
            if (n8VarA != null) {
                ye5Var.f415132e = n8VarA.f405474h;
                if (!f89025a.f(n8VarA, v0Var.f89083b)) {
                    ye5Var.f415132e = 0;
                }
            }
            arrayList.add(ye5Var);
        }
        beVar.f395475e.addAll(arrayList);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PreloadLogic", "[batchSyncAppMsgContext]urlList ReqInfoList:%d openScene=" + i18, Integer.valueOf(beVar.f395475e.size()));
        ph5.n0.e0(ph5.n0.Q0(linkedList), null, null, null, 0, null, f1.f88912d, 31, null);
        LinkedList TypeInfoList = beVar.f395480m;
        kotlin.jvm.internal.o.f(TypeInfoList, "TypeInfoList");
        Iterator it = TypeInfoList.iterator();
        while (it.hasNext()) {
            int i29 = ((uz) it.next()).f412107d;
        }
        com.tencent.mm.modelbase.l lVar2 = new com.tencent.mm.modelbase.l();
        lVar2.f66577d = 2594;
        lVar2.f66576c = "/cgi-bin/mmbiz-bin/batchgetappmsg";
        lVar2.f66578e = 0;
        lVar2.f66579f = 0;
        lVar2.f66574a = beVar;
        lVar2.f66575b = new ce();
        tj4.a.b(908, (i18 == 0 || i18 != 90) ? i16 : 34, beVar.f395475e.size(), true);
        com.tencent.mm.modelbase.c3.d(lVar2.a(), new m1(j16, jCurrentTimeMillis2, lVar, stringArrayList), true);
    }

    public final void o(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PreloadLogic", "start in preCreate", null);
        g(i16, com.tencent.mm.pluginsdk.model.c.f178957a.a());
        k(-1);
        String PROCESS_MAIN = z9.f182649a;
        kotlin.jvm.internal.o.f(PROCESS_MAIN, "PROCESS_MAIN");
        com.tencent.mm.ipcinvoker.f.a(PROCESS_MAIN, null, b1.f88827d, null);
        f89033i.getClass();
        f89028d.k();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PreloadLogic", "clear() isOk:true", null);
        uk1.l lVar = uk1.l.f373586a;
        ((rd5.t0) rd5.t0.f344539d).h(uk1.f.f373576d, "tmplPreload");
    }

    public final Object p(List list, int i16, Object obj) {
        return list.size() > i16 ? list.get(i16) : obj;
    }

    public final int r(int i16) {
        if (i16 == 0) {
            return 2;
        }
        if (i16 == 1) {
            return 13;
        }
        if (i16 == 2) {
            return 14;
        }
        if (i16 == 90) {
            return 1;
        }
        if (i16 != 92) {
            return i16 != 126 ? 0 : 6;
        }
        return 2;
    }
}
