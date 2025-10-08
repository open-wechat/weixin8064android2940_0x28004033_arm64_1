package com.tencent.mm.plugin.multitalk.ilinkservice;

import java.io.IOException;
import wq4.y40;

/* loaded from: classes13.dex */
public class y0 implements e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i4 f141059a;

    public y0(i4 i4Var) {
        this.f141059a = i4Var;
    }

    @Override // com.tencent.mm.plugin.multitalk.ilinkservice.e0
    public Object a(int i16, Object obj) {
        this.f141059a.H(new x0(this, (y40) obj));
        return "";
    }

    @Override // com.tencent.mm.plugin.multitalk.ilinkservice.e0
    public Object b(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        y40 y40Var = new y40();
        try {
            y40Var.parseFrom(bArr);
            return y40Var;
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
