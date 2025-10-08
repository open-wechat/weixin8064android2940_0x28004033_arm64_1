package com.tencent.mm.app;

import nt0.n8;

/* loaded from: classes9.dex */
public class m7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f50951d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ byte[] f50952e;

    public m7(n7 n7Var, int i16, byte[] bArr) {
        this.f50951d = i16;
        this.f50952e = bArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (n8.f314346b == null) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("summeranrt onReportKVDataReady channel:");
        int i16 = this.f50951d;
        sb6.append(i16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WorkerProfile", sb6.toString(), null);
        n8.e().g(new sl3.h(this.f50952e, i16));
    }
}
