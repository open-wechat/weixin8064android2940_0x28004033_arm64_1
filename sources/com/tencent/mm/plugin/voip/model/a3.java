package com.tencent.mm.plugin.voip.model;

import com.tencent.mm.sdk.platformtools.w4;

/* loaded from: classes11.dex */
public class a3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e3 f166268d;

    public a3(e3 e3Var) {
        this.f166268d = e3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        int iE = nd4.d0.e(com.tencent.mm.sdk.platformtools.a3.f181960a);
        boolean zY = w4.y(com.tencent.mm.sdk.platformtools.a3.f181960a);
        e3 e3Var = this.f166268d;
        if (zY) {
            int iH = com.tencent.mm.sdk.platformtools.v0.f182545a.h();
            e3.E = iH;
            e3Var.f166394a.f166478x.setNetSignalValue(4, iH);
        }
        int iD = nd4.d0.d(com.tencent.mm.sdk.platformtools.a3.f181960a);
        e3Var.f166394a.f166478x.setNetSignalValue(iD, -1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipServiceEx", "nettype %d wifi rssi %d ratiotype %d radio signal value %d", Integer.valueOf(iE), Integer.valueOf(e3.E), Integer.valueOf(iD), -1);
    }
}
