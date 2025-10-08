package com.tencent.mm.plugin.ipcall.model;

import com.tencent.mm.network.r0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class n extends r0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f134013d;

    public n(p pVar) {
        this.f134013d = pVar;
    }

    @Override // com.tencent.mm.network.s0
    public void onNetworkChange(int i16) {
        p pVar;
        az2.f fVar;
        m2.j("MicroMsg.IPCallSvrLogic", "onNetworkChange, st: %d", Integer.valueOf(i16));
        if (r.ma().f387175d) {
            int i17 = r.Ia().f134012a;
            if ((i17 == 4 || i17 == 5) && i16 == 4 && (fVar = (pVar = this.f134013d).f134027t) != null) {
                fVar.j(pVar.f134028u);
            }
        }
    }
}
