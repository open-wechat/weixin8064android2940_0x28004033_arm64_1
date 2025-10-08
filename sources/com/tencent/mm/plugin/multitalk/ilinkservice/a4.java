package com.tencent.mm.plugin.multitalk.ilinkservice;

/* loaded from: classes13.dex */
public class a4 implements e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i4 f140708a;

    public a4(i4 i4Var) {
        this.f140708a = i4Var;
    }

    @Override // com.tencent.mm.plugin.multitalk.ilinkservice.e0
    public Object a(int i16, Object obj) {
        i4 i4Var = this.f140708a;
        i4Var.u();
        i4Var.r(null, -10086, -6, "join room talk callback failed: " + i16);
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
