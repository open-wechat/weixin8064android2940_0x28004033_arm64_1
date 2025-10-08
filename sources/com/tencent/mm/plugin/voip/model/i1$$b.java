package com.tencent.mm.plugin.voip.model;

/* loaded from: classes13.dex */
public final /* synthetic */ class i1$$b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f166571d;

    public /* synthetic */ i1$$b(i1 i1Var) {
        this.f166571d = i1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i1 i1Var = this.f166571d;
        i1Var.getClass();
        try {
            if (i1Var.f166545b != null) {
                i1Var.f166545b.l();
                i1Var.f166545b = null;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipDeviceHandler", "finish stopRecord and release recorder", null);
            }
            i1Var.i();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.VoipDeviceHandler", "start record error: %s", e16.getMessage());
            i1Var.f166552i = 1;
            g1 g1Var = i1Var.f166547d;
            g1Var.f166478x.M = Math.abs(1);
            g1Var.f166480z.u();
        }
    }
}
