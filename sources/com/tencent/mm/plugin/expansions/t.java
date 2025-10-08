package com.tencent.mm.plugin.expansions;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ExecutorService;

/* loaded from: classes15.dex */
public class t implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        m2.j("MicroMsg.exp.ExpansionsGlobal", "ipc invoke receive remote expansions call, request", null);
        p pVar = new p(this, rVar);
        s sVar = new s(this, pVar);
        ExecutorService executorService = i6.m.f267158f;
        i6.n nVar = new i6.n();
        try {
            executorService.execute(new i6.l(null, nVar, sVar));
        } catch (Exception e16) {
            nVar.a(new i6.i(e16));
        }
        nVar.f267166a.a(new q(this, pVar), i6.m.f267159g, null);
    }
}
