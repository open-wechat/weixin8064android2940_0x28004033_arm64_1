package nh;

import c70.p2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;

/* loaded from: classes11.dex */
public final class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final boolean f311237d;

    public e0(boolean z16) {
        this.f311237d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        i0 i0Var = i0.f311269a;
        synchronized (i0Var.a()) {
            if (this.f311237d) {
                if (!i0.f311270b) {
                    m2.j("MicroMsg.BatteryLowerEnergyModeManager", "#onAppLowEnergy, AppDoze ON", null);
                    ql3.f.INSTANCE.idkeyStat(1540L, 63L, 1L, false);
                    Iterator it = i0Var.a().iterator();
                    while (it.hasNext()) {
                        ((com.tencent.mm.pluginsdk.res.downloader.checkresupdate.h0) ((p2) it.next())).g(true);
                    }
                    i0.f311270b = true;
                    final s0 s0Var = new s0("DozeOn");
                    final wg.u uVarE = d.e();
                    if (uVarE != null) {
                        uVarE.f391888h.f423266f.post(new Runnable() { // from class: nh.s0$$a
                            @Override // java.lang.Runnable
                            public final void run() {
                                s0Var.getClass();
                                m2.j("MicroMsg.DataSamplingMonitor", "start, name = DozeOn", null);
                                wg.u uVarE2 = d.e();
                                final yg.c1 c1Var = uVarE2 != null ? new t0(uVarE2.f391888h, "dataSampling", "DozeOn").f311236a : null;
                                if (c1Var != null) {
                                    c1Var.I();
                                    uVarE.f391888h.f423266f.postDelayed(new Runnable() { // from class: nh.s0$$b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            yg.c1 c1Var2 = c1Var;
                                            c1Var2.l();
                                            c1Var2.b();
                                        }
                                    }, 12000L);
                                }
                            }
                        });
                    }
                }
            } else if (i0.f311270b) {
                m2.j("MicroMsg.BatteryLowerEnergyModeManager", "#onAppLowEnergy, AppDoze OFF", null);
                ql3.f.INSTANCE.idkeyStat(1540L, 64L, 1L, false);
                Iterator it5 = i0Var.a().iterator();
                while (it5.hasNext()) {
                    ((com.tencent.mm.pluginsdk.res.downloader.checkresupdate.h0) ((p2) it5.next())).g(false);
                }
                i0.f311270b = false;
            }
        }
    }
}
