package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import java.io.IOException;
import wq4.w40;

/* loaded from: classes13.dex */
public class w0 implements e0 {

    /* renamed from: a */
    public final /* synthetic */ o2 f90687a;

    public w0(o2 o2Var) {
        this.f90687a = o2Var;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.e0
    public Object a(int i16, Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceService", "hy: on member changed", null);
        this.f90687a.m(new v0(this, (w40) obj, i16));
        return "";
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.e0
    public Object b(byte[] bArr) {
        w40 w40Var = new w40();
        try {
            w40Var.parseFrom(bArr);
            return w40Var;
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
