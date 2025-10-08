package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import java.io.IOException;
import wq4.n40;

/* loaded from: classes13.dex */
public class t0 implements e0 {

    /* renamed from: a */
    public final /* synthetic */ boolean f90660a;

    /* renamed from: b */
    public final /* synthetic */ b f90661b;

    /* renamed from: c */
    public final /* synthetic */ o2 f90662c;

    public t0(o2 o2Var, boolean z16, b bVar) {
        this.f90662c = o2Var;
        this.f90660a = z16;
        this.f90661b = bVar;
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.e0
    public Object a(int i16, Object obj) {
        this.f90662c.m(new s0(this, (n40) obj));
        return "";
    }

    @Override // com.tencent.mm.plugin.cloudvoip.cloudvoice.service.e0
    public Object b(byte[] bArr) {
        n40 n40Var = new n40();
        try {
            n40Var.parseFrom(bArr);
            return n40Var;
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
        return false;
    }
}
