package com.tencent.mm.plugin.multitalk.ilinkservice;

import java.io.IOException;
import wq4.n40;

/* loaded from: classes13.dex */
public class z3 implements e0 {

    /* renamed from: a */
    public final /* synthetic */ i4 f141069a;

    public z3(i4 i4Var) {
        this.f141069a = i4Var;
    }

    @Override // com.tencent.mm.plugin.multitalk.ilinkservice.e0
    public Object a(int i16, Object obj) {
        this.f141069a.H(new y3(this, (n40) obj));
        return "";
    }

    @Override // com.tencent.mm.plugin.multitalk.ilinkservice.e0
    public Object b(byte[] bArr) {
        n40 n40Var = new n40();
        try {
            n40Var.parseFrom(bArr);
            return n40Var;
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
        return false;
    }
}
