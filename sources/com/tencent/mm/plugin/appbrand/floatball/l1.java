package com.tencent.mm.plugin.appbrand.floatball;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.backgroundrunning.MMBackgroundRunningOperationParcel;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.ball.service.m4;
import com.tencent.mm.plugin.cloudvoip.cloudvoice.service.n2;
import com.tencent.mm.plugin.cloudvoip.cloudvoice.service.o2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.ui.widget.dialog.r1;
import tw4.u7;

/* loaded from: classes8.dex */
public class l1 extends m4 implements com.tencent.mm.plugin.appbrand.jsapi.g0 {

    /* renamed from: v, reason: collision with root package name */
    public final k6 f73693v;

    /* renamed from: w, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.backgroundrunning.v0 f73694w;

    /* renamed from: x, reason: collision with root package name */
    public final Handler f73695x;

    /* renamed from: y, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.backgroundrunning.u0 f73696y;

    public l1(wh1.w wVar, k6 k6Var) {
        super(wVar);
        this.f73696y = new j1(this);
        this.f73693v = k6Var;
        k6Var.l(this);
        m2.j("MicroMsg.AppBrand.AppBrandVoIP1v1FloatBallHelper", "create, runtime:%s", Integer.valueOf(k6Var.hashCode()));
        this.f73694w = (com.tencent.mm.plugin.appbrand.backgroundrunning.v0) bv4.n0.c(com.tencent.mm.plugin.appbrand.backgroundrunning.v0.class);
        this.f73695x = new Handler(Looper.getMainLooper());
    }

    public final void A2() {
        if (bv4.n0.c(com.tencent.mm.plugin.appbrand.backgroundrunning.v0.class) != null) {
            MMBackgroundRunningOperationParcel mMBackgroundRunningOperationParcel = new MMBackgroundRunningOperationParcel();
            mMBackgroundRunningOperationParcel.f72528d = this.f73693v.f70470m;
            mMBackgroundRunningOperationParcel.f72529e = 16;
            mMBackgroundRunningOperationParcel.f72530f = 2;
            m2.j("MicroMsg.AppBrand.AppBrandVoIP1v1FloatBallHelper", "stopVOIP, appId:%s", this.f73693v.f70470m);
            ((com.tencent.mm.plugin.appbrand.backgroundrunning.k) ((com.tencent.mm.plugin.appbrand.backgroundrunning.v0) bv4.n0.c(com.tencent.mm.plugin.appbrand.backgroundrunning.v0.class))).da(mMBackgroundRunningOperationParcel);
        }
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void E1() {
        m2.j("MicroMsg.AppBrand.AppBrandVoIP1v1FloatBallHelper", "onEnterPage, runtime:%s", Integer.valueOf(this.f73693v.hashCode()));
        if (z1() != null) {
            f2(false);
        }
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void F1() {
        k6 k6Var = this.f73693v;
        m2.j("MicroMsg.AppBrand.AppBrandVoIP1v1FloatBallHelper", "onExitPage, runtime:%s", Integer.valueOf(k6Var.hashCode()));
        if (z1() != null) {
            f2(true);
            u7.makeText(k6Var.U(), R.string.a5n, 0).show();
        }
        zh1.x xVar = this.f87724h;
        if (xVar != null) {
            xVar.i(this.f87720d);
        }
        ot4.d.b(new i1(this), "");
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void O1() {
        m2.j("MicroMsg.AppBrand.AppBrandVoIP1v1FloatBallHelper", "onReceivedBallInfoRemovedEvent, runtime:%s", Integer.valueOf(this.f73693v.hashCode()));
        q2();
        A2();
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void P1() {
        m2.j("MicroMsg.AppBrand.AppBrandVoIP1v1FloatBallHelper", "onReceivedFinishWhenSwitchBallEvent, runtime:%s", Integer.valueOf(this.f73693v.hashCode()));
        this.f87776n.q(true);
    }

    @Override // com.tencent.mm.plugin.ball.service.m4
    public boolean p2(int i16) {
        m2.j("MicroMsg.AppBrand.AppBrandVoIP1v1FloatBallHelper", "onClose, runtime:%s", Integer.valueOf(this.f73693v.hashCode()));
        if (B1()) {
            if (B1() && !r4.G().i("has_shown_appbrand_voip_1v1_tip", false)) {
                m2.j("MicroMsg.AppBrand.AppBrandVoIP1v1FloatBallHelper", "onClose, should show voip tip", null);
                z2(this.f87776n.getActivity(), new d1(this, i16));
            } else {
                x2(i16);
            }
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.ball.service.m4
    public void r2() {
        m2.j("MicroMsg.AppBrand.AppBrandVoIP1v1FloatBallHelper", "onDestroy, runtime:%s", Integer.valueOf(this.f73693v.hashCode()));
        super.r2();
        com.tencent.mm.plugin.appbrand.backgroundrunning.v0 v0Var = this.f73694w;
        if (v0Var != null) {
            ((com.tencent.mm.plugin.appbrand.backgroundrunning.k) v0Var).fa(this.f73696y);
        }
    }

    public final int w2() {
        boolean z16;
        if (this.f73693v == null) {
            return 32;
        }
        ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).getClass();
        o2 o2Var = o2.INSTANCE;
        if (o2Var.f90570n == n2.InRoom) {
            com.tencent.mm.plugin.cloudvoip.cloudvoice.service.o oVar = o2Var.f90565g;
            z16 = oVar.f90531b == null ? true : oVar.f90541l;
        } else {
            z16 = false;
        }
        boolean z17 = !z16;
        m2.j("MicroMsg.AppBrand.AppBrandVoIP1v1FloatBallHelper", "getCurrentVOIPState, enableMic:%s", Boolean.valueOf(z17));
        return z17 ? 32 : 64;
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d, zh1.t
    public void x(int i16, String str) {
        m2.j("MicroMsg.AppBrand.AppBrandVoIP1v1FloatBallHelper", "onCreate, type:%s, key:%s", Integer.valueOf(i16), str);
        super.x(i16, str);
        U1(2);
        com.tencent.mm.plugin.appbrand.backgroundrunning.v0 v0Var = this.f73694w;
        if (v0Var != null) {
            ((com.tencent.mm.plugin.appbrand.backgroundrunning.k) v0Var).aa(this.f73696y);
        }
    }

    public final void x2(int i16) {
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        wh1.w wVar = this.f87776n;
        if (((g70.f) jVar).ya(wVar.getActivity())) {
            y2(i16);
        } else {
            t.a(wVar.getActivity(), 19, new f1(this, i16));
        }
    }

    public final void y2(int i16) {
        A1().f87677m = h2(i16);
        G0();
        com.tencent.mm.plugin.ball.ui.e0.b(this.f87776n, this.f87724h.E(), new g1(this));
    }

    public void z2(Context context, k1 k1Var) {
        r1 r1Var = new r1(context);
        r1Var.g(context.getString(R.string.a5l));
        r1Var.m(R.string.a5m);
        r1Var.l(new e1(this, k1Var));
        r1Var.o();
    }
}
