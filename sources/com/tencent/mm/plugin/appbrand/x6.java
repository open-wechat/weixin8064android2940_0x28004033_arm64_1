package com.tencent.mm.plugin.appbrand;

import com.tencent.mm.plugin.appbrand.ui.AppBrandAuthorizeUI;
import java.util.Iterator;

/* loaded from: classes8.dex */
public class x6 implements com.tencent.mm.plugin.appbrand.ipc.i0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k6 f86878a;

    public x6(k6 k6Var) {
        this.f86878a = k6Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.i0
    public void a(Object obj) {
        if (obj instanceof AppBrandAuthorizeUI.AuthStateChangedByUserEvent) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "onCustomDataNotify, appId[%s], AuthStateChangedByUserEvent", this.f86878a.f70470m);
            kb1.t.f288088d.f(this.f86878a.f70470m);
            k6 k6Var = this.f86878a;
            AppBrandAuthorizeUI.AuthStateChangedByUserEvent authStateChangedByUserEvent = (AppBrandAuthorizeUI.AuthStateChangedByUserEvent) obj;
            com.tencent.mm.plugin.appbrand.ipc.i0 i0Var = com.tencent.mm.plugin.appbrand.backgroundrunning.t.f72575a;
            if (k6Var != null) {
                com.tencent.mm.plugin.appbrand.jsapi.lbs.f1 f1Var = (com.tencent.mm.plugin.appbrand.jsapi.lbs.f1) k6Var.Y(com.tencent.mm.plugin.appbrand.jsapi.lbs.f1.class);
                if (f1Var instanceof com.tencent.mm.plugin.appbrand.jsapi.lbs.g1) {
                    com.tencent.mm.plugin.appbrand.jsapi.lbs.g1 g1Var = (com.tencent.mm.plugin.appbrand.jsapi.lbs.g1) f1Var;
                    boolean z16 = authStateChangedByUserEvent.f84102d;
                    boolean z17 = authStateChangedByUserEvent.f84103e;
                    boolean z18 = false;
                    boolean z19 = (g1Var.f76632q || z16) ? false : true;
                    if (g1Var.f76632q && (!z17 || !z16)) {
                        z18 = true;
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandBackgroundRunningMonitor", "handleUserAuthChanged, should stop location foreground:%s, should stop location background:%s", Boolean.valueOf(z19), Boolean.valueOf(z18));
                    if (z19 || z18) {
                        g1Var.f76630o = true;
                        g1Var.k(2);
                        g1Var.r(k6Var);
                    }
                    if (z18) {
                        com.tencent.mm.plugin.appbrand.backgroundrunning.t.b(k6Var);
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandBackgroundRunningMonitor", "handleUserAuthChanged, invalid location state manager", null);
                }
            }
            com.tencent.mm.plugin.appbrand.jsapi.bluetooth.g gVar = com.tencent.mm.plugin.appbrand.jsapi.bluetooth.g.f75565a;
            String str = this.f86878a.f70470m;
            boolean z26 = authStateChangedByUserEvent.f84104f;
            com.tencent.mm.plugin.appbrand.jsapi.bluetooth.f fVar = (z26 || authStateChangedByUserEvent.f84105g) ? (!z26 || authStateChangedByUserEvent.f84105g) ? (z26 && authStateChangedByUserEvent.f84105g) ? com.tencent.mm.plugin.appbrand.jsapi.bluetooth.f.f75561f : null : com.tencent.mm.plugin.appbrand.jsapi.bluetooth.f.f75560e : com.tencent.mm.plugin.appbrand.jsapi.bluetooth.f.f75559d;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.BluetoothAuthorizeStateQuickAccess", "onAuthorizeStateChange, appId: " + str + ", newState: " + fVar, null);
            if (str == null || fVar == null) {
                return;
            }
            zc1.a0 a0Var = com.tencent.mm.plugin.appbrand.jsapi.bluetooth.g.f75566b;
            a0Var.getClass();
            Iterator it = a0Var.c(str).iterator();
            while (it.hasNext()) {
                ((com.tencent.mm.plugin.appbrand.jsapi.bluetooth.o) it.next()).a(fVar);
            }
        }
    }
}
