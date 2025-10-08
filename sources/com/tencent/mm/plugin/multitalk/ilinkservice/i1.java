package com.tencent.mm.plugin.multitalk.ilinkservice;

/* loaded from: classes13.dex */
public class i1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f140804d;

    /* renamed from: e */
    public final /* synthetic */ byte[] f140805e;

    /* renamed from: f */
    public final /* synthetic */ j1 f140806f;

    public i1(j1 j1Var, int i16, byte[] bArr) {
        this.f140806f = j1Var;
        this.f140804d = i16;
        this.f140805e = bArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        j1 j1Var = this.f140806f;
        i4 i4Var = j1Var.f140861b;
        i4 i4Var2 = i4.INSTANCE;
        i4Var.u();
        int i16 = this.f140804d;
        int i17 = (i16 == 18 || i16 == 7 || i16 == 51) ? i16 : -5;
        j1Var.f140861b.q(j1Var.f140860a, -10086, i17, "join room callback failed: " + i16, this.f140805e);
    }
}
