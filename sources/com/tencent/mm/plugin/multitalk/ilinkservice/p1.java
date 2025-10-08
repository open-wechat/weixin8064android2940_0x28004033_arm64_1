package com.tencent.mm.plugin.multitalk.ilinkservice;

/* loaded from: classes13.dex */
public class p1 implements e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i4 f140940a;

    public p1(i4 i4Var) {
        this.f140940a = i4Var;
    }

    @Override // com.tencent.mm.plugin.multitalk.ilinkservice.e0
    public Object a(int i16, Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "accept call timeout", null);
        i4 i4Var = this.f140940a;
        c cVar = i4Var.Y;
        cVar.getClass();
        com.tencent.mm.sdk.platformtools.x3.h(new e(cVar, i4Var.f140822f));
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
        return false;
    }
}
