package com.tencent.mm.plugin.ilink.net_change;

import com.tencent.ilink.IlinkContext;
import com.tencent.mm.network.r0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class b extends r0 {
    @Override // com.tencent.mm.network.s0
    public void onNetworkChange(int i16) {
        m2.j("MicroMsg.NetworkChangeMainProcessImpl", "iLink onNetworkChange:" + i16, null);
        IlinkContext.getInstance().networkChanged();
    }
}
