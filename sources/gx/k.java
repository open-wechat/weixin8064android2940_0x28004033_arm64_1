package gx;

import android.content.Intent;
import android.database.Cursor;
import com.tencent.mm.plugin.downloader.model.FileDownloadService;
import com.tencent.mm.plugin.downloader.model.FileDownloadTaskInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f256709d;

    public k(l lVar) {
        this.f256709d = lVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        LinkedList linkedList;
        m mVar = this.f256709d.f256713a;
        mVar.getClass();
        m2.j("MicroMsg.DownloaderFeatureService", "gamelog.restart,resumeDownloadTaskWhenProcessRestart()", null);
        os1.b bVarF = com.tencent.mm.plugin.downloader.model.m0.f();
        if (bVarF == null) {
            linkedList = null;
        } else {
            m2.j("MicroMsg.FileDownloadInfoStorage", "getRunningDownloadInfos: select * from FileDownloadInfo where status=1", null);
            Cursor cursorRawQuery = bVarF.rawQuery("select * from FileDownloadInfo where status=1", new String[0]);
            if (cursorRawQuery == null) {
                m2.j("MicroMsg.FileDownloadInfoStorage", "cursor is null", null);
                linkedList = null;
            } else {
                linkedList = new LinkedList();
                while (cursorRawQuery.moveToNext()) {
                    os1.a aVar = new os1.a();
                    aVar.convertFrom(cursorRawQuery);
                    linkedList.add(aVar);
                }
                cursorRawQuery.close();
            }
        }
        if (x8.L0(linkedList)) {
            return;
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            os1.a aVar2 = (os1.a) it.next();
            m2.j("MicroMsg.DownloaderFeatureService", "resumeDownloadTaskWhenProcessRestart, downloadid : %d, appid : %s, status : %d", Long.valueOf(aVar2.field_downloadId), aVar2.field_appId, Integer.valueOf(aVar2.field_status));
            if (com.tencent.mm.plugin.downloader.model.m0.g(aVar2.field_downloadUrl)) {
                m2.j("MicroMsg.DownloaderFeatureService", "hasDuplicatedTask", null);
                com.tencent.mm.plugin.downloader.model.m0.j(aVar2.field_downloadUrl);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(710L, 26L, 1L, false);
            } else {
                int i16 = aVar2.field_fileType;
                if (i16 == 1 || i16 == 3) {
                    FileDownloadTaskInfo fileDownloadTaskInfoP = com.tencent.mm.plugin.downloader.model.r0.i().p(aVar2.field_downloadId);
                    int i17 = fileDownloadTaskInfoP.f91602f;
                    if (i17 == 3) {
                        m2.j("MicroMsg.DownloaderFeatureService", "has download finish", null);
                        aVar2.field_finishTime = System.currentTimeMillis();
                        long j16 = aVar2.field_totalSize;
                        aVar2.field_downloadedSize = j16;
                        aVar2.field_status = 6;
                        m2.j("MicroMsg.DownloaderFeatureService", "download succeed, downloadedSize = %d, startSize = %d", Long.valueOf(j16), Long.valueOf(aVar2.field_startSize));
                        com.tencent.mm.plugin.downloader.model.m0.k(aVar2);
                        com.tencent.mm.plugin.downloader.model.r0 r0VarI = com.tencent.mm.plugin.downloader.model.r0.i();
                        long j17 = aVar2.field_downloadId;
                        com.tencent.mm.plugin.downloader.model.l0 l0Var = r0VarI.f91768f;
                        if (l0Var != null) {
                            l0Var.b(j17);
                        }
                        Intent intent = new Intent();
                        intent.putExtra(FileDownloadService.f91596n, 1);
                        intent.setClass(a3.f181960a, FileDownloadService.class);
                        intent.putExtra(FileDownloadService.f91595m, aVar2.field_downloadId);
                        try {
                            oq4.l.A(intent);
                        } catch (Exception e16) {
                            m2.e("MicroMsg.DownloaderFeatureService", e16.getMessage(), null);
                        }
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(710L, 12L, 1L, false);
                    } else if (i17 != 1) {
                        m2.j("MicroMsg.DownloaderFeatureService", "report_14567, taskInfo.status != DownloadState.STATUS_RUNNING status =  " + fileDownloadTaskInfoP.f91602f, null);
                        ns1.c cVar = new ns1.c();
                        cVar.a(aVar2);
                        ns1.b.c(20, cVar);
                        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                        g0Var.idkeyStat(710L, 14L, 1L, false);
                        m2.j("MicroMsg.DownloaderFeatureService", "download fail, all process dead, appId: " + aVar2.field_appId, null);
                        long jCurrentTimeMillis = (System.currentTimeMillis() - aVar2.field_updateTime) / 1000;
                        m2.j("MicroMsg.DownloaderFeatureService", "lastTime = " + jCurrentTimeMillis, null);
                        if (jCurrentTimeMillis <= 86400) {
                            boolean zFa = ((ud0.i) ((ud0.l) bv4.n0.c(ud0.l.class))).fa(iw1.d0.clicfg_download_resume_not_in_wifi, false);
                            m2.j("MicroMsg.DownloaderFeatureService", "in half hour, net: %s, downloadInWifi: %b, expt: %b", w4.l(a3.f181960a), Boolean.valueOf(fileDownloadTaskInfoP.f91610q), Boolean.valueOf(zFa));
                            if (w4.y(a3.f181960a)) {
                                m2.j("MicroMsg.DownloaderFeatureService", "in one day, in wifi, restart", null);
                                mVar.aa(aVar2);
                                g0Var.idkeyStat(710L, 15L, 1L, false);
                            } else if (fileDownloadTaskInfoP.f91610q || !zFa) {
                                g0Var.idkeyStat(710L, 17L, 1L, false);
                                m2.j("MicroMsg.DownloaderFeatureService", "gamelog.dowload, resumeDownloadTaskWhenProcessRestart , set task resume in wifi taskId = %d", Long.valueOf(aVar2.field_downloadId));
                                com.tencent.mm.plugin.downloader.model.r0.i().d(aVar2.field_downloadId);
                            } else {
                                m2.j("MicroMsg.DownloaderFeatureService", "download not in wifi", null);
                                mVar.aa(aVar2);
                                g0Var.idkeyStat(710L, 19L, 1L, false);
                            }
                        } else {
                            g0Var.idkeyStat(710L, 16L, 1L, false);
                            if (!w4.y(a3.f181960a)) {
                                g0Var.idkeyStat(710L, 17L, 1L, false);
                            }
                            aVar2.field_status = 2;
                            com.tencent.mm.plugin.downloader.model.m0.k(aVar2);
                        }
                    } else {
                        m2.j("MicroMsg.DownloaderFeatureService", "download process alive, still downloading: " + aVar2.field_appId, null);
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(710L, 13L, 1L, false);
                    }
                }
            }
        }
    }
}
