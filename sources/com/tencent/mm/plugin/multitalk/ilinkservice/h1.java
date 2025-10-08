package com.tencent.mm.plugin.multitalk.ilinkservice;

import java.io.IOException;
import wq4.t40;

/* loaded from: classes13.dex */
public class h1 implements e0 {

    /* renamed from: a */
    public final /* synthetic */ i4 f140796a;

    public h1(i4 i4Var) {
        this.f140796a = i4Var;
    }

    @Override // com.tencent.mm.plugin.multitalk.ilinkservice.e0
    public Object a(int i16, Object obj) {
        this.f140796a.H(new g1(this, (t40) obj, i16));
        return "";
    }

    @Override // com.tencent.mm.plugin.multitalk.ilinkservice.e0
    public Object b(byte[] bArr) {
        t40 t40Var = new t40();
        try {
            t40Var.parseFrom(bArr);
            return t40Var;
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
