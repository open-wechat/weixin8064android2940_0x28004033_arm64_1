package com.tencent.mm.plugin.appbrand.networking;

import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes8.dex */
public final class e implements sg0.w {
    @Override // sg0.w
    public void onNetworkChange(int i16) {
        if (j1.a()) {
            m2.j("MicroMsg.AppBrandWeakNetReceiver.MMReceiver", "mmNetEventReceiver.onNetworkChange(status:" + i16 + ')', null);
            h.f81111b = i16;
            int iA = h.a();
            com.tencent.mm.plugin.appbrand.task.s0.f83978h.a().M(new g(iA != 4, iA));
        }
    }
}
