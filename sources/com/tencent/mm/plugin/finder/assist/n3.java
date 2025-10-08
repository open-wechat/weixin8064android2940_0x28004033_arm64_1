package com.tencent.mm.plugin.finder.assist;

import com.tencent.mm.autogen.events.FinderLocationRefreshEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import java.util.LinkedList;
import wq4.a72;
import wq4.oh5;
import wq4.qv3;

/* loaded from: classes2.dex */
public final class n3 {

    /* renamed from: a */
    public static final n3 f96932a = new n3();

    public final boolean a() {
        return ((to2.c0) ((b32.i1) d05.u.f207372a.e(pp2.f5.class).c(b32.i1.class))).A3();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00f8 A[Catch: Exception -> 0x01d4, TryCatch #1 {Exception -> 0x01d4, blocks: (B:116:0x00e4, B:118:0x00f8, B:121:0x0102, B:127:0x010e, B:129:0x012d, B:131:0x016c, B:138:0x0182), top: B:148:0x00e4 }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x010e A[Catch: Exception -> 0x01d4, TryCatch #1 {Exception -> 0x01d4, blocks: (B:116:0x00e4, B:118:0x00f8, B:121:0x0102, B:127:0x010e, B:129:0x012d, B:131:0x016c, B:138:0x0182), top: B:148:0x00e4 }] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.StringBuilder] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int b(wq4.wm0 r31, float r32, java.lang.Integer r33, int r34) {
        /*
            Method dump skipped, instructions count: 478
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.assist.n3.b(wq4.wm0, float, java.lang.Integer, int):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(com.tencent.mm.ui.MMActivity r13, boolean r14) {
        /*
            r12 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.o.g(r13, r0)
            java.lang.Class<yt4.n0> r0 = yt4.n0.class
            bv4.m r1 = bv4.n0.c(r0)
            yt4.n0 r1 = (yt4.n0) r1
            yt4.h0 r2 = yt4.h0.LOCAION
            yt4.g0 r3 = yt4.g0.f439603n
            yt4.e1 r1 = (yt4.e1) r1
            boolean r1 = r1.sa(r2, r3)
            r3 = 0
            if (r1 == 0) goto L2c
            bv4.m r0 = bv4.n0.c(r0)
            yt4.n0 r0 = (yt4.n0) r0
            yt4.g0 r1 = yt4.g0.f439604o
            yt4.e1 r0 = (yt4.e1) r0
            boolean r0 = r0.sa(r2, r1)
            if (r0 == 0) goto L2c
            r0 = 1
            goto L2d
        L2c:
            r0 = r3
        L2d:
            boolean r1 = r12.a()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "requestLocationPermission switchOpen="
            r2.<init>(r4)
            r2.append(r0)
            java.lang.String r4 = " checkLocationPermission="
            r2.append(r4)
            r2.append(r1)
            java.lang.String r4 = " needReasonTitle="
            r2.append(r4)
            r2.append(r14)
            java.lang.String r2 = r2.toString()
            r4 = 0
            java.lang.String r5 = "Finder.FinderLbsManager"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r2, r4)
            if (r1 == 0) goto L9b
            if (r0 != 0) goto L9b
            android.content.Intent r0 = new android.content.Intent
            r0.<init>()
            java.lang.String r1 = "com.tencent.mm.plugin.setting.ui.setting.SettingsSystemPermissionUI"
            r0.setClassName(r13, r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r1.add(r0)
            java.util.Collections.reverse(r1)
            java.lang.Object[] r5 = r1.toArray()
            java.lang.String r6 = "com/tencent/mm/plugin/finder/assist/FinderLbsManager"
            java.lang.String r7 = "requestLocationPermission"
            java.lang.String r8 = "(Lcom/tencent/mm/ui/MMActivity;Z)V"
            java.lang.String r9 = "Undefined"
            java.lang.String r10 = "startActivity"
            java.lang.String r11 = "(Landroid/content/Intent;)V"
            r4 = r13
            ie0.a.d(r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.Object r0 = r1.get(r3)
            android.content.Intent r0 = (android.content.Intent) r0
            r13.startActivity(r0)
            java.lang.String r2 = "com/tencent/mm/plugin/finder/assist/FinderLbsManager"
            java.lang.String r3 = "requestLocationPermission"
            java.lang.String r4 = "(Lcom/tencent/mm/ui/MMActivity;Z)V"
            java.lang.String r5 = "Undefined"
            java.lang.String r6 = "startActivity"
            java.lang.String r7 = "(Landroid/content/Intent;)V"
            r1 = r13
            ie0.a.f(r1, r2, r3, r4, r5, r6, r7)
        L9b:
            d05.u r0 = d05.u.f207372a
            java.lang.Class<pp2.f5> r1 = pp2.f5.class
            d05.v r0 = r0.e(r1)
            java.lang.Class<b32.i1> r1 = b32.i1.class
            d05.c r0 = r0.c(r1)
            b32.i1 r0 = (b32.i1) r0
            to2.c0 r0 = (to2.c0) r0
            r0.F3(r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.assist.n3.c(com.tencent.mm.ui.MMActivity, boolean):void");
    }

    public final boolean d() {
        final Object obj = new Object();
        try {
            synchronized (obj) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLbsManager", "start syncWaitLbs", null);
                final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
                new IListener<FinderLocationRefreshEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.assist.FinderLbsManager$syncWaitLbs$1$listener$1
                    {
                        this.__eventId = 825179210;
                    }

                    @Override // com.tencent.mm.sdk.event.IListener
                    public boolean callback(IEvent iEvent) {
                        FinderLocationRefreshEvent event = (FinderLocationRefreshEvent) iEvent;
                        kotlin.jvm.internal.o.g(event, "event");
                        dead();
                        Object obj2 = obj;
                        synchronized (obj2) {
                            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLbsManager", "notify syncWaitLbs", null);
                            obj2.notifyAll();
                        }
                        return true;
                    }
                }.alive();
                if (!b32.i1.Y2((b32.i1) d05.u.f207372a.e(pp2.f5.class).c(b32.i1.class), true, null, 2, null)) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLbsManager", "syncWaitLbs no permission", null);
                    return false;
                }
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLbsManager", "wait syncWaitLbs", null);
                obj.wait(5000L);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLbsManager", "syncWaitLbs ok", null);
                return true;
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("Finder.FinderLbsManager", th6, "syncWaitLbs exception", new Object[0]);
            return false;
        }
    }

    public final a72 e(qv3 qv3Var, float f16, float f17, String str) {
        oh5 oh5Var;
        String str2 = null;
        if (qv3Var == null) {
            return null;
        }
        a72 a72Var = new a72();
        a72Var.set(0, Float.valueOf(f16));
        a72Var.set(1, Float.valueOf(f17));
        a72Var.set(2, str);
        a72Var.set(3, qv3Var.f408527e);
        LinkedList linkedList = qv3Var.f408532m;
        if (linkedList != null && (oh5Var = (oh5) ph5.n0.X(linkedList)) != null) {
            str2 = oh5Var.f406577d;
        }
        a72Var.set(4, str2);
        a72Var.set(5, qv3Var.f408526d);
        a72Var.set(6, Integer.valueOf(qv3Var.f408535p));
        return a72Var;
    }
}
