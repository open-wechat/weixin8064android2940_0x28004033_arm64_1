package com.tencent.mm.plugin.multitalk.ilinkservice;

/* loaded from: classes13.dex */
public class l2 implements e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i4 f140887a;

    public l2(i4 i4Var) {
        this.f140887a = i4Var;
    }

    @Override // com.tencent.mm.plugin.multitalk.ilinkservice.e0
    public Object a(int i16, Object obj) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Multitalk.ILinkService", "hy: bind network! %d, %s", Integer.valueOf(i16), (String) obj);
        this.f140887a.H(new k2(this, i16));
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
