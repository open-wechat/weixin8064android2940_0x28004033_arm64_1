package com.tencent.mm.plugin.multitalk.ilinkservice;

import java.io.IOException;
import wq4.k40;

/* loaded from: classes13.dex */
public class y1 implements e0 {

    /* renamed from: a */
    public final /* synthetic */ i4 f141060a;

    public y1(i4 i4Var) {
        this.f141060a = i4Var;
    }

    @Override // com.tencent.mm.plugin.multitalk.ilinkservice.e0
    public Object a(int i16, Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "hy: on avmembers changed", null);
        this.f141060a.H(new x1(this, (k40) obj, i16));
        return "";
    }

    @Override // com.tencent.mm.plugin.multitalk.ilinkservice.e0
    public Object b(byte[] bArr) {
        k40 k40Var = new k40();
        try {
            k40Var.parseFrom(bArr);
            return k40Var;
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Multitalk.ILinkService", e16, "hy: unable to parse from data", new Object[0]);
            return null;
        }
    }

    @Override // com.tencent.mm.plugin.multitalk.ilinkservice.e0
    public byte[] c(Object obj) {
        return new byte[0];
    }

    @Override // com.tencent.mm.plugin.multitalk.ilinkservice.e0
    public boolean d() {
        return true;
    }
}
