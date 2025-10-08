package com.tencent.mm.plugin.downloader.model;

import com.tencent.mars.cdn.CdnLogic;

/* loaded from: classes9.dex */
public class d1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ os1.a f91653d;

    /* renamed from: e */
    public final /* synthetic */ long f91654e;

    /* renamed from: f */
    public final /* synthetic */ f1 f91655f;

    public d1(f1 f1Var, os1.a aVar, long j16) {
        this.f91655f = f1Var;
        this.f91653d = aVar;
        this.f91654e = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        os1.a aVar = this.f91653d;
        int iResumeHttpMultiSocketDownloadTask = CdnLogic.resumeHttpMultiSocketDownloadTask(aVar.field_downloadUrl);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileWebNetDownloader", "resumeDownloadTask: " + iResumeHttpMultiSocketDownloadTask, null);
        aVar.field_startTime = System.currentTimeMillis();
        aVar.field_startState = 1;
        aVar.field_startSize = aVar.field_downloadedSize;
        long j16 = this.f91654e;
        f1 f1Var = this.f91655f;
        if (iResumeHttpMultiSocketDownloadTask != 0) {
            aVar.field_status = 4;
            aVar.field_errCode = 202;
            m0.k(aVar);
            f1Var.f91849a.c(j16, aVar.field_errCode, false);
            return;
        }
        aVar.field_status = 1;
        aVar.field_errCode = 0;
        m0.k(aVar);
        f1Var.f91849a.h(j16, aVar.field_filePath);
        long j17 = aVar.field_totalSize;
        if (j17 != 0) {
            long j18 = aVar.field_downloadedSize / j17;
        }
    }
}
