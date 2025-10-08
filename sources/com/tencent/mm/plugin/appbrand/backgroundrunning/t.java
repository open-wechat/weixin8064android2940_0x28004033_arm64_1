package com.tencent.mm.plugin.appbrand.backgroundrunning;

import com.tencent.luggage.sdk.config.AppBrandInitConfigLU;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.jsapi.EventLocationBackgroundStateChanged;
import com.tencent.mm.plugin.appbrand.jsapi.xwebplugin.live.AppBrandBackgroundRunningOperationEvent;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes8.dex */
public abstract class t {

    /* renamed from: a, reason: collision with root package name */
    public static com.tencent.mm.plugin.appbrand.ipc.i0 f72575a;

    /* renamed from: b, reason: collision with root package name */
    public static t0 f72576b;

    /* renamed from: c, reason: collision with root package name */
    public static final IListener f72577c;

    /* renamed from: d, reason: collision with root package name */
    public static final Set f72578d;

    static {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        f72577c = new IListener<AppBrandBackgroundRunningOperationEvent>(b0Var) { // from class: com.tencent.mm.plugin.appbrand.backgroundrunning.AppBrandBackgroundRunningMonitor$1
            {
                this.__eventId = 15624729;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                l81.a aVar;
                k6 k6VarB;
                com.tencent.mm.plugin.appbrand.service.c0 c0Var;
                boolean z16;
                AppBrandBackgroundRunningOperationEvent appBrandBackgroundRunningOperationEvent = (AppBrandBackgroundRunningOperationEvent) iEvent;
                if (appBrandBackgroundRunningOperationEvent != null && (aVar = appBrandBackgroundRunningOperationEvent.f79004g) != null && (k6VarB = com.tencent.mm.plugin.appbrand.l.b(aVar.f296564a)) != null && (c0Var = (com.tencent.mm.plugin.appbrand.service.c0) k6VarB.f70473p) != null) {
                    l81.a aVar2 = appBrandBackgroundRunningOperationEvent.f79004g;
                    int i16 = aVar2.f296566c;
                    int i17 = aVar2.f296565b;
                    com.tencent.mm.plugin.appbrand.ipc.i0 i0Var = t.f72575a;
                    m2.j("MicroMsg.AppBrandBackgroundRunningMonitor", "interceptBackgroundRunningOperationEvent4NotificationLogic, operation: %d, usage: %d", Integer.valueOf(i16), Integer.valueOf(i17));
                    if ((i17 == 8 || i17 == 64) && i16 == 2) {
                        h81.f fVar = (h81.f) k6VarB.Y(h81.f.class);
                        if (fVar != null) {
                            if (fVar.f259787m) {
                                m2.j("MicroMsg.AppBrandBackgroundRunningMonitor", "interceptBackgroundRunningOperationEvent4NotificationLogic, audioOfVideoBackgroundPlayManager isBackgroundAudioPlayPaused", null);
                                z16 = true;
                            }
                            l81.a aVar3 = appBrandBackgroundRunningOperationEvent.f79004g;
                            t.a(c0Var, aVar3.f296566c, aVar3.f296565b, z16);
                        } else {
                            m2.s("MicroMsg.AppBrandBackgroundRunningMonitor", "interceptBackgroundRunningOperationEvent4NotificationLogic, audioOfVideoBackgroundPlayManager is null", null);
                        }
                        z16 = false;
                        l81.a aVar32 = appBrandBackgroundRunningOperationEvent.f79004g;
                        t.a(c0Var, aVar32.f296566c, aVar32.f296565b, z16);
                    } else {
                        z16 = false;
                        l81.a aVar322 = appBrandBackgroundRunningOperationEvent.f79004g;
                        t.a(c0Var, aVar322.f296566c, aVar322.f296565b, z16);
                    }
                }
                return false;
            }
        };
        f72578d = new HashSet();
    }

    public static void a(t8 t8Var, int i16, int i17, boolean z16) {
        if (bv4.n0.c(v0.class) != null) {
            AppBrandBackgroundRunningOperationParcel appBrandBackgroundRunningOperationParcel = new AppBrandBackgroundRunningOperationParcel();
            appBrandBackgroundRunningOperationParcel.f72515d = t8Var.getAppId();
            appBrandBackgroundRunningOperationParcel.f72516e = t8Var.getRuntime().f70472o.f72851g;
            appBrandBackgroundRunningOperationParcel.f72517f = i17;
            appBrandBackgroundRunningOperationParcel.f72518g = i16;
            appBrandBackgroundRunningOperationParcel.f72519h = t8Var.getContext().getClass().getName();
            appBrandBackgroundRunningOperationParcel.f72523o = com.tencent.mm.app.z.f51272c;
            appBrandBackgroundRunningOperationParcel.f72526r = z16;
            appBrandBackgroundRunningOperationParcel.f72524p = ((AppBrandInitConfigLU) t8Var.getRuntime().a0()).X;
            if (i17 == 8 || i17 == 64) {
                appBrandBackgroundRunningOperationParcel.f72525q = AppBrandAudioOfVideoBackgroundPlayNotificationLogic.class.getName();
            }
            if ((t8Var instanceof com.tencent.mm.plugin.appbrand.service.c0) && t8Var.getRuntime() != null && t8Var.getRuntime().a0() != null) {
                AppBrandInitConfigWC appBrandInitConfigWC = (AppBrandInitConfigWC) t8Var.getRuntime().a0();
                appBrandBackgroundRunningOperationParcel.f72520i = appBrandInitConfigWC.f72849e;
                appBrandBackgroundRunningOperationParcel.f72521m = appBrandInitConfigWC.f72850f;
                appBrandBackgroundRunningOperationParcel.f72522n = appBrandInitConfigWC.f28810x;
            }
            ((k) ((v0) bv4.n0.c(v0.class))).ga(appBrandBackgroundRunningOperationParcel);
        }
    }

    public static void b(k6 k6Var) {
        m2.j("MicroMsg.AppBrandBackgroundRunningMonitor", "sendRemoveLocationUsageOperation, runtime:%s", k6Var.f70470m);
        if (bv4.n0.c(v0.class) != null) {
            AppBrandBackgroundRunningOperationParcel appBrandBackgroundRunningOperationParcel = new AppBrandBackgroundRunningOperationParcel();
            appBrandBackgroundRunningOperationParcel.f72515d = k6Var.f70470m;
            appBrandBackgroundRunningOperationParcel.f72516e = k6Var.f70472o.f72851g;
            appBrandBackgroundRunningOperationParcel.f72517f = 2;
            appBrandBackgroundRunningOperationParcel.f72518g = 2;
            appBrandBackgroundRunningOperationParcel.f72524p = k6Var.a0().X;
            if (k6Var.U() != null) {
                appBrandBackgroundRunningOperationParcel.f72519h = k6Var.U().getClass().getName();
            }
            ((k) ((v0) bv4.n0.c(v0.class))).ga(appBrandBackgroundRunningOperationParcel);
        }
        String str = k6Var.f70470m;
        if (a3.q()) {
            com.tencent.mm.plugin.appbrand.ipc.j0.b(str, new EventLocationBackgroundStateChanged(false));
        } else {
            com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new AppBrandBackgroundRunningMonitor$NotifyLocationBackgroundChanged(str, false), r.class, null);
        }
    }
}
