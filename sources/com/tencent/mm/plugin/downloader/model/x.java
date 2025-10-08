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
public class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ os1.a f91829d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b0 f91830e;

    public x(b0 b0Var, os1.a aVar) {
        this.f91830e = b0Var;
        this.f91829d = aVar;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        int i16;
        os1.a aVar = this.f91829d;
        com.tencent.mm.plugin.downloader.api.f.c(aVar.field_appId, aVar.field_downloadUrl, aVar.field_secondaryUrl);
        qd3.p.ya().d(this.f91829d.field_appId);
        CDNTaskInfo cDNTaskInfoG = b0.g(this.f91830e, this.f91829d);
        rn1.f fVarF = rn1.f.f();
        synchronized (fVarF) {
            if (x8.K0(cDNTaskInfoG.f90118e)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CDNDownloadClient", "addDownloadTask, info invalid", null);
                i16 = -1;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CDNDownloadClient", "addDownloadTask filePath:%s, url:%s", cDNTaskInfoG.f90120g, cDNTaskInfoG.f90118e);
                if (((HashSet) fVarF.f347561g).contains(cDNTaskInfoG)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CDNDownloadClient", "addDownloadTask, already in running", null);
                    i16 = -2;
                } else {
                    CDNTaskState cDNTaskStateG = fVarF.g(cDNTaskInfoG.f90118e);
                    if (cDNTaskStateG != null && cDNTaskStateG.f90130d == 104 && w6.k(cDNTaskInfoG.f90120g)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CDNDownloadClient", "addDownloadTask, has download success", null);
                        i16 = 1;
                    } else {
                        on1.c cVar = fVarF.f347559e;
                        if (cVar != null) {
                            try {
                                int iI2 = cVar.i2(cDNTaskInfoG);
                                ((rn1.d) fVarF.f347565n).v2(cDNTaskInfoG.f90119f, 1, 0, "");
                                if (iI2 == 0 || iI2 == -2) {
                                    fVarF.c(cDNTaskInfoG);
                                }
                                i16 = iI2;
                            } catch (RemoteException e16) {
                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CDNDownloadClient", "addDownloadTask, " + e16.getMessage(), null);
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
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileCDNDownloader", "addDownloadTask: ret = %d, downloadId = %d", Integer.valueOf(i16), Long.valueOf(this.f91829d.field_downloadId));
        if (i16 == 0) {
            os1.a aVar2 = this.f91829d;
            aVar2.field_status = 1;
            aVar2.field_startTime = System.currentTimeMillis();
            m0.a(this.f91829d);
            l0 l0Var = this.f91830e.f91849a;
            os1.a aVar3 = this.f91829d;
            l0Var.i(aVar3.field_downloadId, aVar3.field_filePath);
            this.f91830e.j(this.f91829d.field_downloadUrl, 1, 0, true, false);
            return;
        }
        if (i16 == -2) {
            os1.a aVar4 = this.f91829d;
            aVar4.field_status = 1;
            aVar4.field_startTime = System.currentTimeMillis();
            m0.a(this.f91829d);
            return;
        }
        if (i16 != 1) {
            os1.a aVar5 = this.f91829d;
            aVar5.field_status = 4;
            aVar5.field_errCode = 201;
            m0.a(aVar5);
            l0 l0Var2 = this.f91830e.f91849a;
            os1.a aVar6 = this.f91829d;
            l0Var2.c(aVar6.field_downloadId, aVar6.field_errCode, false);
            return;
        }
        os1.a aVar7 = this.f91829d;
        aVar7.field_status = 6;
        long jL = w6.l(aVar7.field_filePath);
        aVar7.field_totalSize = jL;
        aVar7.field_downloadedSize = jL;
        aVar7.field_startSize = jL;
        os1.a aVar8 = this.f91829d;
        long jCurrentTimeMillis = System.currentTimeMillis();
        aVar8.field_finishTime = jCurrentTimeMillis;
        aVar8.field_startTime = jCurrentTimeMillis;
        m0.a(this.f91829d);
        this.f91830e.f91849a.b(this.f91829d.field_downloadId);
        Intent intent = new Intent();
        intent.putExtra(FileDownloadService.f91596n, 1);
        intent.setClass(this.f91830e.f91620c, FileDownloadService.class);
        intent.putExtra(FileDownloadService.f91595m, this.f91829d.field_downloadId);
        try {
            oq4.l.A(intent);
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FileCDNDownloader", e17.getMessage(), null);
        }
    }
}
