package com.tencent.mm.plugin.downloader.model;

/* loaded from: classes9.dex */
public class b1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ long f91627d;

    /* renamed from: e */
    public final /* synthetic */ f1 f91628e;

    public b1(f1 f1Var, long j16) {
        this.f91628e = f1Var;
        this.f91627d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        long j16 = this.f91627d;
        os1.a aVarC = m0.c(j16);
        if (aVarC == null) {
            return;
        }
        ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).ga(aVarC.field_downloadUrl);
        if (aVarC.field_status != 5) {
            aVarC.field_status = 5;
            m0.k(aVarC);
            this.f91628e.f91849a.g(j16);
        }
    }
}
