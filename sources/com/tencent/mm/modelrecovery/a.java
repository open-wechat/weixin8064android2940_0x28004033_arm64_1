package com.tencent.mm.modelrecovery;

import android.app.Application;
import android.content.Context;
import bv4.n0;
import bv4.w;
import com.tencent.mm.recovery.RecoveryInitializer;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.g7;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.mm.sdk.platformtools.z;
import cv4.b;
import hr4.a0;
import iw1.d0;
import iw1.e0;
import ov0.e$$a;
import ov0.f$$a;
import ov0.j;
import oy1.e;
import rd5.t0;
import rd5.u0;
import rg0.j1;
import sg0.x;
import vg0.c;

@b
/* loaded from: classes9.dex */
public class a extends w {
    @Override // bv4.w
    public void onCreate(Context context) {
        super.onCreate(context);
        final vg0.b bVarA = j1.p().a();
        if (a3.q()) {
            final Application application = ((c) j1.p().a()).f381490c;
            j1.i().c(new x(this) { // from class: com.tencent.mm.modelrecovery.PluginRecovery$1
                @Override // sg0.t
                public void b() {
                    m2.j("MicroMsg.recovery.PluginRecovery", "Check app profile: ", null);
                    m2.j("MicroMsg.recovery.PluginRecovery", "UserId = " + g7.b(), null);
                    m2.j("MicroMsg.recovery.PluginRecovery", "UserInfo = " + g7.c(application), null);
                    m2.j("MicroMsg.recovery.PluginRecovery", "UserProfile = ".concat(g7.a(application)), null);
                    boolean zD = g7.d(application);
                    m2.j("MicroMsg.recovery.PluginRecovery", "RunningInDualApp = " + zD, null);
                    if (zD) {
                        ((t0) t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.modelrecovery.PluginRecovery$1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (v9.f182561c) {
                                    co.a.makeText(application, "\u5fae\u4fe1\u6b63\u8fd0\u884c\u5728\u5206\u8eab\u5e94\u7528, \u90e8\u5206\u529f\u80fd\u53ef\u80fd\u5b58\u5728\u517c\u5bb9\u6027\u95ee\u9898", 0).show();
                                }
                            }
                        });
                    }
                    synchronized (RecoveryInitializer.class) {
                    }
                }
            });
        }
        ((t0) t0.f344539d).g(new e$$a());
        if (a3.q()) {
            ((t0) t0.f344539d).g(new Runnable(this) { // from class: com.tencent.mm.modelrecovery.PluginRecovery$2
                @Override // java.lang.Runnable
                public void run() throws Throwable {
                    vg0.b bVar = bVarA;
                    try {
                        String str = z.f182616a;
                        j.b(bVar.f381490c);
                        j.a(bVar.f381490c);
                        Application application2 = bVar.f381490c;
                    } catch (Exception e16) {
                        m2.n("MicroMsg.recovery.PluginRecovery", e16, "post recovery fail", new Object[0]);
                    }
                }
            });
            j1.i().c(new x(this) { // from class: com.tencent.mm.modelrecovery.PluginRecovery$3
                @Override // sg0.t
                public void b() {
                    ((t0) t0.f344539d).g(new Runnable() { // from class: com.tencent.mm.modelrecovery.PluginRecovery$3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (j1.i().f345513a.f345603d) {
                                m2.j("MicroMsg.recovery.PluginRecovery", "pull recovery online config", null);
                                Context context2 = a3.f181960a;
                                try {
                                    e0 e0Var = (e0) n0.c(e0.class);
                                    if (e0Var != null) {
                                        hr4.w wVar = new hr4.w(context2, "recovery_enable");
                                        wVar.e();
                                        boolean z16 = true;
                                        wVar.getBoolean("enable", true);
                                        e eVar = (e) e0Var;
                                        int iSa = eVar.sa(d0.clicfg_recovery_r_enable, 1);
                                        if (iSa <= 0) {
                                            z16 = false;
                                        }
                                        wVar.putBoolean("enable", z16);
                                        wVar.c();
                                        m2.j("MicroMsg.recovery.reporter", "online config, enabled = " + iSa, null);
                                        a0 a0Var = new a0(context2);
                                        int iSa2 = eVar.sa(d0.clicfg_recovery_r_threshold_1, 5);
                                        int iSa3 = eVar.sa(d0.clicfg_recovery_r_threshold_2, 6);
                                        long jBa = eVar.Ba(d0.clicfg_recovery_r_auto_reset, 10000L);
                                        long jBa2 = eVar.Ba(d0.clicfg_recovery_r_interval, 10000L);
                                        long jBa3 = eVar.Ba(d0.clicfg_recovery_r_interval_sub, 30000L);
                                        long jBa4 = eVar.Ba(d0.clicfg_recovery_r_app_exit_info, 1800000L);
                                        if (v9.f182561c || vs4.c.a()) {
                                            jBa4 = 0;
                                        }
                                        if (iSa2 >= 2) {
                                            m2.j("MicroMsg.recovery.reporter", "setThresholdLevel1, value = " + iSa2, null);
                                            a0Var.f264560a = iSa2;
                                        }
                                        if (iSa3 >= a0Var.f264560a) {
                                            m2.j("MicroMsg.recovery.reporter", "setThresholdLevel2, value = " + iSa3, null);
                                            a0Var.f264561b = iSa3;
                                        }
                                        if (jBa >= 5000) {
                                            m2.j("MicroMsg.recovery.reporter", "setAutoResetDelay, value = " + jBa, null);
                                            a0Var.f264565f = jBa;
                                        }
                                        if (jBa2 >= 5000) {
                                            m2.j("MicroMsg.recovery.reporter", "setCrashInterval, value = " + jBa2, null);
                                            a0Var.f264562c = jBa2;
                                        }
                                        if (jBa3 >= 5000) {
                                            m2.j("MicroMsg.recovery.reporter", "setCrashSubInterval, value = " + jBa3, null);
                                            a0Var.f264563d = jBa3;
                                        }
                                        if (jBa4 >= 0) {
                                            m2.j("MicroMsg.recovery.reporter", "setAppExitInfoInterval, value = " + jBa4, null);
                                            a0Var.f264566g = jBa4;
                                        }
                                        a0Var.a();
                                    }
                                } catch (Throwable th6) {
                                    m2.n("MicroMsg.recovery.reporter", th6, "pull abtest config for recovery fail", new Object[0]);
                                }
                            }
                            long j16 = new a0(bVarA.f381490c).f264565f;
                            m2.j("MicroMsg.recovery.PluginRecovery", "unregister recovery after millis: " + j16, null);
                            u0 u0Var = t0.f344539d;
                            f$$a f__a = new f$$a();
                            t0 t0Var = (t0) u0Var;
                            t0Var.getClass();
                            t0Var.z(f__a, j16, false);
                        }
                    });
                }
            });
        }
    }
}
