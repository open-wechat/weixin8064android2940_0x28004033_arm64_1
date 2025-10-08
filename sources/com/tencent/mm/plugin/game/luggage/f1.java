package com.tencent.mm.plugin.game.luggage;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.w4;

/* loaded from: classes6.dex */
public class f1 extends com.tencent.mm.network.r0 {

    /* renamed from: d */
    public final byte[] f131142d = new byte[0];

    public f1(g1 g1Var) {
    }

    @Override // com.tencent.mm.network.s0
    public void onNetworkChange(int i16) {
        synchronized (this.f131142d) {
            if (qv2.j.d() != null) {
                qv2.j jVarD = qv2.j.d();
                jVarD.getClass();
                String strC = w4.c(a3.f181960a);
                jVarD.f340482f.a(new qv2.h(jVarD, strC));
                jVarD.f340483g.h(String.format("if (SystemInfo == 'undefined' || SystemInfo.networkType == 'undefined) {return;} SystemInfo.networkType=\"%s\"; console.log(SystemInfo.networkType);", strC), null);
            }
        }
    }
}
