package com.tencent.mm.feature.performance;

import com.tencent.mm.ipcinvoker.type.IPCLong;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes6.dex */
public final /* synthetic */ class c2$$i implements f4.a {
    @Override // f4.a
    public final void accept(Object obj) {
        Long l16 = (Long) obj;
        if (com.tencent.mm.sdk.platformtools.a3.f181967h) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PluginPerformance", "mainProc standby, skip", null);
            return;
        }
        gl0.p1 p1VarA = gl0.p1.f254161d.a();
        String str = z9.f182649a;
        if (p1VarA.j(str)) {
            com.tencent.mm.ipcinvoker.d0.d(str, new IPCLong(l16.longValue()), s2.class, null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PluginPerformance", "mainProc no exist, skip", null);
        }
    }
}
