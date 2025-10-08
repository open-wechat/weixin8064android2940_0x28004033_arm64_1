package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import android.os.Bundle;
import com.tencent.mm.plugin.cloudvoip.cloudvoice.service.k0;
import com.tencent.mm.sdk.platformtools.w4;

/* loaded from: classes6.dex */
public class j0 extends com.tencent.mm.network.r0 {
    @Override // com.tencent.mm.network.s0
    public void onNetworkChange(int i16) {
        String strC = w4.c(com.tencent.mm.sdk.platformtools.a3.f181960a);
        String str = com.tencent.mm.app.z.f51272c;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceNetworkMgr", "hy: %s on network changed: %d, changed to %s, %s", str, Integer.valueOf(i16), strC, k0.f90490d);
        Bundle bundle = new Bundle();
        bundle.putString("from_process", str);
        bundle.putInt("newState", i16);
        com.tencent.mm.ipcinvoker.d0.d(k0.f90490d, bundle, k0.a.class, new i0(this, str));
    }
}
