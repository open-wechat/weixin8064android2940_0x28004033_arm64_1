package com.tencent.mm.legacy.app;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.s7;
import java.util.Iterator;

/* loaded from: classes8.dex */
public class p0 extends sg0.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeChatSplashStartup f64513d;

    public p0(WeChatSplashStartup weChatSplashStartup) {
        this.f64513d = weChatSplashStartup;
    }

    @Override // sg0.t
    public void b() {
        WeChatSplashStartup weChatSplashStartup = this.f64513d;
        weChatSplashStartup.getClass();
        ((e65.q) e65.u.d()).j(500L).i(new j0(weChatSplashStartup));
        ((rd5.t0) rd5.t0.f344539d).h(new s7(), "VFSSwitch_Rpt");
        String str = com.tencent.mm.sdcard_migrate.g.f181863a;
        if (com.tencent.mm.app.z.f51272c.equals(com.tencent.mm.app.z.f51270a.getApplication().getPackageName())) {
            ((e65.q) e65.u.d()).j(500L).i(new com.tencent.mm.sdcard_migrate.b());
        }
        synchronized (com.tencent.mm.plugin.zero.w0.f178472a) {
            Iterator it = com.tencent.mm.plugin.zero.w0.f178473b.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            com.tencent.mm.plugin.zero.w0.f178473b.clear();
        }
        if (this.f64513d.f64490d.a()) {
            try {
                a3.f181960a.getSharedPreferences("system_config_prefs", 0).edit().putInt("launch_last_status", 2).commit();
            } catch (Exception e16) {
                m2.n("MicroMsg.WeChatSplashStartup", e16, "%s", e16.getMessage());
            }
        }
    }
}
