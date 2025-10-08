package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

/* loaded from: classes13.dex */
public class u0 implements e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f90663a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o2 f90664b;

    public u0(o2 o2Var, b bVar) {
        this.f90664b = o2Var;
        this.f90663a = bVar;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.e0
    public Object a(int i16, Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceService", "mTalkFailed->join fail, reset session", null);
        o2 o2Var = this.f90664b;
        o2Var.f90562d.c(o2Var.f90572p);
        o2Var.h();
        o2Var.c(this.f90663a, -10086, -6, "join room talk callback failed: " + i16);
        return "";
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.e0
    public /* bridge */ /* synthetic */ Object b(byte[] bArr) {
        return "";
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.e0
    public byte[] c(Object obj) {
        return new byte[0];
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.e0
    public boolean d() {
        return false;
    }
}
