package com.tencent.mm.plugin.appbrand.backgroundrunning;

import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.sdk.platformtools.m2;
import i61.m1;

/* loaded from: classes8.dex */
public class p implements t0 {
    @Override // com.tencent.mm.plugin.appbrand.backgroundrunning.t0
    public void a(MMBackgroundRunningOperationParcel mMBackgroundRunningOperationParcel) {
        m2.j("MicroMsg.AppBrandBackgroundRunningMonitor", "onBackgroundRunningOperationReceived, operation:%s", mMBackgroundRunningOperationParcel);
        k6 k6VarB = com.tencent.mm.plugin.appbrand.l.b(mMBackgroundRunningOperationParcel.f72528d);
        if (k6VarB == null) {
            m2.s("MicroMsg.AppBrandBackgroundRunningMonitor", "onBackgroundRunningOperationReceived, runtime is null", null);
            return;
        }
        if (mMBackgroundRunningOperationParcel.f72530f == 2) {
            if (w.b(mMBackgroundRunningOperationParcel.f72529e, 2)) {
                com.tencent.mm.plugin.appbrand.jsapi.lbs.f1 f1Var = (com.tencent.mm.plugin.appbrand.jsapi.lbs.f1) k6VarB.Y(com.tencent.mm.plugin.appbrand.jsapi.lbs.f1.class);
                if (f1Var instanceof com.tencent.mm.plugin.appbrand.jsapi.lbs.g1) {
                    com.tencent.mm.plugin.appbrand.jsapi.lbs.g1 g1Var = (com.tencent.mm.plugin.appbrand.jsapi.lbs.g1) f1Var;
                    if (g1Var.f76632q) {
                        g1Var.f76630o = true;
                        g1Var.k(2);
                        g1Var.r(k6VarB);
                        t.b(k6VarB);
                    } else {
                        m2.s("MicroMsg.AppBrandBackgroundRunningMonitor", "disableBackgroundLocationIfNeed, location state manager not in background mode", null);
                    }
                } else {
                    m2.s("MicroMsg.AppBrandBackgroundRunningMonitor", "disableBackgroundLocationIfNeed, invalid location state manager", null);
                }
            }
            if (w.b(mMBackgroundRunningOperationParcel.f72529e, 4)) {
                l81.i iVar = (l81.i) k6VarB.Y(l81.i.class);
                if (iVar == null || !iVar.a()) {
                    m2.s("MicroMsg.AppBrandBackgroundRunningMonitor", "disableBackgroundVOIPIfNeed, voip state manager not running", null);
                } else {
                    synchronized (iVar) {
                        if (iVar.f296581f != null) {
                            m2.j(iVar.f296579d, "stopVOIP, LivePusher:%s", iVar.f296581f.h());
                            iVar.f296581f.n();
                        }
                        for (af.w wVar : iVar.f296582g) {
                            if (wVar != null) {
                                m2.j(iVar.f296579d, "stopVOIP, LivePlayer:%s", wVar.h());
                                wVar.n();
                            }
                        }
                    }
                    m2.j("MicroMsg.AppBrandBackgroundRunningMonitor", "sendRemoveVOIPUsageOperation, runtime:%s", k6VarB.f70470m);
                    if (bv4.n0.c(v0.class) != null) {
                        AppBrandBackgroundRunningOperationParcel appBrandBackgroundRunningOperationParcel = new AppBrandBackgroundRunningOperationParcel();
                        appBrandBackgroundRunningOperationParcel.f72515d = k6VarB.f70470m;
                        appBrandBackgroundRunningOperationParcel.f72516e = k6VarB.f70472o.f72851g;
                        appBrandBackgroundRunningOperationParcel.f72517f = 4;
                        appBrandBackgroundRunningOperationParcel.f72518g = 2;
                        appBrandBackgroundRunningOperationParcel.f72524p = k6VarB.a0().X;
                        if (k6VarB.U() != null) {
                            appBrandBackgroundRunningOperationParcel.f72519h = k6VarB.U().getClass().getName();
                        }
                        ((k) ((v0) bv4.n0.c(v0.class))).ga(appBrandBackgroundRunningOperationParcel);
                    }
                    r11.h hVar = k6VarB.M;
                    hVar.getClass();
                    hVar.f341413a.t(r11.u.ON_STOP_BACKGROUND_LIVE_VOIP, null);
                }
            }
            if (w.b(mMBackgroundRunningOperationParcel.f72529e, 8) || w.b(mMBackgroundRunningOperationParcel.f72529e, 64)) {
                h81.f fVar = (h81.f) k6VarB.Y(h81.f.class);
                if (fVar == null) {
                    m2.s("MicroMsg.AppBrandBackgroundRunningMonitor", "disableBackgroundAudioPlayIfNeed, audioOfVideoBackgroundPlayManager not running", null);
                } else if (fVar.f259787m) {
                    m2.j("MicroMsg.AppBrandBackgroundRunningMonitor", "disableBackgroundAudioPlayIfNeed, audioOfVideoBackgroundPlayManager isBackgroundAudioPlayPaused", null);
                } else {
                    fVar.y();
                    m2.j("MicroMsg.AppBrandBackgroundRunningMonitor", "sendRemoveAudioOfVideoBackgroundPlayUsageOperation, runtime:%s", k6VarB.f70470m);
                    if (bv4.n0.c(v0.class) != null) {
                        AppBrandBackgroundRunningOperationParcel appBrandBackgroundRunningOperationParcel2 = new AppBrandBackgroundRunningOperationParcel();
                        appBrandBackgroundRunningOperationParcel2.f72515d = k6VarB.f70470m;
                        appBrandBackgroundRunningOperationParcel2.f72516e = k6VarB.f70472o.f72851g;
                        appBrandBackgroundRunningOperationParcel2.f72517f = 72;
                        appBrandBackgroundRunningOperationParcel2.f72518g = 2;
                        appBrandBackgroundRunningOperationParcel2.f72524p = k6VarB.a0().X;
                        if (k6VarB.U() != null) {
                            appBrandBackgroundRunningOperationParcel2.f72519h = k6VarB.U().getClass().getName();
                        }
                        ((k) ((v0) bv4.n0.c(v0.class))).ga(appBrandBackgroundRunningOperationParcel2);
                    }
                    r11.h hVar2 = k6VarB.M;
                    hVar2.getClass();
                    hVar2.f341413a.t(r11.u.ON_STOP_AUDIO_BACKGROUND_PLAY, null);
                }
            }
            if (w.b(mMBackgroundRunningOperationParcel.f72529e, 16)) {
                if (((i1) k6VarB.Y(i1.class)) == null) {
                    m2.s("MicroMsg.AppBrandBackgroundRunningMonitor", "disableBackgroundVoIP1v1IfNeed, voip 1v1 state manager not running", null);
                    return;
                }
                m1.b();
                m2.j("MicroMsg.VoIPStateManager", "stopWaitVoipChat", null);
                ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).da(false);
                m2.j("MicroMsg.AppBrandBackgroundRunningMonitor", "sendRemoveVoIP1v1UsageOperation, runtime:%s", k6VarB.f70470m);
                if (bv4.n0.c(v0.class) != null) {
                    AppBrandBackgroundRunningOperationParcel appBrandBackgroundRunningOperationParcel3 = new AppBrandBackgroundRunningOperationParcel();
                    appBrandBackgroundRunningOperationParcel3.f72515d = k6VarB.f70470m;
                    appBrandBackgroundRunningOperationParcel3.f72516e = k6VarB.f70472o.f72851g;
                    appBrandBackgroundRunningOperationParcel3.f72517f = 16;
                    appBrandBackgroundRunningOperationParcel3.f72518g = 2;
                    appBrandBackgroundRunningOperationParcel3.f72524p = k6VarB.a0().X;
                    if (k6VarB.U() != null) {
                        appBrandBackgroundRunningOperationParcel3.f72519h = k6VarB.U().getClass().getName();
                    }
                    ((k) ((v0) bv4.n0.c(v0.class))).ga(appBrandBackgroundRunningOperationParcel3);
                }
                r11.h hVar3 = k6VarB.M;
                hVar3.getClass();
                hVar3.f341413a.t(r11.u.ON_STOP_BACKGROUND_VOIP_1v1, null);
            }
        }
    }
}
