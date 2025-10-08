package com.tencent.mm.plugin.multitalk.ilinkservice;

/* loaded from: classes13.dex */
public class f1 implements e0 {

    /* renamed from: a */
    public final /* synthetic */ i4 f140775a;

    public f1(i4 i4Var) {
        this.f140775a = i4Var;
    }

    @Override // com.tencent.mm.plugin.multitalk.ilinkservice.e0
    public Object a(int i16, Object obj) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Multitalk.ILinkService", "hy: session key expired!! reset session key", null);
        this.f140775a.H(new e1(this));
        return "";
    }

    @Override // com.tencent.mm.plugin.multitalk.ilinkservice.e0
    public /* bridge */ /* synthetic */ Object b(byte[] bArr) {
        return "";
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
