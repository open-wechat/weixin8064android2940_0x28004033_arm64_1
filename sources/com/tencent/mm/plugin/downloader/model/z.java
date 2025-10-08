package com.tencent.mm.plugin.downloader.model;

import android.os.RemoteException;
import com.tencent.mm.plugin.cdndownloader.ipc.CDNTaskInfo;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f91846d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b0 f91847e;

    public z(b0 b0Var, long j16) {
        this.f91847e = b0Var;
        this.f91846d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileCDNDownloader", com.tencent.mm.plugin.appbrand.jsapi.appdownload.h1.NAME, null);
        FileDownloadTaskInfo fileDownloadTaskInfoD = this.f91847e.d(this.f91846d);
        if (fileDownloadTaskInfoD == null || fileDownloadTaskInfoD.f91602f != 1) {
            return;
        }
        rn1.f fVarF = rn1.f.f();
        String str = fileDownloadTaskInfoD.f91601e;
        synchronized (fVarF) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CDNDownloadClient", "pauseDownloadTask: " + str, null);
            if (x8.K0(str)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CDNDownloadClient", "pauseDownloadTask, url invalid", null);
            } else {
                fVarF.h(new CDNTaskInfo(str));
                on1.c cVar = fVarF.f347559e;
                if (cVar != null) {
                    try {
                        cVar.ld(str);
                    } catch (RemoteException e16) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CDNDownloadClient", "pauseDownloadTask, " + e16.getMessage(), null);
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CDNDownloadClient", "pauseDownloadTask false, service interface is null", null);
                }
            }
        }
        this.f91847e.h(fileDownloadTaskInfoD.f91601e);
        os1.a aVarC = m0.c(this.f91846d);
        if (aVarC != null) {
            aVarC.field_finishTime = System.currentTimeMillis();
            aVarC.field_status = 2;
            aVarC.field_downloadedSize = fileDownloadTaskInfoD.f91606m;
            m0.k(aVarC);
            if (Long.valueOf(x8.k1((Long) this.f91847e.f91626i.get(fileDownloadTaskInfoD.f91601e), aVarC.field_startTime)) != null) {
                rs1.m.a(aVarC.field_downloadId, (((aVarC.field_downloadedSize - Long.valueOf(x8.k1((Long) this.f91847e.f91625h.get(fileDownloadTaskInfoD.f91601e), aVarC.field_startSize)).longValue()) * 1000.0f) / (System.currentTimeMillis() - r2.longValue())) / 1048576.0f, (int) ((aVarC.field_downloadedSize / aVarC.field_totalSize) * 100.0f));
            }
        }
        this.f91847e.f91625h.remove(fileDownloadTaskInfoD.f91601e);
        this.f91847e.f91626i.remove(fileDownloadTaskInfoD.f91601e);
        this.f91847e.f91849a.e(this.f91846d);
    }
}
