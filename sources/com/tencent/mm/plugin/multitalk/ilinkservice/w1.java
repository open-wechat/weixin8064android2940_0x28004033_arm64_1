package com.tencent.mm.plugin.multitalk.ilinkservice;

import java.io.IOException;
import wq4.w40;

/* loaded from: classes13.dex */
public class w1 implements e0 {

    /* renamed from: a */
    public final /* synthetic */ i4 f141046a;

    public w1(i4 i4Var) {
        this.f141046a = i4Var;
    }

    @Override // com.tencent.mm.plugin.multitalk.ilinkservice.e0
    public Object a(int i16, Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "hy: on member changed", null);
        this.f141046a.H(new v1(this, (w40) obj));
        return "";
    }

    @Override // com.tencent.mm.plugin.multitalk.ilinkservice.e0
    public Object b(byte[] bArr) {
        w40 w40Var = new w40();
        try {
            w40Var.parseFrom(bArr);
            return w40Var;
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
