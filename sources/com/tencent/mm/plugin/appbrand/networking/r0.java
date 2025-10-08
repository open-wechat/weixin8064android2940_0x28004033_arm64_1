package com.tencent.mm.plugin.appbrand.networking;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
final class r0 implements com.tencent.mm.ipcinvoker.wx_extension.w {
    private r0() {
    }

    public /* synthetic */ r0(n0 n0Var) {
        this();
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.w
    public com.tencent.mm.modelbase.o a(com.tencent.mm.modelbase.o oVar) {
        m2.j("MicroMsg.WxaCgiServiceWC.IPCRunCgiMainProcessMonitor", "before run cgi, rr.url=%s, rr.cmdid=%d", oVar.f66622c, Integer.valueOf(oVar.f66623d));
        return oVar;
    }
}
