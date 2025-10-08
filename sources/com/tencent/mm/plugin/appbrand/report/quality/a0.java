package com.tencent.mm.plugin.appbrand.report.quality;

import com.tencent.mars.smc.SmcLogic;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.ipcinvoker.type.IPCVoid;

/* loaded from: classes6.dex */
public class a0 implements com.tencent.mm.ipcinvoker.i<IPCBoolean, IPCVoid> {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        IPCBoolean iPCBoolean = (IPCBoolean) obj;
        IPCVoid iPCVoid = IPCVoid.f64407d;
        try {
            bv4.n0.c(com.tencent.mm.plugin.zero.t0.class);
            SmcLogic.SetDebugFlag(iPCBoolean.f64400d);
        } finally {
            if (rVar != null) {
                rVar.a(iPCVoid);
            }
        }
    }
}
