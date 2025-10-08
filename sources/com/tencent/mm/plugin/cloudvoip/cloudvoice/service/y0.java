package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import java.io.IOException;
import wq4.k40;

/* loaded from: classes13.dex */
public class y0 implements e0 {

    /* renamed from: a */
    public final /* synthetic */ o2 f90697a;

    public y0(o2 o2Var) {
        this.f90697a = o2Var;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.e0
    public Object a(int i16, Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceService", "hy: on avmembers changed errCode: " + i16, null);
        this.f90697a.m(new x0(this, (k40) obj, i16));
        return "";
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.e0
    public Object b(byte[] bArr) {
        k40 k40Var = new k40();
        try {
            k40Var.parseFrom(bArr);
            return k40Var;
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.OpenVoice.OpenVoiceService", e16, "hy: unable to parse from data", new Object[0]);
            return null;
        }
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
