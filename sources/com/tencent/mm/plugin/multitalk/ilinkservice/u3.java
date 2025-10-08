package com.tencent.mm.plugin.multitalk.ilinkservice;

import java.io.IOException;
import wq4.y40;

/* loaded from: classes13.dex */
public class u3 implements e0 {

    /* renamed from: a */
    public final /* synthetic */ String f141029a;

    /* renamed from: b */
    public final /* synthetic */ String f141030b;

    /* renamed from: c */
    public final /* synthetic */ i4 f141031c;

    public u3(i4 i4Var, String str, String str2) {
        this.f141031c = i4Var;
        this.f141029a = str;
        this.f141030b = str2;
    }

    @Override // com.tencent.mm.plugin.multitalk.ilinkservice.e0
    public Object a(int i16, Object obj) {
        this.f141031c.H(new k3(this, (y40) obj));
        return "";
    }

    @Override // com.tencent.mm.plugin.multitalk.ilinkservice.e0
    public Object b(byte[] bArr) {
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
