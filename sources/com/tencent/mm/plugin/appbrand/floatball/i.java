package com.tencent.mm.plugin.appbrand.floatball;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.ball.service.m4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class i extends m4 {

    /* renamed from: v, reason: collision with root package name */
    public final AppBrandRuntime f73679v;

    /* renamed from: w, reason: collision with root package name */
    public final String f73680w;

    /* renamed from: x, reason: collision with root package name */
    public volatile com.tencent.mm.plugin.appbrand.jsapi.bluetooth.r f73681x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(wh1.w pageAdapter, AppBrandRuntime runtime) {
        super(pageAdapter);
        kotlin.jvm.internal.o.g(pageAdapter, "pageAdapter");
        kotlin.jvm.internal.o.g(runtime, "runtime");
        this.f73679v = runtime;
        this.f73680w = "MicroMsg.AppBrand.AppBrandBluetoothFloatBallHelper#" + com.tencent.mm.plugin.appbrand.jsapi.bluetooth.i.f75570b.d(runtime);
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void E1() {
        m2.j(this.f73680w, "onEnterPage", null);
        if (z1() != null) {
            f2(false);
        }
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void F1() {
        m2.j(this.f73680w, "onExitPage", null);
        if (z1() != null) {
            f2(true);
        }
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void O1() {
        m2.j(this.f73680w, "onReceivedBallInfoRemovedEvent", null);
        q2();
        com.tencent.mm.plugin.appbrand.jsapi.bluetooth.s sVarC = com.tencent.mm.plugin.appbrand.jsapi.bluetooth.i.f75570b.c(this.f73679v);
        if (sVarC != null) {
            com.tencent.mm.plugin.appbrand.jsapi.bluetooth.s.s4(sVarC, false, 1, null);
        }
        com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.k0 k0Var = com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.k0.f73475a;
        com.tencent.mm.plugin.appbrand.device_discovery.bluetooth.k0.f73476b.d(this.f73679v.f70470m, this.f73679v.f70472o.f72851g, com.tencent.mm.app.z.f51272c);
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void P1() {
        m2.j(this.f73680w, "onReceivedFinishWhenSwitchBallEvent", null);
        this.f87776n.q(true);
    }

    @Override // com.tencent.mm.plugin.ball.service.m4
    public boolean p2(int i16) {
        m2.j(this.f73680w, "onClose, way: " + i16, null);
        if (!B1()) {
            return false;
        }
        Context context = this.f73679v.f70463d;
        kotlin.jvm.internal.o.f(context, "getAppContext(...)");
        if (((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ya(context)) {
            w2(i16);
            return true;
        }
        t.a(context, 33, new f(this, i16));
        return true;
    }

    @Override // com.tencent.mm.plugin.ball.service.m4
    public void r2() {
        com.tencent.mm.plugin.appbrand.jsapi.bluetooth.s sVarC;
        m2.j(this.f73680w, "onDestroy", null);
        super.r2();
        com.tencent.mm.plugin.appbrand.jsapi.bluetooth.r rVar = this.f73681x;
        if (rVar == null || (sVarC = com.tencent.mm.plugin.appbrand.jsapi.bluetooth.i.f75570b.c(this.f73679v)) == null) {
            return;
        }
        sVarC.e4(rVar);
    }

    public final void w2(int i16) {
        A1().f87677m = h2(i16);
        G0();
        com.tencent.mm.plugin.ball.ui.e0.b(this.f87776n, this.f87724h.E(), new g(this));
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d, zh1.t
    public void x(int i16, String str) {
        m2.j(this.f73680w, "onCreate, floatBallType: " + str + ", floatBallKey: " + str, null);
        super.x(i16, str);
        U1(2);
        com.tencent.mm.plugin.appbrand.jsapi.bluetooth.s sVarA = com.tencent.mm.plugin.appbrand.jsapi.bluetooth.i.f75570b.a(this.f73679v);
        com.tencent.mm.plugin.appbrand.jsapi.bluetooth.r hVar = this.f73681x;
        if (hVar == null) {
            m2.j(this.f73680w, "requireBackgroundSupportStateListener, create", null);
            hVar = new h(this);
            this.f73681x = hVar;
        }
        sVarA.p3(hVar);
    }
}
