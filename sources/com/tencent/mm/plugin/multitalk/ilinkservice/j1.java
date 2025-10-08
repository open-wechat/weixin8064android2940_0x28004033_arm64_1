package com.tencent.mm.plugin.multitalk.ilinkservice;

/* loaded from: classes13.dex */
public class j1 implements e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f140860a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i4 f140861b;

    public j1(i4 i4Var, b bVar) {
        this.f140861b = i4Var;
        this.f140860a = bVar;
    }

    @Override // com.tencent.mm.plugin.multitalk.ilinkservice.e0
    public Object a(int i16, Object obj) {
        this.f140861b.H(new i1(this, i16, (byte[]) obj));
        return "";
    }

    @Override // com.tencent.mm.plugin.multitalk.ilinkservice.e0
    public Object b(byte[] bArr) {
        return bArr;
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
