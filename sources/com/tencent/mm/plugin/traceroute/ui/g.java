package com.tencent.mm.plugin.traceroute.ui;

import nt0.y9;

/* loaded from: classes10.dex */
public class g implements y9 {
    public g(NetworkDiagnoseAllInOneUI networkDiagnoseAllInOneUI) {
    }

    @Override // nt0.y9
    public void a(com.tencent.mm.network.s sVar) {
        if (sVar == null) {
            return;
        }
        try {
            sVar.R0();
        } catch (Exception unused) {
        }
    }
}
