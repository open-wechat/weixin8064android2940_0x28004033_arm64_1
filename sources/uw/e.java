package uw;

import bv4.w;
import com.tencent.mm.plugin.cloudvoip.cloudvoice.service.p2;
import com.tencent.mm.sdk.platformtools.m2;

@cv4.b
/* loaded from: classes6.dex */
public class e extends w implements vw.e {
    public boolean aa() {
        boolean z16;
        p2 p2Var = p2.INSTANCE;
        synchronized (p2Var) {
            z16 = p2Var.f90606e;
        }
        return z16;
    }

    public void da(boolean z16) {
        p2 p2Var = p2.INSTANCE;
        m2.j("MicroMsg.OpenVoiceServiceIsolated", "setWaitingVoipChat wait:%b", Boolean.valueOf(z16));
        synchronized (p2Var) {
            p2Var.f90606e = z16;
        }
    }
}
