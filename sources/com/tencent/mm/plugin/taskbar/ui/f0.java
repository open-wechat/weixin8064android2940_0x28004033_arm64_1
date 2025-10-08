package com.tencent.mm.plugin.taskbar.ui;

import android.content.SharedPreferences;
import android.widget.ListView;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes9.dex */
public class f0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f162704d;

    /* renamed from: e */
    public final /* synthetic */ int f162705e;

    /* renamed from: f */
    public final /* synthetic */ z f162706f;

    public f0(z zVar, boolean z16, int i16) {
        this.f162706f = zVar;
        this.f162704d = z16;
        this.f162705e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarAnimController", "openHeader isVisibleHeader: %b, headerOpen: %b", Boolean.valueOf(this.f162706f.g()), Boolean.valueOf(this.f162706f.N));
        if (this.f162704d || this.f162706f.g()) {
            boolean z16 = false;
            if (this.f162704d) {
                this.f162706f.Z = false;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarAnimController", "openHeader checkCloseHeaderWhenScrollingByAnim set false", null);
            }
            z zVar = this.f162706f;
            if (zVar.f162889z1) {
                zVar.getClass();
            }
            z zVar2 = this.f162706f;
            zVar2.f162866p0 = true;
            zVar2.H = false;
            zVar2.f162856e.removeCallbacks(zVar2.f162886y0);
            z zVar3 = this.f162706f;
            ListView listView = zVar3.f162856e;
            e0 e0Var = new e0(this);
            zVar3.f162886y0 = e0Var;
            listView.post(e0Var);
            z zVar4 = this.f162706f;
            if (!zVar4.M) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarAnimController", "checkAndStartPerformanceMonitor not enableNativeBackground not need to monitor", null);
                return;
            }
            SharedPreferences sharedPreferencesD = a3.d();
            if (sharedPreferencesD != null) {
                long j16 = sharedPreferencesD.getLong("monitory_last_check_time", -1L);
                if (a44.c.f980d == 0) {
                    a44.c.f980d = sharedPreferencesD.getInt("current_app_fps", 0);
                }
                if (j16 == -1 || a44.c.f980d <= 45 || System.currentTimeMillis() - j16 > 3600000) {
                    sharedPreferencesD.edit().putLong("monitory_last_check_time", System.currentTimeMillis()).apply();
                    z16 = true;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DynamicBackgroundConfig", "needMonitorFps needCheck: %b", Boolean.valueOf(z16));
            }
            if (!z16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarAnimController", "checkAndStartPerformanceMonitor no need to check", null);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarAnimController", "checkAndStartPerformanceMonitor hasStartMonitor: %b, hasDelayStopMonitor: %b", Boolean.valueOf(zVar4.D), Boolean.valueOf(zVar4.E));
            if (zVar4.D || zVar4.E) {
                return;
            }
            zVar4.D = true;
            de5.b bVar = zVar4.B;
            if (bVar != null) {
                bVar.b();
            }
            zVar4.B = new a0(zVar4);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarAnimController", "execute startMonitorRunnable", null);
            ((rd5.t0) rd5.t0.f344539d).h(zVar4.B, "AppBrandDesktopPerformanceMonitor");
        }
    }
}
