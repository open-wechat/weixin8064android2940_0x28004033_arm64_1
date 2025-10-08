package com.tencent.mm.ui.chatting.gallery;

/* loaded from: classes3.dex */
public class ea implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f188893d;

    /* renamed from: e */
    public final /* synthetic */ int f188894e;

    /* renamed from: f */
    public final /* synthetic */ fa f188895f;

    public ea(fa faVar, int i16, int i17) {
        this.f188895f = faVar;
        this.f188893d = i16;
        this.f188894e = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[8];
        fa faVar = this.f188895f;
        objArr[0] = Integer.valueOf(faVar.f188916d.G);
        int i16 = this.f188893d;
        if (i16 <= 0) {
            i16 = faVar.f188916d.F * 1000;
        }
        objArr[1] = Integer.valueOf(i16);
        objArr[2] = Integer.valueOf(this.f188894e);
        objArr[3] = 1;
        ga gaVar = faVar.f188916d;
        objArr[4] = gaVar.I;
        objArr[5] = Integer.valueOf(gaVar.H);
        ga gaVar2 = faVar.f188916d;
        objArr[6] = gaVar2.K;
        objArr[7] = Long.valueOf(gaVar2.f188950J);
        g0Var.c(12084, objArr);
    }
}
