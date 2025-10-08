package com.tencent.mm.feature.app.extension;

import com.tencent.mars.Mars2;
import com.tencent.mars.smc.SmcManager;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.z9;
import nt0.ac;
import yy0.j1;

/* loaded from: classes11.dex */
public class k0 implements ac {
    @Override // nt0.ac
    public void D0(com.tencent.mm.modelbase.p0 p0Var) {
        String strG = j1.g(p0Var.f66635a.f395287h);
        ((SmcManager) Mars2.getContext().getManager(SmcManager.class)).getCallBack().parseKVPluginMsg(strG);
        com.tencent.mm.ipcinvoker.d0.d(z9.f182650b, new IPCString(strG), j0.class, null);
    }

    @Override // nt0.ac
    public void U0(com.tencent.mm.modelbase.r0 r0Var) {
    }
}
