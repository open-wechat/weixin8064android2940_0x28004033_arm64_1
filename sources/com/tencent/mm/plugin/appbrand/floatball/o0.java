package com.tencent.mm.plugin.appbrand.floatball;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.backgroundrunning.MMBackgroundRunningOperationParcel;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.ball.service.m4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.ui.widget.dialog.r1;
import tw4.u7;

/* loaded from: classes8.dex */
public class o0 extends m4 implements com.tencent.mm.plugin.appbrand.jsapi.g0 {

    /* renamed from: v, reason: collision with root package name */
    public final k6 f73701v;

    /* renamed from: w, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.backgroundrunning.v0 f73702w;

    /* renamed from: x, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.backgroundrunning.u0 f73703x;

    public o0(wh1.w wVar, k6 k6Var) {
        super(wVar);
        this.f73703x = new m0(this);
        this.f73701v = k6Var;
        k6Var.l(this);
        m2.j("MicroMsg.AppBrand.AppBrandVOIPFloatBallHelper", "create, runtime:%s", Integer.valueOf(k6Var.hashCode()));
        this.f73702w = (com.tencent.mm.plugin.appbrand.backgroundrunning.v0) bv4.n0.c(com.tencent.mm.plugin.appbrand.backgroundrunning.v0.class);
    }

    public void A2(Context context, n0 n0Var) {
        r1 r1Var = new r1(context);
        r1Var.g(context.getString(R.string.a5l));
        r1Var.m(R.string.a5m);
        r1Var.l(new j0(this, n0Var));
        r1Var.o();
    }

    public final void B2() {
        if (bv4.n0.c(com.tencent.mm.plugin.appbrand.backgroundrunning.v0.class) != null) {
            MMBackgroundRunningOperationParcel mMBackgroundRunningOperationParcel = new MMBackgroundRunningOperationParcel();
            mMBackgroundRunningOperationParcel.f72528d = this.f73701v.f70470m;
            mMBackgroundRunningOperationParcel.f72529e = 4;
            mMBackgroundRunningOperationParcel.f72530f = 2;
            m2.j("MicroMsg.AppBrand.AppBrandVOIPFloatBallHelper", "stopVOIP, appId:%s", this.f73701v.f70470m);
            ((com.tencent.mm.plugin.appbrand.backgroundrunning.k) ((com.tencent.mm.plugin.appbrand.backgroundrunning.v0) bv4.n0.c(com.tencent.mm.plugin.appbrand.backgroundrunning.v0.class))).da(mMBackgroundRunningOperationParcel);
        }
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void E1() {
        m2.j("MicroMsg.AppBrand.AppBrandVOIPFloatBallHelper", "onEnterPage, runtime:%s", Integer.valueOf(this.f73701v.hashCode()));
        if (z1() != null) {
            f2(false);
        }
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void F1() {
        k6 k6Var = this.f73701v;
        m2.j("MicroMsg.AppBrand.AppBrandVOIPFloatBallHelper", "onExitPage, runtime:%s", Integer.valueOf(k6Var.hashCode()));
        if (z1() != null) {
            f2(true);
            u7.makeText(k6Var.U(), R.string.a5n, 0).show();
        }
        zh1.x xVar = this.f87724h;
        if (xVar != null) {
            xVar.i(this.f87720d);
        }
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void O1() {
        m2.j("MicroMsg.AppBrand.AppBrandVOIPFloatBallHelper", "onReceivedBallInfoRemovedEvent, runtime:%s", Integer.valueOf(this.f73701v.hashCode()));
        q2();
        B2();
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void P1() {
        m2.j("MicroMsg.AppBrand.AppBrandVOIPFloatBallHelper", "onReceivedFinishWhenSwitchBallEvent, runtime:%s", Integer.valueOf(this.f73701v.hashCode()));
        this.f87776n.q(true);
    }

    @Override // com.tencent.mm.plugin.ball.service.m4
    public boolean p2(int i16) {
        m2.j("MicroMsg.AppBrand.AppBrandVOIPFloatBallHelper", "onClose, runtime:%s", Integer.valueOf(this.f73701v.hashCode()));
        if (!B1()) {
            return false;
        }
        if (!z2()) {
            x2(i16);
            return false;
        }
        m2.j("MicroMsg.AppBrand.AppBrandVOIPFloatBallHelper", "onClose, should show voip tip", null);
        A2(this.f87776n.getActivity(), new i0(this, i16));
        return false;
    }

    @Override // com.tencent.mm.plugin.ball.service.m4
    public void r2() {
        m2.j("MicroMsg.AppBrand.AppBrandVOIPFloatBallHelper", "onDestroy, runtime:%s", Integer.valueOf(this.f73701v.hashCode()));
        super.r2();
        com.tencent.mm.plugin.appbrand.backgroundrunning.v0 v0Var = this.f73702w;
        if (v0Var != null) {
            ((com.tencent.mm.plugin.appbrand.backgroundrunning.k) v0Var).fa(this.f73703x);
        }
    }

    public final int w2() {
        l81.i iVar;
        k6 k6Var = this.f73701v;
        if (k6Var == null || (iVar = (l81.i) k6Var.Y(l81.i.class)) == null) {
            return 32;
        }
        boolean z16 = iVar.f296580e;
        m2.j("MicroMsg.AppBrand.AppBrandVOIPFloatBallHelper", "getCurrentVOIPState, enableMic:%s", Boolean.valueOf(z16));
        return z16 ? 32 : 64;
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d, zh1.t
    public void x(int i16, String str) {
        m2.j("MicroMsg.AppBrand.AppBrandVOIPFloatBallHelper", "onCreate, type:%s, key:%s", Integer.valueOf(i16), str);
        super.x(i16, str);
        U1(2);
        com.tencent.mm.plugin.appbrand.backgroundrunning.v0 v0Var = this.f73702w;
        if (v0Var != null) {
            ((com.tencent.mm.plugin.appbrand.backgroundrunning.k) v0Var).aa(this.f73703x);
        }
    }

    public final void x2(int i16) {
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        wh1.w wVar = this.f87776n;
        if (((g70.f) jVar).ya(wVar.getActivity())) {
            y2(i16);
        } else {
            t.a(wVar.getActivity(), 17, new k0(this, i16));
        }
    }

    public final void y2(int i16) {
        A1().f87677m = h2(i16);
        G0();
        com.tencent.mm.plugin.ball.ui.e0.b(this.f87776n, this.f87724h.E(), new l0(this));
    }

    public boolean z2() {
        return B1() && !r4.G().i("has_shown_appbrand_voip_tip", false);
    }
}
