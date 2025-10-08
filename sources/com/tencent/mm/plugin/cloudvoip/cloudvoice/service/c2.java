package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

/* loaded from: classes13.dex */
public class c2 implements t2 {

    /* renamed from: a */
    public final /* synthetic */ d2 f90448a;

    public c2(d2 d2Var) {
        this.f90448a = d2Var;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.t2
    public void a(int i16, int i17, String str, q2 q2Var, boolean z16) {
        if (i16 == 0 && i17 == 0 && q2Var != null && q2Var.a()) {
            String str2 = q2Var.f90636a;
            g0.f90470c.UpdateAuthKey(str2.getBytes(), str2.getBytes().length);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.OpenVoice.OpenVoiceService", "hy: refresh session key error!", null);
        o2 o2Var = this.f90448a.f90455d.f90458a;
        vw.g gVar = vw.g.ReasonSessionUpdateFailed;
        o2 o2Var2 = o2.INSTANCE;
        o2Var.k(gVar);
    }
}
