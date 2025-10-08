package com.tencent.mm.plugin.downloader.model;

import android.content.Intent;
import android.os.RemoteException;
import com.tencent.mm.plugin.cdndownloader.ipc.CDNTaskInfo;
import com.tencent.mm.plugin.cdndownloader.ipc.CDNTaskState;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.util.HashSet;
import org.json.JSONException;

/* loaded from: classes9.dex */
public class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ os1.a f91613d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f91614e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f91615f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b0 f91616g;

    public a0(b0 b0Var, os1.a aVar, boolean z16, long j16) {
        this.f91616g = b0Var;
        this.f91613d = aVar;
        this.f91614e = z16;
        this.f91615f = j16;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        int i16;
        os1.a aVar = this.f91613d;
        com.tencent.mm.plugin.downloader.api.f.c(aVar.field_appId, aVar.field_downloadUrl, aVar.field_secondaryUrl);
        qd3.p.ya().d(this.f91613d.field_appId);
        rn1.f fVarF = rn1.f.f();
        CDNTaskInfo cDNTaskInfoG = b0.g(this.f91616g, this.f91613d);
        synchronized (fVarF) {
            if (x8.K0(cDNTaskInfoG.f90118e)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CDNDownloadClient", "resumeDownloadTask, info invalid", null);
                i16 = -1;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CDNDownloadClient", "resumeDownloadTask: " + cDNTaskInfoG.f90118e, null);
                if (((HashSet) fVarF.f347561g).contains(cDNTaskInfoG)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CDNDownloadClient", "resumeDownloadTask, already in running", null);
                    i16 = -2;
                } else {
                    CDNTaskState cDNTaskStateG = fVarF.g(cDNTaskInfoG.f90118e);
                    if (cDNTaskStateG != null && cDNTaskStateG.f90130d == 104 && w6.k(cDNTaskInfoG.f90120g)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CDNDownloadClient", "resumeDownloadTask, has download success", null);
                        i16 = 1;
                    } else {
                        cDNTaskInfoG.f90127q = true;
                        on1.c cVar = fVarF.f347559e;
                        if (cVar != null) {
                            try {
                                int iX8 = cVar.X8(cDNTaskInfoG);
                                ((rn1.d) fVarF.f347565n).v2(cDNTaskInfoG.f90119f, 1, 0, "");
                                if (iX8 == 0 || iX8 == -2) {
                                    fVarF.c(cDNTaskInfoG);
                                }
                                i16 = iX8;
                            } catch (RemoteException e16) {
                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CDNDownloadClient", "resumeDownloadTask, " + e16.getMessage(), null);
                            }
                        } else {
                            fVarF.c(cDNTaskInfoG);
                            fVarF.d();
                            i16 = 0;
                        }
                    }
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileCDNDownloader", "resumeDownloadTask: " + i16, null);
        this.f91613d.field_startTime = System.currentTimeMillis();
        os1.a aVar2 = this.f91613d;
        aVar2.field_startSize = aVar2.field_downloadedSize;
        aVar2.field_startState = 1;
        if (i16 == 0) {
            aVar2.field_status = 1;
            aVar2.field_errCode = 0;
            m0.k(aVar2);
            if (this.f91614e) {
                this.f91616g.f91849a.h(this.f91615f, this.f91613d.field_filePath);
            }
            os1.a aVar3 = this.f91613d;
            long j16 = aVar3.field_totalSize;
            long j17 = j16 != 0 ? (aVar3.field_downloadedSize * 100) / j16 : 0L;
            long j18 = aVar3.field_downloadedSize;
            this.f91616g.j(aVar3.field_downloadUrl, 1, (int) j17, true, false);
            return;
        }
        if (i16 == -2) {
            aVar2.field_status = 1;
            aVar2.field_errCode = 0;
            m0.k(aVar2);
            return;
        }
        if (i16 != 1) {
            aVar2.field_status = 4;
            aVar2.field_errCode = 202;
            m0.k(aVar2);
            this.f91616g.f91849a.c(this.f91615f, this.f91613d.field_errCode, false);
            return;
        }
        int i17 = aVar2.field_status;
        if (i17 == 6 || i17 == 3) {
            return;
        }
        aVar2.field_status = 6;
        long j19 = aVar2.field_totalSize;
        aVar2.field_downloadedSize = j19;
        aVar2.field_startSize = j19;
        long jCurrentTimeMillis = System.currentTimeMillis();
        aVar2.field_finishTime = jCurrentTimeMillis;
        aVar2.field_startTime = jCurrentTimeMillis;
        m0.k(this.f91613d);
        this.f91616g.f91849a.b(this.f91613d.field_downloadId);
        Intent intent = new Intent();
        intent.putExtra(FileDownloadService.f91596n, 1);
        intent.setClass(this.f91616g.f91620c, FileDownloadService.class);
        intent.putExtra(FileDownloadService.f91595m, this.f91613d.field_downloadId);
        try {
            oq4.l.A(intent);
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FileCDNDownloader", e17.getMessage(), null);
        }
    }
}
