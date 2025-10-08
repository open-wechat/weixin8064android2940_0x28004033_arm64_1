package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

/* loaded from: classes8.dex */
public class q0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f90633d;

    public q0(r0 r0Var) {
        this.f90633d = r0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceService", "qlong: phone hangup", null);
        i iVar = this.f90633d.f90639a.f90482b.L1;
        if (iVar != null) {
            i61.k kVar = (i61.k) iVar;
            kVar.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.JsApiCloudVoiceJoinVoIPChat", "qlong: dispatchInterruptionEnd by onPhoneIdle!", null);
            com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) kVar.f267229a.get();
            if (c0Var != null) {
                com.tencent.mm.plugin.appbrand.jsapi.audio.f.b(c0Var);
            }
        }
    }
}
