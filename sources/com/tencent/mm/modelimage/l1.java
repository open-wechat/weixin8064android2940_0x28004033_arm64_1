package com.tencent.mm.modelimage;

import com.tencent.mars.cdn.CdnLogic;

/* loaded from: classes7.dex */
public class l1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n1 f66970d;

    public l1(n1 n1Var) {
        this.f66970d = n1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        n1 n1Var = this.f66970d;
        r1 r1Var = n1Var.f66997d;
        r1Var.N(r1Var.Q(), n1Var.f66997d.U(), CdnLogic.kErrUploadHevcIllegal);
    }
}
