package com.tencent.mm.plugin.appbrand.report.model;

import android.util.Pair;
import android.util.SparseArray;
import com.tencent.mm.plugin.appbrand.page.qd;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Deque;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class i implements y, t {

    /* renamed from: b, reason: collision with root package name */
    public final String f82899b;

    /* renamed from: c, reason: collision with root package name */
    public final SparseArray f82900c = new SparseArray();

    /* renamed from: d, reason: collision with root package name */
    public final Deque f82901d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public boolean f82902e = true;

    /* renamed from: f, reason: collision with root package name */
    public String f82903f;

    /* renamed from: g, reason: collision with root package name */
    public v f82904g;

    public i(String str, String str2) {
        this.f82899b = str;
        synchronized (this) {
            this.f82903f = str2;
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.report.model.t
    public synchronized void b(com.tencent.luggage.sdk.jsapi.component.b bVar) {
        if (this.f82902e) {
            q(bVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0013  */
    @Override // com.tencent.mm.plugin.appbrand.report.model.y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean c(java.lang.String r2) {
        /*
            r1 = this;
            monitor-enter(r1)
            java.lang.String r0 = r1.f82903f     // Catch: java.lang.Throwable -> L16
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r0)     // Catch: java.lang.Throwable -> L16
            if (r0 != 0) goto L13
            java.lang.String r0 = r1.f82903f     // Catch: java.lang.Throwable -> L16
            boolean r2 = r0.equals(r2)     // Catch: java.lang.Throwable -> L16
            if (r2 == 0) goto L13
            r2 = 1
            goto L14
        L13:
            r2 = 0
        L14:
            monitor-exit(r1)
            return r2
        L16:
            r2 = move-exception
            monitor-exit(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.report.model.i.c(java.lang.String):boolean");
    }

    @Override // com.tencent.mm.plugin.appbrand.report.model.t
    public void e(com.tencent.luggage.sdk.jsapi.component.b bVar, com.tencent.luggage.sdk.jsapi.component.b bVar2, qd qdVar) {
        synchronized (this) {
            if (this.f82902e) {
                q(bVar);
                return;
            }
            if (qdVar == qd.NAVIGATE_BACK) {
                s(bVar, bVar2);
                return;
            }
            w wVar = null;
            if (this.f82904g != null) {
                synchronized (this) {
                    this.f82904g = null;
                    this.f82903f = null;
                    this.f82902e = false;
                }
            }
            if (bVar2 != null) {
                p(bVar2).f83021c = new x(2, bVar.f1());
            }
            v vVar = new v(bVar);
            if (bVar2 != null) {
                wVar = new w(bVar2.f1());
            }
            vVar.f83022d = wVar;
            r(vVar);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.report.model.t
    public void j(com.tencent.luggage.sdk.jsapi.component.b bVar) {
        synchronized (this) {
            v vVarP = p(bVar);
            Pair pairD = j.d(bVar);
            vVarP.f83021c = new x(((Integer) pairD.first).intValue(), (String) pairD.second);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.report.model.y
    public synchronized v o(com.tencent.luggage.sdk.jsapi.component.b bVar) {
        v vVar;
        v vVar2 = (v) this.f82900c.get(bVar.hashCode());
        return (vVar2 == null && (vVar = this.f82904g) != null && vVar.f83019a == bVar.hashCode()) ? this.f82904g : vVar2;
    }

    public final v p(com.tencent.luggage.sdk.jsapi.component.b bVar) {
        v vVarPeek = peek();
        if (vVarPeek == null) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            return new v(bVar);
        }
        if (vVarPeek.f83019a == bVar.hashCode()) {
            return vVarPeek;
        }
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        m2.n("MicroMsg.AppBrandPageVisitStack", new Throwable(), "mismatch stack order", new Object[0]);
        return vVarPeek;
    }

    @Override // com.tencent.mm.plugin.appbrand.report.model.y
    public synchronized v peek() {
        return (v) ((LinkedList) this.f82901d).peekFirst();
    }

    public final synchronized void q(com.tencent.luggage.sdk.jsapi.component.b bVar) {
        this.f82903f = bVar.f1();
        this.f82902e = false;
        r(new v(bVar));
        peek().f83022d = x8.K0(this.f82899b) ? null : new w(this.f82899b);
    }

    public synchronized void r(v vVar) {
        int i16 = vVar.f83019a;
        if (((LinkedList) this.f82901d).peekFirst() != vVar) {
            ((LinkedList) this.f82901d).offerFirst(vVar);
        }
        this.f82900c.put(vVar.f83019a, vVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x005c A[Catch: all -> 0x007e, TryCatch #3 {, blocks: (B:3:0x0001, B:5:0x000c, B:7:0x0014, B:10:0x0017, B:11:0x0018, B:12:0x0019, B:13:0x002f, B:15:0x0036, B:17:0x0039, B:19:0x0041, B:23:0x0055, B:26:0x0058, B:27:0x0059, B:29:0x005c, B:30:0x0064, B:34:0x007c, B:35:0x007d, B:6:0x000d, B:20:0x0042, B:22:0x004e, B:14:0x0030), top: B:45:0x0001, inners: #0, #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0030 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized void s(com.tencent.luggage.sdk.jsapi.component.b r7, com.tencent.luggage.sdk.jsapi.component.b r8) {
        /*
            r6 = this;
            monitor-enter(r6)
            java.lang.String r0 = r8.f1()     // Catch: java.lang.Throwable -> L7e
            boolean r0 = r6.c(r0)     // Catch: java.lang.Throwable -> L7e
            r1 = 0
            if (r0 == 0) goto L19
            monitor-enter(r6)     // Catch: java.lang.Throwable -> L7e
            r6.f82904g = r1     // Catch: java.lang.Throwable -> L16
            r6.f82903f = r1     // Catch: java.lang.Throwable -> L16
            r2 = 0
            r6.f82902e = r2     // Catch: java.lang.Throwable -> L16
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L7e
            goto L19
        L16:
            r7 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L7e
            throw r7     // Catch: java.lang.Throwable -> L7e
        L19:
            com.tencent.mm.plugin.appbrand.report.model.v r2 = r6.p(r8)     // Catch: java.lang.Throwable -> L7e
            r6.f82904g = r2     // Catch: java.lang.Throwable -> L7e
            com.tencent.mm.plugin.appbrand.report.model.x r3 = new com.tencent.mm.plugin.appbrand.report.model.x     // Catch: java.lang.Throwable -> L7e
            java.lang.String r4 = r7.f1()     // Catch: java.lang.Throwable -> L7e
            r5 = 1
            r3.<init>(r5, r4)     // Catch: java.lang.Throwable -> L7e
            r2.f83021c = r3     // Catch: java.lang.Throwable -> L7e
            int r2 = r7.hashCode()     // Catch: java.lang.Throwable -> L7e
        L2f:
            monitor-enter(r6)     // Catch: java.lang.Throwable -> L7e
            java.util.Deque r3 = r6.f82901d     // Catch: java.lang.Throwable -> L7b
            boolean r3 = r3.isEmpty()     // Catch: java.lang.Throwable -> L7b
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L7e
            if (r3 != 0) goto L5a
            com.tencent.mm.plugin.appbrand.report.model.v r3 = r6.peek()     // Catch: java.lang.Throwable -> L7e
            int r3 = r3.f83019a     // Catch: java.lang.Throwable -> L7e
            if (r3 == r2) goto L5a
            monitor-enter(r6)     // Catch: java.lang.Throwable -> L7e
            java.util.Deque r3 = r6.f82901d     // Catch: java.lang.Throwable -> L57
            java.util.LinkedList r3 = (java.util.LinkedList) r3     // Catch: java.lang.Throwable -> L57
            java.lang.Object r3 = r3.pollFirst()     // Catch: java.lang.Throwable -> L57
            com.tencent.mm.plugin.appbrand.report.model.v r3 = (com.tencent.mm.plugin.appbrand.report.model.v) r3     // Catch: java.lang.Throwable -> L57
            if (r3 == 0) goto L55
            int r3 = r3.f83019a     // Catch: java.lang.Throwable -> L57
            android.util.SparseArray r4 = r6.f82900c     // Catch: java.lang.Throwable -> L57
            r4.remove(r3)     // Catch: java.lang.Throwable -> L57
        L55:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L7e
            goto L2f
        L57:
            r7 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L7e
            throw r7     // Catch: java.lang.Throwable -> L7e
        L5a:
            if (r0 == 0) goto L64
            com.tencent.mm.plugin.appbrand.report.model.v r0 = new com.tencent.mm.plugin.appbrand.report.model.v     // Catch: java.lang.Throwable -> L7e
            r0.<init>(r7)     // Catch: java.lang.Throwable -> L7e
            r6.r(r0)     // Catch: java.lang.Throwable -> L7e
        L64:
            com.tencent.mm.plugin.appbrand.report.model.v r0 = r6.p(r7)     // Catch: java.lang.Throwable -> L7e
            com.tencent.mm.plugin.appbrand.report.model.w r2 = new com.tencent.mm.plugin.appbrand.report.model.w     // Catch: java.lang.Throwable -> L7e
            java.lang.String r8 = r8.f1()     // Catch: java.lang.Throwable -> L7e
            r2.<init>(r8)     // Catch: java.lang.Throwable -> L7e
            r0.f83022d = r2     // Catch: java.lang.Throwable -> L7e
            com.tencent.mm.plugin.appbrand.report.model.v r7 = r6.p(r7)     // Catch: java.lang.Throwable -> L7e
            r7.f83021c = r1     // Catch: java.lang.Throwable -> L7e
            monitor-exit(r6)
            return
        L7b:
            r7 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L7e
            throw r7     // Catch: java.lang.Throwable -> L7e
        L7e:
            r7 = move-exception
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.report.model.i.s(com.tencent.luggage.sdk.jsapi.component.b, com.tencent.luggage.sdk.jsapi.component.b):void");
    }
}
