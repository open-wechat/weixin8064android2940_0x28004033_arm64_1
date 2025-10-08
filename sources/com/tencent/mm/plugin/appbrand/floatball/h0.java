package com.tencent.mm.plugin.appbrand.floatball;

import com.tencent.mm.plugin.appbrand.backgroundrunning.MMBackgroundRunningOperationParcel;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.ball.service.m4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class h0 extends m4 {

    /* renamed from: v, reason: collision with root package name */
    public final k6 f73674v;

    /* renamed from: w, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.backgroundrunning.v0 f73675w;

    /* renamed from: x, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.backgroundrunning.u0 f73676x;

    public h0(wh1.w wVar, k6 k6Var) {
        super(wVar);
        this.f73676x = new g0(this);
        this.f73674v = k6Var;
        m2.j("MicroMsg.AppBrandLocationFloatBallHelper", "create, runtime:%s", Integer.valueOf(k6Var.hashCode()));
        this.f73675w = (com.tencent.mm.plugin.appbrand.backgroundrunning.v0) bv4.n0.c(com.tencent.mm.plugin.appbrand.backgroundrunning.v0.class);
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void E1() {
        m2.j("MicroMsg.AppBrandLocationFloatBallHelper", "onEnterPage, runtime:%s", Integer.valueOf(this.f73674v.hashCode()));
        if (z1() != null) {
            f2(false);
        }
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void F1() {
        m2.j("MicroMsg.AppBrandLocationFloatBallHelper", "onExitPage, runtime:%s", Integer.valueOf(this.f73674v.hashCode()));
        if (z1() != null) {
            f2(true);
        }
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void O1() {
        m2.j("MicroMsg.AppBrandLocationFloatBallHelper", "onReceivedBallInfoRemovedEvent, runtime:%s", Integer.valueOf(this.f73674v.hashCode()));
        q2();
        x2();
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void P1() {
        m2.j("MicroMsg.AppBrandLocationFloatBallHelper", "onReceivedFinishWhenSwitchBallEvent, runtime:%s", Integer.valueOf(this.f73674v.hashCode()));
        this.f87776n.q(true);
    }

    @Override // com.tencent.mm.plugin.ball.service.m4
    public boolean p2(int i16) {
        m2.j("MicroMsg.AppBrandLocationFloatBallHelper", "onClose, runtime:%s", Integer.valueOf(this.f73674v.hashCode()));
        if (!B1()) {
            return false;
        }
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        wh1.w wVar = this.f87776n;
        if (((g70.f) jVar).ya(wVar.getActivity())) {
            w2(i16);
            return true;
        }
        t.a(wVar.getActivity(), 7, new e0(this, i16));
        return true;
    }

    @Override // com.tencent.mm.plugin.ball.service.m4
    public void r2() {
        m2.j("MicroMsg.AppBrandLocationFloatBallHelper", "onDestroy, runtime:%s", Integer.valueOf(this.f73674v.hashCode()));
        super.r2();
        com.tencent.mm.plugin.appbrand.backgroundrunning.v0 v0Var = this.f73675w;
        if (v0Var != null) {
            ((com.tencent.mm.plugin.appbrand.backgroundrunning.k) v0Var).fa(this.f73676x);
        }
    }

    public final void w2(int i16) {
        A1().f87677m = h2(i16);
        G0();
        com.tencent.mm.plugin.ball.ui.e0.b(this.f87776n, this.f87724h.E(), new f0(this));
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d, zh1.t
    public void x(int i16, String str) {
        m2.j("MicroMsg.AppBrandLocationFloatBallHelper", "onCreate, type:%s, key:%s", Integer.valueOf(i16), str);
        super.x(i16, str);
        U1(2);
        com.tencent.mm.plugin.appbrand.backgroundrunning.v0 v0Var = this.f73675w;
        if (v0Var != null) {
            ((com.tencent.mm.plugin.appbrand.backgroundrunning.k) v0Var).aa(this.f73676x);
        }
    }

    public final void x2() {
        if (bv4.n0.c(com.tencent.mm.plugin.appbrand.backgroundrunning.v0.class) != null) {
            MMBackgroundRunningOperationParcel mMBackgroundRunningOperationParcel = new MMBackgroundRunningOperationParcel();
            mMBackgroundRunningOperationParcel.f72528d = this.f73674v.f70470m;
            mMBackgroundRunningOperationParcel.f72529e = 2;
            mMBackgroundRunningOperationParcel.f72530f = 2;
            m2.j("MicroMsg.AppBrandLocationFloatBallHelper", "stopLocationBackground, appId:%s", this.f73674v.f70470m);
            ((com.tencent.mm.plugin.appbrand.backgroundrunning.k) ((com.tencent.mm.plugin.appbrand.backgroundrunning.v0) bv4.n0.c(com.tencent.mm.plugin.appbrand.backgroundrunning.v0.class))).da(mMBackgroundRunningOperationParcel);
        }
    }
}
