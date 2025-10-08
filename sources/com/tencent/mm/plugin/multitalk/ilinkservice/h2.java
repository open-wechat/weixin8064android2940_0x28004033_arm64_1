package com.tencent.mm.plugin.multitalk.ilinkservice;

import java.io.IOException;
import wq4.l40;

/* loaded from: classes13.dex */
public class h2 implements e0 {

    /* renamed from: a */
    public final /* synthetic */ i4 f140797a;

    public h2(i4 i4Var) {
        this.f140797a = i4Var;
    }

    @Override // com.tencent.mm.plugin.multitalk.ilinkservice.e0
    public Object a(int i16, Object obj) {
        this.f140797a.H(new g2(this, (l40) obj));
        return "";
    }

    @Override // com.tencent.mm.plugin.multitalk.ilinkservice.e0
    public Object b(byte[] bArr) {
        l40 l40Var = new l40();
        try {
            l40Var.parseFrom(bArr);
            return l40Var;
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
