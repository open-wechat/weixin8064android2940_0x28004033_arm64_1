package com.tencent.mm.plugin.downloader.model;

import android.os.RemoteException;
import com.tencent.mm.plugin.cdndownloader.ipc.CDNTaskInfo;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;

/* loaded from: classes9.dex */
public class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f91836d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b0 f91837e;

    public y(b0 b0Var, long j16) {
        this.f91837e = b0Var;
        this.f91836d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        os1.a aVarC;
        FileDownloadTaskInfo fileDownloadTaskInfoD = this.f91837e.d(this.f91836d);
        if (fileDownloadTaskInfoD == null) {
            return;
        }
        rn1.f fVarF = rn1.f.f();
        String str = fileDownloadTaskInfoD.f91601e;
        synchronized (fVarF) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CDNDownloadClient", "removeDownloadTask: " + str, null);
            if (x8.K0(str)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CDNDownloadClient", "removeDownloadTask, url invalid", null);
            } else {
                fVarF.h(new CDNTaskInfo(str));
                on1.c cVar = fVarF.f347559e;
                if (cVar != null) {
                    try {
                        cVar.x9(str);
                    } catch (RemoteException e16) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CDNDownloadClient", "removeDownloadTask, " + e16.getMessage(), null);
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CDNDownloadClient", "removeDownloadTask false, service interface is null", null);
                }
            }
        }
        this.f91837e.h(fileDownloadTaskInfoD.f91601e);
        w6.h(fileDownloadTaskInfoD.f91603g);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileCDNDownloader", "removeDownloadTask, delete file, path: %s", fileDownloadTaskInfoD.f91603g);
        if (fileDownloadTaskInfoD.f91602f == 5 || (aVarC = m0.c(this.f91836d)) == null) {
            return;
        }
        aVarC.field_finishTime = System.currentTimeMillis();
        aVarC.field_downloadedSize = fileDownloadTaskInfoD.f91606m;
        aVarC.field_status = 5;
        m0.k(aVarC);
        m0.l(aVarC.field_downloadUrl, 5);
        if (Long.valueOf(x8.k1((Long) this.f91837e.f91626i.get(fileDownloadTaskInfoD.f91601e), aVarC.field_startTime)) != null) {
            rs1.m.a(this.f91836d, (((fileDownloadTaskInfoD.f91606m - Long.valueOf(x8.k1((Long) this.f91837e.f91625h.get(fileDownloadTaskInfoD.f91601e), aVarC.field_startSize)).longValue()) * 1000.0f) / (System.currentTimeMillis() - r2.longValue())) / 1048576.0f, (int) ((fileDownloadTaskInfoD.f91606m / fileDownloadTaskInfoD.f91607n) * 100.0f));
        }
        this.f91837e.f91625h.remove(fileDownloadTaskInfoD.f91601e);
        this.f91837e.f91626i.remove(fileDownloadTaskInfoD.f91601e);
        this.f91837e.f91849a.g(this.f91836d);
    }
}
