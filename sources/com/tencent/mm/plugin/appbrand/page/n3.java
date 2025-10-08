package com.tencent.mm.plugin.appbrand.page;

import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class n3 implements q4 {

    /* renamed from: d, reason: collision with root package name */
    public boolean f81806d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f81807e = false;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ qd f81808f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ u2 f81809g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ u2 f81810h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f81811i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ g3 f81812m;

    public n3(g3 g3Var, qd qdVar, u2 u2Var, u2 u2Var2, long j16) {
        this.f81812m = g3Var;
        this.f81808f = qdVar;
        this.f81809g = u2Var;
        this.f81810h = u2Var2;
        this.f81811i = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        u2 u2Var;
        Object objX;
        if (this.f81806d || this.f81812m.f81547d) {
            return;
        }
        this.f81806d = true;
        if (this.f81812m.getPageCount() == 0) {
            return;
        }
        synchronized (this.f81812m.f81555o) {
            u2Var = (u2) this.f81812m.f81556p.peekFirst();
        }
        qd qdVar = this.f81808f;
        qd qdVar2 = qd.SWITCH_TAB;
        qd qdVar3 = qd.RE_LAUNCH;
        qd qdVar4 = qd.AUTO_RE_LAUNCH;
        Object objW = null;
        if (xn.a.b(new qd[]{qdVar2, qdVar3, qdVar4}, qdVar)) {
            this.f81812m.i(u2Var, null);
        }
        boolean z16 = !this.f81807e;
        qd qdVar5 = this.f81808f;
        boolean z17 = qdVar5 == qd.REDIRECT_TO || qdVar5 == qd.REWRITE_ROUTE || qdVar5 == qdVar2 || qdVar5 == qdVar3 || qdVar5 == qdVar4;
        Object[] objArr = new Object[6];
        objArr[0] = this.f81812m.getAppId();
        u2 u2Var2 = this.f81809g;
        objArr[1] = u2Var2 == null ? null : ue.a0.a(u2Var2.getCurrentUrl());
        objArr[2] = ue.a0.a(this.f81810h.getCurrentUrl());
        objArr[3] = Boolean.valueOf(z16);
        objArr[4] = Boolean.valueOf(z17);
        objArr[5] = this.f81808f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageContainer", "navigateToNext$navigateTask.run(), before switch page, appId[%s], out[%s] in[%s] animate[%b] close[%b] type[%s]", objArr);
        g3 g3Var = this.f81812m;
        g3Var.getClass();
        if (u2Var != null) {
            if (z17) {
                synchronized (g3Var.f81555o) {
                    g3Var.f81556p.remove(u2Var);
                    g3Var.f81557q.remove(u2Var);
                }
            }
            if (!u2Var.I) {
                u2Var.I = true;
                u2Var.E();
            }
            s3 s3Var = new s3(g3Var, z17, u2Var);
            if (z16) {
                q4 q4VarL0 = g3Var.l0(s3Var);
                objX = g3Var.X(u2Var);
                g3Var.i0(u2Var, objX, q4VarL0);
            } else {
                g3Var.g(u2Var);
                s3Var.run();
                objX = null;
            }
        } else {
            objX = null;
        }
        final g3 g3Var2 = this.f81812m;
        final long j16 = this.f81811i;
        final u2 u2Var3 = this.f81810h;
        final qd qdVar6 = this.f81808f;
        if (u2Var3 == null) {
            g3Var2.getClass();
        } else {
            synchronized (g3Var2.f81555o) {
                g3Var2.f81556p.remove(u2Var3);
                g3Var2.f81556p.push(u2Var3);
                g3Var2.f81557q.remove(u2Var3);
            }
            u2Var3.bringToFront();
            g3Var2.requestLayout();
            g3Var2.invalidate();
            if (u2Var3.I) {
                u2Var3.I = false;
                u2Var3.f82029J = false;
                u2Var3.G();
            }
            Runnable runnable = new Runnable() { // from class: com.tencent.mm.plugin.appbrand.page.g3$$e
                @Override // java.lang.Runnable
                public final void run() {
                    LinkedList linkedList;
                    g3 g3Var3 = g3Var2;
                    u2 u2Var4 = u2Var3;
                    long j17 = j16;
                    qd qdVar7 = qdVar6;
                    g3Var3.getClass();
                    u2Var4.u(j17, qdVar7);
                    synchronized (g3Var3.f81555o) {
                        linkedList = new LinkedList(g3Var3.f81559s);
                        g3Var3.f81559s.clear();
                    }
                    Iterator itDescendingIterator = linkedList.descendingIterator();
                    while (itDescendingIterator.hasNext()) {
                        ((q4) itDescendingIterator.next()).run();
                        itDescendingIterator.remove();
                    }
                }
            };
            if (z16) {
                q4 q4VarL02 = g3Var2.l0(runnable);
                objW = g3Var2.W(u2Var3);
                g3Var2.i0(u2Var3, objW, q4VarL02);
            } else {
                g3Var2.g(u2Var3);
                runnable.run();
            }
        }
        this.f81812m.R(this.f81808f, u2Var, this.f81810h, new v4(objW, objX));
        this.f81812m.G(u2Var, this.f81810h, this.f81808f);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.q4
    public void v5(boolean z16) {
        this.f81807e = z16;
    }
}
