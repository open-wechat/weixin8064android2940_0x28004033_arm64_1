package com.tencent.mm.feature.performance;

import com.tencent.matrix.hook.memory.MemoryHook;
import com.tencent.matrix.hook.pthread.PthreadHook;
import com.tencent.mm.app.MMCrashReportContents;
import com.tencent.mm.plugin.performance.jectl.a$$a;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes11.dex */
public class n2 implements lz.g {
    @Override // lz.g
    public void a(sv4.c cVar) {
        com.tencent.mm.plugin.performance.diagnostic.a.b(false);
        com.tencent.mm.plugin.performance.diagnostic.d.f144112f = com.tencent.mm.plugin.performance.diagnostic.a.f144106a;
        ke3.a aVar = ke3.a.INSTANCE;
        me3.c cVar2 = (me3.c) aVar.a(me3.c.class);
        ne3.b bVar = (ne3.b) aVar.a(ne3.b.class);
        MemoryHook memoryHook = (MemoryHook) cVar2.f();
        PthreadHook pthreadHook = (PthreadHook) bVar.f();
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PluginPerformance", "memoryHook = %s, pthreadHook = %s, eglHook = %s", memoryHook, pthreadHook, "eglHookStub");
            com.tencent.mm.plugin.performance.diagnostic.d.t(memoryHook, pthreadHook);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.PluginPerformance", th6, "Hook error", new Object[0]);
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        com.tencent.mm.booter.s sVar = ((vg0.c) rg0.j1.p().a()).f381494g;
        if (sVar != null && x8.m1(sVar.a(".com.tencent.mm.debug.disable_memory_hook"), false)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.PluginPerformance", "disabled by assist on boot", null);
            ke3.a.INSTANCE.c("<cmd><diagnostic><MemoryHook enable='0' source='push'/></diagnostic></cmd>");
        }
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            com.tencent.mm.sdk.platformtools.r4 r4Var = com.tencent.mm.plugin.performance.jectl.a.f144194a;
            if (com.tencent.mm.sdk.platformtools.z.f182626k) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JeVersion", "it's none of arm64's business", null);
            } else {
                if (vs4.c.a() || ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_jeversion_enable_v2, true)) {
                    com.tencent.mm.plugin.performance.jectl.a.f144196c.alive();
                    MMCrashReportContents.V.f(new a$$a());
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JeVersion", "not enabled", null);
                }
            }
        }
        ol0.f.f320426b = me3.e.f304468d;
    }
}
