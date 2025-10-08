package com.tencent.mm.plugin.appbrand.jsapi.bluetooth;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.appbrand.x0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Future;

/* loaded from: classes8.dex */
public final class w0 implements s {

    /* renamed from: u, reason: collision with root package name */
    public static final m0 f75616u = new m0(null);

    /* renamed from: v, reason: collision with root package name */
    public static final oh5.g f75617v = oh5.h.a(l0.f75581d);

    /* renamed from: w, reason: collision with root package name */
    public static final String f75618w = "WCBluetoothBackgroundSupportClientFactory";

    /* renamed from: d, reason: collision with root package name */
    public final AppBrandRuntime f75619d;

    /* renamed from: e, reason: collision with root package name */
    public final String f75620e;

    /* renamed from: f, reason: collision with root package name */
    public final String f75621f;

    /* renamed from: g, reason: collision with root package name */
    public volatile k f75622g;

    /* renamed from: h, reason: collision with root package name */
    public volatile r11.f f75623h;

    /* renamed from: i, reason: collision with root package name */
    public volatile o f75624i;

    /* renamed from: m, reason: collision with root package name */
    public volatile com.tencent.mm.plugin.appbrand.v0 f75625m;

    /* renamed from: n, reason: collision with root package name */
    public volatile com.tencent.mm.plugin.appbrand.backgroundrunning.t0 f75626n;

    /* renamed from: o, reason: collision with root package name */
    public volatile com.tencent.mm.plugin.appbrand.floatball.i f75627o;

    /* renamed from: p, reason: collision with root package name */
    public final List f75628p;

    /* renamed from: q, reason: collision with root package name */
    public volatile boolean f75629q;

    /* renamed from: r, reason: collision with root package name */
    public volatile boolean f75630r;

    /* renamed from: s, reason: collision with root package name */
    public final Set f75631s;

    /* renamed from: t, reason: collision with root package name */
    public volatile Future f75632t;

