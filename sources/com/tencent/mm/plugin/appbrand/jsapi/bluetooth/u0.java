package com.tencent.mm.plugin.appbrand.jsapi.bluetooth;

import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.appbrand.x0;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.sdk.platformtools.m2;
import gl.d4;
import java.util.concurrent.Future;

/* loaded from: classes8.dex */
public final class u0 extends k {

    /* renamed from: d */
    public final /* synthetic */ w0 f75611d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(w0 w0Var, AppBrandRuntime appBrandRuntime) {
        super(appBrandRuntime);
        this.f75611d = w0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.bluetooth.k
    public void b(String deviceId, boolean z16) {
        com.tencent.mm.plugin.appbrand.floatball.i iVar;
        kotlin.jvm.internal.o.g(deviceId, "deviceId");
        m2.j(this.f75611d.f75620e, "onConnectStateChange, deviceId: " + deviceId + ", connected: " + z16, null);
        boolean zIsEmpty = this.f75611d.f75631s.isEmpty();
        if (!z16) {
            this.f75611d.f75631s.remove(deviceId);
            if (this.f75611d.f75631s.isEmpty()) {
                m2.j(this.f75611d.f75620e, "onConnectStateChange, all device disconnect", null);
                w0 w0Var = this.f75611d;
                if (w0Var.f75619d.U) {
                    m2.j(w0Var.f75620e, "onConnectStateChange, do real disable", null);
                    this.f75611d.b();
                    return;
                }
                Future future = w0Var.f75632t;
                if (future != null) {
                    future.cancel(false);
                }
                w0 w0Var2 = this.f75611d;
                rd5.u0 u0Var = rd5.t0.f344539d;
                t0 t0Var = new t0(this.f75611d);
                m0 m0Var = w0.f75616u;
                long j16 = AppBrandGlobalSystemConfig.b().V * 1000;
                rd5.t0 t0Var2 = (rd5.t0) u0Var;
                t0Var2.getClass();
                w0Var2.f75632t = t0Var2.t(t0Var, j16, null);
                return;
            }
            return;
        }
        this.f75611d.f75631s.add(deviceId);
        if (zIsEmpty && this.f75611d.f75629q) {
            m2.j(this.f75611d.f75620e, "onConnectStateChange, origin not connected and enable() called", null);
            w0 w0Var3 = this.f75611d;
            m2.j(w0Var3.f75620e, "doRealEnable", null);
            if (!w0Var3.f75629q) {
                m2.s(w0Var3.f75620e, "doRealEnable, must call enable() first", null);
                return;
            }
            boolean z17 = !((r11.a) w0Var3.f75619d.b(r11.a.class)).f341381f;
            m2.j(w0Var3.f75620e, "doRealEnable, isBanned: " + z17, null);
            if (z17) {
                return;
            }
            if (w0Var3.f75630r) {
                m2.j(w0Var3.f75620e, "doRealEnable, already enabled", null);
                return;
            }
            w0Var3.f75630r = true;
            String str = w0Var3.f75620e;
            m2.j(str, "requireHostKeepMeAlive", null);
            t8 t8VarG0 = w0Var3.f75619d.g0();
            if (t8VarG0 == null) {
                m2.s(str, "requireHostKeepMeAlive, service is null", null);
            } else {
                com.tencent.mm.plugin.appbrand.backgroundrunning.t.a(t8VarG0, 1, 32, false);
            }
            if (w0Var3.f75624i == null) {
                m2.j(w0Var3.f75620e, "registerAuthStateListenerIfNeed, create and add", null);
                r0 r0Var = new r0(w0Var3);
                g.f75565a.a(w0Var3.f75619d.f70470m, r0Var);
                w0Var3.f75624i = r0Var;
            }
            if (w0Var3.f75625m == null) {
                m2.j(w0Var3.f75620e, "registerLifeCycleListenerIfNeed, create and add", null);
                v0 v0Var = new v0(w0Var3);
                x0.a(w0Var3.f75619d.f70470m, v0Var);
                w0Var3.f75625m = v0Var;
            }
            if (w0Var3.f75626n == null) {
                m2.j(w0Var3.f75620e, "registerBackgroundRunningOpListenerIfNeed, create and add", null);
                s0 s0Var = new s0(w0Var3);
                m0 m0Var2 = w0.f75616u;
                com.tencent.mm.plugin.appbrand.backgroundrunning.v0 v0Var2 = (com.tencent.mm.plugin.appbrand.backgroundrunning.v0) ((oh5.n) w0.f75617v).getValue();
                if (v0Var2 != null) {
                    com.tencent.mm.plugin.appbrand.backgroundrunning.k kVar = (com.tencent.mm.plugin.appbrand.backgroundrunning.k) v0Var2;
                    synchronized (kVar.f72560e) {
                        kVar.f72560e.add(s0Var);
                    }
                }
                w0Var3.f75626n = s0Var;
            }
            if (w0Var3.f75627o == null) {
                m2.j(w0Var3.f75620e, "createFloatBallHelperIfNeed, create", null);
                AppBrandRuntime runtime = w0Var3.f75619d;
                kotlin.jvm.internal.o.g(runtime, "runtime");
                if (runtime instanceof k6) {
                    k6 k6Var = (k6) runtime;
                    iVar = new com.tencent.mm.plugin.appbrand.floatball.i(new com.tencent.mm.plugin.appbrand.floatball.n(k6Var.U(), k6Var), runtime);
                    iVar.x(33, ji1.n.a(k6Var.f70470m, k6Var.f70472o.f72851g));
                    AppBrandInitConfigWC appBrandInitConfigWCA0 = k6Var.a0();
                    m2.j(iVar.f73680w, "updateBallInfoWithInitConfig, initConfig: " + appBrandInitConfigWCA0, null);
                    if (appBrandInitConfigWCA0 != null) {
                        BallInfo ballInfo = iVar.f87720d;
                        ballInfo.f87645r = appBrandInitConfigWCA0.f72850f;
                        ballInfo.f87651x = appBrandInitConfigWCA0.f72849e;
                        int i16 = iVar.f73679v.f70472o.f72851g;
                        ballInfo.f87653z = i16 != 1 ? i16 != 2 ? null : iVar.f73679v.f70463d.getString(R.string.j8) : iVar.f73679v.f70463d.getString(R.string.j9);
                        iVar.f87720d.m("appId", iVar.f73679v.a0().f72848d);
                        AppBrandRuntime appBrandRuntime = iVar.f73679v;
                        if (appBrandRuntime instanceof k6) {
                            iVar.f87720d.m(d4.COL_USERNAME, ((k6) appBrandRuntime).a0().f28810x);
                        }
                        iVar.f87720d.l("versionType", iVar.f73679v.a0().f72851g);
                        com.tencent.mm.plugin.appbrand.floatball.u.g(iVar, appBrandInitConfigWCA0);
                        ballInfo.M.f87673f = 20;
                        iVar.G0();
                    }
                    runtime.e1(new com.tencent.mm.plugin.appbrand.floatball.e(runtime, iVar));
                } else {
                    m2.s("MicroMsg.AppBrand.AppBrandBluetoothFloatBallHelper", "create, runtime is not AppBrandRuntimeWC", null);
                    iVar = null;
                }
                w0Var3.f75627o = iVar;
            }
            w0Var3.a();
            AppBrandRuntime appBrandRuntime2 = w0Var3.f75619d;
            if ((appBrandRuntime2 instanceof k6) && ((k6) appBrandRuntime2).w1()) {
                r11.h hVar = ((k6) w0Var3.f75619d).M;
                hVar.getClass();
                hVar.f341413a.t(r11.u.ON_START_BACKGROUND_BLUETOOTH, null);
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.bluetooth.d
    public void onBluetoothStateChange(boolean z16) {
        w0 w0Var = this.f75611d;
        m2.j(w0Var.f75620e, "onBluetoothStateChange, isOn: " + z16, null);
        if (z16) {
            return;
        }
        m2.j(w0Var.f75620e, "onBluetoothStateChange, do disable", null);
        s.s4(w0Var, false, 1, null);
    }
}
