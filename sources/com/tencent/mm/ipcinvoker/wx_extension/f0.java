package com.tencent.mm.ipcinvoker.wx_extension;

import com.tencent.mm.ipcinvoker.wx_extension.service.IPCRunCgiRespWrapper;
import com.tencent.mm.sdk.platformtools.m2;

@ve0.a
/* loaded from: classes8.dex */
final class f0 implements com.tencent.mm.ipcinvoker.i<IPCRunCgi$IPCRunCgiParamsWrapper, IPCRunCgiRespWrapper> {
    private f0() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        w wVar;
        IPCRunCgi$IPCRunCgiParamsWrapper iPCRunCgi$IPCRunCgiParamsWrapper = (IPCRunCgi$IPCRunCgiParamsWrapper) obj;
        com.tencent.mm.modelbase.o oVar = iPCRunCgi$IPCRunCgiParamsWrapper.f64413e;
        if (oVar != null && oVar.f66621b.f66604a.getClass() != com.tencent.mm.protobuf.f.class) {
            String str = iPCRunCgi$IPCRunCgiParamsWrapper.f64412d;
            if (str == null) {
                wVar = h0.f64432b;
            } else {
                try {
                    wVar = (w) hn5.b.i(str).c().f263458b;
                } catch (hn5.c e16) {
                    m2.e("MicroMsg.IPCRunCgi", "createInterceptor with name:%s, get exception:%s", iPCRunCgi$IPCRunCgiParamsWrapper.f64412d, e16);
                    wVar = h0.f64432b;
                }
            }
            h0.b(oVar, wVar, new e0(this, rVar), null);
            return;
        }
        m2.e("MicroMsg.IPCRunCgi", "InvokeTask, mm received invalid rr %s", oVar);
        if (rVar != null) {
            IPCRunCgiRespWrapper iPCRunCgiRespWrapper = new IPCRunCgiRespWrapper();
            iPCRunCgiRespWrapper.f64458g = oVar;
            iPCRunCgiRespWrapper.f64457f = null;
            iPCRunCgiRespWrapper.f64455d = 3;
            iPCRunCgiRespWrapper.f64456e = -2;
            rVar.a(iPCRunCgiRespWrapper);
        }
    }
}
