package com.tencent.mm.plugin.report.service;

import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import nt0.kc;
import wq4.wi6;
import wq4.yf;

/* loaded from: classes6.dex */
public final class c1 {

    /* renamed from: a */
    public static final c1 f148820a = new c1();

    /* renamed from: b */
    public static final oh5.g f148821b;

    /* renamed from: c */
    public static final oh5.g f148822c;

    /* renamed from: d */
    public static final oh5.g f148823d;

    /* renamed from: e */
    public static long f148824e;

    /* renamed from: f */
    public static final List f148825f;

    /* renamed from: g */
    public static final List f148826g;

    static {
        m2.j("MicroMsg.UserDataOperationReporter", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
        long jCurrentTimeMillis = System.currentTimeMillis() % 3600000;
        m2.j("MicroMsg.UserDataOperationReporter", "upload delay " + jCurrentTimeMillis + "ms", null);
        ((rd5.t0) rd5.t0.f344539d).k(t0.f148977d, jCurrentTimeMillis, "MicroMsg.UserDataOperationReporter");
        f148821b = oh5.h.a(z0.f148998d);
        f148822c = oh5.h.a(w0.f148987d);
        f148823d = oh5.h.a(v0.f148986d);
        f148825f = ph5.c0.i("3_11", "12_11", "5_11", "22_11", "3_10", "12_10", "5_10", "22_10", "2_8", "1_8");
        f148826g = ph5.b0.c("10_12");
    }

    public static final boolean a(c1 c1Var, int i16, int i17) {
        c1Var.getClass();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(i16);
        sb6.append('_');
        sb6.append(i17);
        return f148826g.contains(sb6.toString());
    }

    public static final void b(c1 c1Var, yf yfVar) {
        c1Var.getClass();
        long jE = kc.e() / 86400;
        if (f148824e == jE) {
            m2.j("MicroMsg.UserDataOperationReporter", "no time to upload.", null);
            return;
        }
        f148824e = jE;
        StringBuilder sb6 = new StringBuilder("upload. size ");
        LinkedList linkedList = yfVar.f415139d;
        sb6.append(linkedList != null ? Integer.valueOf(linkedList.size()) : null);
        m2.j("MicroMsg.UserDataOperationReporter", sb6.toString(), null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedList<wi6> linkedList2 = yfVar.f415139d;
        if (linkedList2 != null) {
            for (wi6 wi6Var : linkedList2) {
                long j16 = wi6Var.f413463f / 86400;
                if (linkedHashMap.get(Long.valueOf(j16)) == null) {
                    linkedHashMap.put(Long.valueOf(j16), new LinkedList());
                }
                LinkedList linkedList3 = (LinkedList) linkedHashMap.get(Long.valueOf(j16));
                if (linkedList3 != null) {
                    linkedList3.add(wi6Var);
                }
            }
        }
        yfVar.f415139d = new LinkedList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            long jLongValue = ((Number) entry.getKey()).longValue();
            long j17 = f148824e;
            if (jLongValue == j17) {
                m2.j("MicroMsg.UserDataOperationReporter", "today size: " + ((LinkedList) entry.getValue()).size(), null);
                yfVar.f415139d.addAll((Collection) entry.getValue());
                f148820a.f();
            } else if (j17 - ((Number) entry.getKey()).longValue() <= 7) {
                new sl3.g((LinkedList) entry.getValue()).j().s(new b1(entry, yfVar));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x0026, code lost:
    
        if (r0 == false) goto L94;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void e(int r8, int r9) {
        /*
            boolean r0 = rg0.j1.a()
            r1 = 0
            if (r0 == 0) goto La4
            rg0.m r0 = rg0.j1.b()
            rg0.j r0 = r0.d()
            rg0.j r2 = rg0.j.WeChat
            if (r0 == r2) goto La4
            r0 = 10
            r2 = 0
            if (r9 != r0) goto L2a
            java.lang.String r0 = "android.permission.ACCESS_FINE_LOCATION"
            android.content.Context r3 = com.tencent.mm.sdk.platformtools.a3.f181960a     // Catch: java.lang.Exception -> L25
            int r0 = u3.j.a(r3, r0)     // Catch: java.lang.Exception -> L25
            if (r0 == 0) goto L23
            goto L25
        L23:
            r0 = 1
            goto L26
        L25:
            r0 = r2
        L26:
            if (r0 != 0) goto L2a
            goto La4
        L2a:
            com.tencent.mm.plugin.report.service.c1 r0 = com.tencent.mm.plugin.report.service.c1.f148820a
            java.util.List r3 = r0.c()
            int r3 = r3.size()
            if (r3 <= 0) goto L8c
            java.util.List r3 = r0.c()
            monitor-enter(r3)
            java.util.List r0 = r0.c()     // Catch: java.lang.Throwable -> L89
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L89
        L43:
            boolean r4 = r0.hasNext()     // Catch: java.lang.Throwable -> L89
            if (r4 == 0) goto L77
            java.lang.Object r4 = r0.next()     // Catch: java.lang.Throwable -> L89
            oh5.l r4 = (oh5.l) r4     // Catch: java.lang.Throwable -> L89
            java.lang.Object r5 = r4.f319907d     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L89
            java.lang.Number r5 = (java.lang.Number) r5     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L89
            int r5 = r5.intValue()     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L89
            java.lang.Object r4 = r4.f319908e     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L89
            java.lang.Number r4 = (java.lang.Number) r4     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L89
            int r4 = r4.intValue()     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L89
            rd5.u0 r6 = rd5.t0.f344539d     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L89
            com.tencent.mm.plugin.report.service.u0 r7 = new com.tencent.mm.plugin.report.service.u0     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L89
            r7.<init>(r5, r4)     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L89
            java.lang.String r4 = "MicroMsg.UserDataOperationReporter"
            rd5.t0 r6 = (rd5.t0) r6     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L89
            r6.h(r7, r4)     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L89
            goto L43
        L6e:
            r4 = move-exception
            java.lang.String r5 = "MicroMsg.UserDataOperationReporter"
            java.lang.Object[] r6 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L89
            com.tencent.mm.sdk.platformtools.m2.n(r5, r4, r1, r6)     // Catch: java.lang.Throwable -> L89
            goto L43
        L77:
            com.tencent.mm.plugin.report.service.c1 r0 = com.tencent.mm.plugin.report.service.c1.f148820a     // Catch: java.lang.Throwable -> L89
            java.util.List r0 = r0.c()     // Catch: java.lang.Throwable -> L89
            r0.clear()     // Catch: java.lang.Throwable -> L89
            java.lang.String r0 = "MicroMsg.UserDataOperationReporter"
            java.lang.String r4 = "acc ready."
            com.tencent.mm.sdk.platformtools.m2.j(r0, r4, r1)     // Catch: java.lang.Throwable -> L89
            monitor-exit(r3)
            goto L8c
        L89:
            r8 = move-exception
            monitor-exit(r3)
            throw r8
        L8c:
            rd5.u0 r0 = rd5.t0.f344539d     // Catch: java.lang.Exception -> L9b
            com.tencent.mm.plugin.report.service.u0 r3 = new com.tencent.mm.plugin.report.service.u0     // Catch: java.lang.Exception -> L9b
            r3.<init>(r8, r9)     // Catch: java.lang.Exception -> L9b
            java.lang.String r8 = "MicroMsg.UserDataOperationReporter"
            rd5.t0 r0 = (rd5.t0) r0     // Catch: java.lang.Exception -> L9b
            r0.h(r3, r8)     // Catch: java.lang.Exception -> L9b
            goto La3
        L9b:
            r8 = move-exception
            java.lang.String r9 = "MicroMsg.UserDataOperationReporter"
            java.lang.Object[] r0 = new java.lang.Object[r2]
            com.tencent.mm.sdk.platformtools.m2.n(r9, r8, r1, r0)
        La3:
            return
        La4:
            java.lang.String r0 = "MicroMsg.UserDataOperationReporter"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "acc not ready("
            r2.<init>(r3)
            boolean r3 = rg0.j1.a()
            r2.append(r3)
            java.lang.String r3 = "), or wechat or no permission."
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            com.tencent.mm.sdk.platformtools.m2.s(r0, r2, r1)
            com.tencent.mm.plugin.report.service.c1 r0 = com.tencent.mm.plugin.report.service.c1.f148820a
            java.util.List r0 = r0.c()
            oh5.l r1 = new oh5.l
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r1.<init>(r8, r9)
            r0.add(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.report.service.c1.e(int, int):void");
    }

    public final List c() {
        return (List) ((oh5.n) f148823d).getValue();
    }

    public final yf d() {
        return (yf) ((oh5.n) f148822c).getValue();
    }

    public final void f() {
        ((rd5.t0) rd5.t0.f344539d).h(y0.f148996d, "MicroMsg.UserDataOperationReporter");
    }
}
