package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

/* loaded from: classes13.dex */
public class e2 implements e0 {

    /* renamed from: a */
    public final /* synthetic */ o2 f90458a;

    public e2(o2 o2Var) {
        this.f90458a = o2Var;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.e0
    public Object a(int i16, Object obj) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.OpenVoice.OpenVoiceService", "hy: session key expired!! reset session key", null);
        this.f90458a.m(new d2(this));
        return "";
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.e0
    public Object b(byte[] bArr) {
        if (bArr == null) {
            bArr = new byte[0];
        }
        return new String(bArr);
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.e0
    public byte[] c(Object obj) {
        return new byte[0];
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.e0
    public boolean d() {
        return true;
    }
}
