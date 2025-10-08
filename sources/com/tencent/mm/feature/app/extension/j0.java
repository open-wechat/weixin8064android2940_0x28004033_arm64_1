package com.tencent.mm.feature.app.extension;

import com.tencent.mars.Mars2;
import com.tencent.mars.smc.SmcManager;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
class j0 implements com.tencent.mm.ipcinvoker.j {
    private j0() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        IPCString iPCString = (IPCString) obj;
        if (iPCString == null || iPCString.f64406d == null) {
            return;
        }
        ((SmcManager) Mars2.getContext().getManager(SmcManager.class)).getCallBack().parseKVPluginMsg(iPCString.f64406d);
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.KVStrategySysCmdMsgList", "sync strategy from syscmd", null);
    }
}
