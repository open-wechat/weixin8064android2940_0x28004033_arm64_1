package com.tencent.mm.plugin.downloader.model;

import com.tencent.mars.cdn.CdnLogic;

/* loaded from: classes9.dex */
public class c1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ long f91647d;

    /* renamed from: e */
    public final /* synthetic */ f1 f91648e;

    public c1(f1 f1Var, long j16) {
        this.f91648e = f1Var;
        this.f91647d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        f1 f1Var = this.f91648e;
        long j16 = this.f91647d;
        FileDownloadTaskInfo fileDownloadTaskInfoD = f1Var.d(j16);
        if (fileDownloadTaskInfoD.f91602f == 1) {
            CdnLogic.pauseHttpMultiSocketDownloadTask(fileDownloadTaskInfoD.f91601e);
            os1.a aVarC = m0.c(j16);
            if (aVarC != null) {
                aVarC.field_status = 2;
                m0.k(aVarC);
            }
            f1Var.f91849a.e(j16);
        }
    }
}
