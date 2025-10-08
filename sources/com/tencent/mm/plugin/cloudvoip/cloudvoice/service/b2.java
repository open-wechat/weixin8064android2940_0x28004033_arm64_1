package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

/* loaded from: classes13.dex */
public class b2 implements t2 {

    /* renamed from: a */
    public final /* synthetic */ b f90434a;

    /* renamed from: b */
    public final /* synthetic */ no1.b f90435b;

    /* renamed from: c */
    public final /* synthetic */ o2 f90436c;

    public b2(o2 o2Var, b bVar, no1.b bVar2) {
        this.f90436c = o2Var;
        this.f90434a = bVar;
        this.f90435b = bVar2;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.t2
    public void a(int i16, int i17, String str, q2 q2Var, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceService", "hy: session result: %d, %d, %s, %s, %b", Integer.valueOf(i16), Integer.valueOf(i17), str, q2Var, Boolean.valueOf(z16));
        this.f90436c.m(new a2(this, i16, i17, q2Var, z16, str));
    }
}
