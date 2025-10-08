package com.tencent.mm.plugin.multitalk.ilinkservice;

import java.io.IOException;
import wq4.x40;

/* loaded from: classes13.dex */
public class w0 implements e0 {

    /* renamed from: a */
    public final /* synthetic */ i4 f141045a;

    public w0(i4 i4Var) {
        this.f141045a = i4Var;
    }

    @Override // com.tencent.mm.plugin.multitalk.ilinkservice.e0
    public Object a(int i16, Object obj) {
        this.f141045a.H(new v0(this, (x40) obj));
        return "";
    }

    @Override // com.tencent.mm.plugin.multitalk.ilinkservice.e0
    public Object b(byte[] bArr) {
        x40 x40Var = new x40();
        try {
            x40Var.parseFrom(bArr);
            return x40Var;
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
