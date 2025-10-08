package com.tencent.mm.plugin.multitalk.ilinkservice;

/* loaded from: classes13.dex */
public class o1 implements e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f140936a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i4 f140937b;

    public o1(i4 i4Var, b bVar) {
        this.f140937b = i4Var;
        this.f140936a = bVar;
    }

    @Override // com.tencent.mm.plugin.multitalk.ilinkservice.e0
    public Object a(int i16, Object obj) {
        i4 i4Var = this.f140937b;
        i4Var.u();
        i4Var.q(this.f140936a, -10086, -6, "join room talk callback failed: " + i16, null);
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