    public w0(AppBrandRuntime runtime) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        this.f75619d = runtime;
        StringBuilder sb6 = new StringBuilder("MicroMsg.AppBrand.WCBluetoothBackgroundSupports#");
        h hVar = i.f75570b;
        sb6.append(hVar.d(runtime));
        this.f75620e = sb6.toString();
        this.f75621f = "WCBluetoothBackgroundSupportClient#" + hVar.d(runtime);
        this.f75628p = new CopyOnWriteArrayList();
        this.f75631s = Collections.newSetFromMap(new ConcurrentHashMap());
    }

    public static final com.tencent.mm.plugin.appbrand.floatball.i c(AppBrandRuntime runtime) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        s sVarC = i.f75570b.c(runtime);
        w0 w0Var = sVarC instanceof w0 ? (w0) sVarC : null;
        if (w0Var != null) {
            return w0Var.f75627o;
        }
        return null;
    }

    public final void a() {
        boolean z16 = this.f75630r;
        m2.j(this.f75620e, "dispatchStateChange, isEnabled: " + z16, null);
        Iterator it = this.f75628p.iterator();
        while (it.hasNext()) {
            com.tencent.mm.plugin.appbrand.floatball.i iVar = ((com.tencent.mm.plugin.appbrand.floatball.h) ((r) it.next())).f73673b;
            m2.j(iVar.f73680w, "onStateChange, isEnabled: " + z16, null);
            String str = iVar.f73680w;
            m2.j(str, "onBackgroundSupportStateChange, isEnabled: " + z16, null);
            if (!z16) {
                iVar.a0();
            } else if (!iVar.B1()) {
                m2.j(str, "onBackgroundSupportStateChange, add ball", null);
                iVar.c2(true);
                iVar.Z1(true ^ i.f75570b.e(iVar.f73679v));
                wt.k0 k0Var = (wt.k0) bv4.n0.c(wt.k0.class);
                int i16 = iVar.f87720d.H;
                ((vt.p0) k0Var).getClass();
                Boolean bool = ji1.w.f280213a;
                iVar.d2(i16 | 4096);
                iVar.c1();
            }
        }
    }

    public final void b() {
        m2.j(this.f75620e, "doRealDisable", null);
        if (!this.f75630r) {
            m2.j(this.f75620e, "doRealDisable, already disabled", null);
            return;
        }
        this.f75630r = false;
        String str = this.f75620e;
        m2.j(str, "releaseHostKeepMeAlive", null);
        t8 t8VarG0 = this.f75619d.g0();
        if (t8VarG0 == null) {
            m2.s(str, "releaseHostKeepMeAlive, service is null", null);
        } else {
            com.tencent.mm.plugin.appbrand.backgroundrunning.t.a(t8VarG0, 2, 32, false);
        }
        r11.h hVar = this.f75619d.M;
        hVar.getClass();
        hVar.f341413a.t(r11.u.ON_STOP_BACKGROUND_BLUETOOTH, null);
        a();
        com.tencent.mm.plugin.appbrand.floatball.i iVar = this.f75627o;
        if (iVar != null) {
            m2.j(this.f75620e, "destroyFloatBallHelperIfNeed, destroy", null);
            iVar.r2();
            this.f75627o = null;
        }
        com.tencent.mm.plugin.appbrand.backgroundrunning.t0 t0Var = this.f75626n;
        if (t0Var != null) {
            m2.j(this.f75620e, "unregisterBackgroundRunningOpListenerIfNeed, remove", null);
            com.tencent.mm.plugin.appbrand.backgroundrunning.v0 v0Var = (com.tencent.mm.plugin.appbrand.backgroundrunning.v0) ((oh5.n) f75617v).getValue();
            if (v0Var != null) {
                com.tencent.mm.plugin.appbrand.backgroundrunning.k kVar = (com.tencent.mm.plugin.appbrand.backgroundrunning.k) v0Var;
                synchronized (kVar.f72560e) {
                    kVar.f72560e.remove(t0Var);
                }
            }
            this.f75626n = null;
        }
        com.tencent.mm.plugin.appbrand.v0 v0Var2 = this.f75625m;
        if (v0Var2 != null) {
            m2.j(this.f75620e, "unregisterLifeCycleListenerIfNeed, remove", null);
            x0.e(this.f75619d.f70470m, v0Var2);
            this.f75625m = null;
        }
        o oVar = this.f75624i;
        if (oVar != null) {
            m2.j(this.f75620e, "unregisterAuthStateListenerIfNeed, remove", null);
            g.f75565a.b(this.f75619d.f70470m, oVar);
            this.f75624i = null;
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.bluetooth.s
    public void c7(boolean z16) {
        m2.j(this.f75620e, "disable, closeConnection: " + z16, null);
        if (!this.f75629q) {
            m2.j(this.f75620e, "disable, not enabled", null);
            return;
        }
        this.f75629q = false;
        d(false);
        if (z16) {
            Set<String> connectedDevices = this.f75631s;
            kotlin.jvm.internal.o.f(connectedDevices, "connectedDevices");
            String str = this.f75619d.f70470m;
            m2.j(this.f75620e, "closeAllConnection, appId: " + str, null);
            e eVarB = b.b(str);
            if (eVarB == null) {
                m2.s(this.f75620e, "closeAllConnection, bleWorker is null", null);
            } else {
                for (String str2 : connectedDevices) {
                    eVarB.h(str2, new i41.a(), new n0(this, str2));
                }
            }
        }
        r11.f fVar = this.f75623h;
        if (fVar != null) {
            m2.j(this.f75620e, "unregisterAppRunningStateChangeListenerIfNeed, disable", null);
            r11.h hVar = this.f75619d.M;
            if (hVar != null) {
                hVar.c(fVar);
            }
            this.f75623h = null;
        }
        k kVar = this.f75622g;
        if (kVar != null) {
            m2.j(this.f75620e, "unregisterBluetoothStateChangeListenerIfNeed, disable", null);
            this.f75631s.clear();
            m2.j(kVar.f75577b, "disable", null);
            if (kVar.f75578c) {
                kVar.f75578c = false;
                e eVarB2 = b.b(kVar.f75576a.f70470m);
                if (eVarB2 == null) {
                    m2.j(kVar.f75577b, "disable, bleWorker is null", null);
                } else {
                    ((CopyOnWriteArrayList) eVarB2.f75556h).remove(kVar);
                    ((CopyOnWriteArrayList) eVarB2.f75555g).remove(kVar);
                }
            } else {
                m2.j(kVar.f75577b, "disable, already disabled", null);
            }
            this.f75622g = null;
        }
        b();
    }

    public final void d(boolean z16) {
        String str = this.f75619d.f70470m;
        if (str == null) {
            m2.s("MicroMsg.AppBrand.WCBluetoothBackgroundSupports", "record, appId is null", null);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.setClassLoader(WCBluetoothBackgroundApp.class.getClassLoader());
        bundle.putBoolean("enable", z16);
        bundle.putParcelable("app", new WCBluetoothBackgroundApp(str, this.f75619d.f70472o.f72851g));
        df0.a.c(bundle, p0.f75588d, null, 4, null);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.bluetooth.s
    public void e4(r listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        m2.j(this.f75620e, "removeListener, listener: " + ((com.tencent.mm.plugin.appbrand.floatball.h) listener).f73672a, null);
        ((CopyOnWriteArrayList) this.f75628p).remove(listener);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.bluetooth.s
    public boolean k3() {
        return this.f75630r;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.bluetooth.s
    public String m3() {
        return this.f75621f;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.bluetooth.s
    public void o() throws j {
        m2.j(this.f75620e, "enable", null);
        if (this.f75629q) {
            m2.j(this.f75620e, "enable, already enabled", null);
            Future future = this.f75632t;
            if (future != null) {
                future.cancel(false);
                return;
            }
            return;
        }
        if (i.f75570b.e(this.f75619d)) {
            if (!((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ya(this.f75619d.f70463d)) {
                m2.j(this.f75620e, "enable, in background, float window permission is not allowed", null);
                throw new j(f51.f.f225948c, null, 2, null);
            }
        }
        this.f75629q = true;
        d(true);
        if (this.f75622g == null) {
            m2.j(this.f75620e, "registerBluetoothStateChangeListenerIfNeed, create and enable", null);
            u0 u0Var = new u0(this, this.f75619d);
            m2.j(u0Var.f75577b, "enable", null);
            if (u0Var.f75578c) {
                m2.j(u0Var.f75577b, "enable, already enabled", null);
            } else {
                u0Var.f75578c = true;
                e eVarB = b.b(u0Var.f75576a.f70470m);
                if (eVarB == null) {
                    m2.j(u0Var.f75577b, "enable, bleWorker is null", null);
                } else {
                    ((CopyOnWriteArrayList) eVarB.f75555g).add(u0Var);
                    g41.c cVarI = eVarB.i();
                    List listA = cVarI != null ? cVarI.f236002a.a() : null;
                    if (listA != null) {
                        Iterator it = listA.iterator();
                        while (it.hasNext()) {
                            String str = ((k41.f) it.next()).f286134b;
                            if (str == null) {
                                m2.s(u0Var.f75577b, "enable, deviceId is null", null);
                            } else {
                                u0Var.b(str, true);
                            }
                        }
                    }
                    ((CopyOnWriteArrayList) eVarB.f75556h).add(u0Var);
                }
            }
            this.f75622g = u0Var;
        }
        if (this.f75623h == null) {
            m2.j(this.f75620e, "registerAppRunningStateChangeListenerIfNeed, create and enable", null);
            q0 q0Var = new q0(this);
            r11.h hVar = this.f75619d.M;
            if (hVar != null) {
                hVar.a(q0Var);
            }
            this.f75623h = q0Var;
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.bluetooth.s
    public void o2() throws j {
        m2.j(this.f75620e, "checkCanIEnable", null);
        if (this.f75629q) {
            return;
        }
        String str = this.f75619d.f70470m;
        if (str == null) {
            m2.s("MicroMsg.AppBrand.WCBluetoothBackgroundSupports", "isReachMaxCount, appId is null", null);
        } else {
            Bundle bundle = new Bundle();
            bundle.setClassLoader(WCBluetoothBackgroundApp.class.getClassLoader());
            bundle.putParcelable("app", new WCBluetoothBackgroundApp(str, this.f75619d.f70472o.f72851g));
            bundle.putInt("maxCount", AppBrandGlobalSystemConfig.b().W);
            IPCBoolean iPCBoolean = (IPCBoolean) df0.a.d(bundle, o0.f75587a);
            z = iPCBoolean != null ? iPCBoolean.f64400d : false;
            m2.j("MicroMsg.AppBrand.WCBluetoothBackgroundSupports", "isReachMaxCount, canIEnableBackgroundSupport: " + z, null);
            z ^= true;
        }
        if (z) {
            m2.j(this.f75620e, "checkCanIEnable, reach max count", null);
            throw new j(f51.c.Q, null, 2, null);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.bluetooth.s
    public void p3(r listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        m2.j(this.f75620e, "addListener, listener: " + ((com.tencent.mm.plugin.appbrand.floatball.h) listener).f73672a, null);
        ((CopyOnWriteArrayList) this.f75628p).add(listener);
    }
}
