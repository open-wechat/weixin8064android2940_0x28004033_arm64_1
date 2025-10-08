package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.view.FinderLiveVisitorPluginLayout;
import wq4.rn1;
import wq4.sn1;
import wq4.t02;

/* loaded from: classes.dex */
public final class mk0 extends i implements le2.c, le2.b {

    /* renamed from: p, reason: collision with root package name */
    public final aj0.c f107450p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f107451q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f107452r;

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f107453s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f107454t;

    /* renamed from: u, reason: collision with root package name */
    public xb5.t f107455u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f107456v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mk0(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f107450p = statusMonitor;
        this.f107451q = oh5.h.a(new xj0(root, this));
        this.f107452r = oh5.h.a(new nj0(root, this));
        this.f107453s = oh5.h.a(new oj0(root, this));
        this.f107455u = xb5.t.f422308d;
        if (md2.k4.f304092a.X1(S0())) {
            return;
        }
        qb2.nc ncVar = qb2.nc.f334681a;
        if (qb2.nc.f334687d instanceof FinderLiveVisitorPluginLayout) {
            return;
        }
        v1();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object s1(com.tencent.mm.plugin.finder.live.plugin.mk0 r12, kotlin.coroutines.Continuation r13) {
        /*
            r12.getClass()
            boolean r0 = r13 instanceof com.tencent.mm.plugin.finder.live.plugin.qj0
            if (r0 == 0) goto L16
            r0 = r13
            com.tencent.mm.plugin.finder.live.plugin.qj0 r0 = (com.tencent.mm.plugin.finder.live.plugin.qj0) r0
            int r1 = r0.f107996g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f107996g = r1
            goto L1b
        L16:
            com.tencent.mm.plugin.finder.live.plugin.qj0 r0 = new com.tencent.mm.plugin.finder.live.plugin.qj0
            r0.<init>(r12, r13)
        L1b:
            java.lang.Object r13 = r0.f107994e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f107996g
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L41
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r12 = r0.f107993d
            m82.h r12 = (m82.h) r12
            kotlin.ResultKt.throwOnFailure(r13)
            goto L8a
        L31:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L39:
            java.lang.Object r12 = r0.f107993d
            com.tencent.mm.plugin.finder.live.plugin.mk0 r12 = (com.tencent.mm.plugin.finder.live.plugin.mk0) r12
            kotlin.ResultKt.throwOnFailure(r13)
            goto L6b
        L41:
            kotlin.ResultKt.throwOnFailure(r13)
            qp2.j r13 = r12.t1()
            android.view.ViewGroup r2 = r12.f3734d
            android.content.Context r6 = r2.getContext()
            java.lang.String r2 = "getContext(...)"
            kotlin.jvm.internal.o.f(r6, r2)
            r7 = 0
            r8 = 0
            r10 = 6
            r11 = 0
            r5 = r13
            qp2.j.r(r5, r6, r7, r8, r10, r11)
            kotlinx.coroutines.o0 r2 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r2 = kotlinx.coroutines.internal.b0.f293133a
            r0.f107993d = r12
            r0.f107996g = r4
            java.lang.Object r13 = m82.g.a(r13, r2, r0)
            if (r13 != r1) goto L6b
            goto L8c
        L6b:
            m82.h r13 = (m82.h) r13
            boolean r2 = r13 instanceof m82.i
            if (r2 == 0) goto L8a
            th5.l r2 = r13.f303344a
            if (r2 != 0) goto L79
            th5.l r2 = r0.getContext()
        L79:
            com.tencent.mm.plugin.finder.live.plugin.pj0 r4 = new com.tencent.mm.plugin.finder.live.plugin.pj0
            r5 = 0
            r4.<init>(r13, r5, r12)
            r0.f107993d = r13
            r0.f107996g = r3
            java.lang.Object r12 = kotlinx.coroutines.l.g(r2, r4, r0)
            if (r12 != r1) goto L8a
            goto L8c
        L8a:
            oh5.f0 r1 = oh5.f0.f319900a
        L8c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.mk0.s1(com.tencent.mm.plugin.finder.live.plugin.mk0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void K0(int i16) {
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
        if (mj0.f107448a[status.ordinal()] == 1) {
            v1();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        this.f107454t = false;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i
    public void e1(float f16) {
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }

    public final qp2.j t1() {
        rn1 rn1Var = new rn1();
        int i16 = 1;
        rn1Var.set(1, g32.i4.f235504a.a(10069));
        Context context = this.f106919f.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        rn1Var.set(2, np2.c.e(context));
        rn1Var.set(4, Long.valueOf(((zd2.x0) P0(zd2.x0.class)).f444313m));
        tb2.e eVar = tb2.e.f363001m;
        rn1Var.set(3, com.tencent.mm.protobuf.g.b(eVar != null ? ((zd2.x0) eVar.a(zd2.x0.class)).f444314n : null));
        rn1Var.set(5, Long.valueOf(((zd2.x0) P0(zd2.x0.class)).f444317q.getLong(0)));
        if (((zd2.v0) P0(zd2.v0.class)).Q) {
            i16 = 3;
        } else if (!((zd2.v0) P0(zd2.v0.class)).D4()) {
            i16 = 2;
        }
        rn1Var.set(6, Integer.valueOf(i16));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 10069;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivegetrewardwishlist";
        lVar.f66574a = rn1Var;
        lVar.f66575b = new sn1();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        com.tencent.mm.modelbase.i iVarAa = ((q42.e) ((pp2.b5) bv4.n0.c(pp2.b5.class))).aa();
        iVarAa.k(oVarA);
        return (qp2.j) iVarAa;
    }

    public final ne2.p u1() {
        return (ne2.p) ((oh5.n) this.f107451q).getValue();
    }

    public final void v1() {
        if (this.f107454t) {
            return;
        }
        this.f107454t = true;
        ((zd2.v6) P0(zd2.v6.class)).f444274g.observe(this, new fk0(this));
        ((zd2.k2) P0(zd2.k2.class)).f443867g.observe(this, new gk0(this));
        ((zd2.k2) P0(zd2.k2.class)).f443868h.observe(this, new hk0(this));
        ((zd2.v6) P0(zd2.v6.class)).f444275h.observe(this, new ik0(this));
    }

    public boolean w1() {
        t02 t02Var = (t02) ((zd2.v6) P0(zd2.v6.class)).f444273f.getValue();
        return t02Var != null && t02Var.getBoolean(0);
    }
}
